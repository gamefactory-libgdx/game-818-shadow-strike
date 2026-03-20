package com.shadowstrike319296.app.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;
import com.shadowstrike319296.app.UiFactory;

/**
 * Shared beam-dodge game logic for all three dojos.
 */
public abstract class BaseGameScreen implements Screen {

    // ---- Skin sprite paths ----
    static final String[] SKIN_SPRITES = {
        "sprites/character/robot_blue.png",
        "sprites/character/robot_green.png",
        "sprites/character/robot_red.png",
        "sprites/character/robot_yellow.png",
        "sprites/character/robot_3Dblue.png",
        "sprites/character/robot_3Dred.png"
    };

    // ---- Beam directions ----
    static final int DIR_TOP_TO_BOTTOM    = 0;
    static final int DIR_BOTTOM_TO_TOP    = 1;
    static final int DIR_LEFT_TO_RIGHT    = 2;
    static final int DIR_RIGHT_TO_LEFT    = 3;

    // ---- Beam state ----
    private static class Beam {
        int  direction;
        float pos;           // Y-center for T/B, X-center for L/R
        boolean active;      // false=warning, true=active/lethal
        float warnTimer;
        boolean dodgeCounted;
        final Rectangle hitRect = new Rectangle();

        Beam(int dir, float pos) {
            this.direction  = dir;
            this.pos        = pos;
            this.active     = false;
            this.warnTimer  = Constants.BEAM_WARN_DURATION;
            this.dodgeCounted = false;
            updateRect();
        }

        void update(float delta, float speed) {
            if (!active) {
                warnTimer -= delta;
                if (warnTimer <= 0f) active = true;
            }
            switch (direction) {
                case DIR_TOP_TO_BOTTOM:    pos -= speed * delta; break;
                case DIR_BOTTOM_TO_TOP:    pos += speed * delta; break;
                case DIR_LEFT_TO_RIGHT:    pos += speed * delta; break;
                case DIR_RIGHT_TO_LEFT:    pos -= speed * delta; break;
            }
            updateRect();
        }

        private void updateRect() {
            float t = Constants.BEAM_THICKNESS;
            switch (direction) {
                case DIR_TOP_TO_BOTTOM:
                case DIR_BOTTOM_TO_TOP:
                    hitRect.set(0, pos - t / 2f, Constants.WORLD_WIDTH, t);
                    break;
                case DIR_LEFT_TO_RIGHT:
                case DIR_RIGHT_TO_LEFT:
                    hitRect.set(pos - t / 2f, 0, t, Constants.WORLD_HEIGHT);
                    break;
            }
        }

        boolean isOffScreen() {
            float t = Constants.BEAM_THICKNESS;
            switch (direction) {
                case DIR_TOP_TO_BOTTOM:   return pos + t / 2f < 0;
                case DIR_BOTTOM_TO_TOP:   return pos - t / 2f > Constants.WORLD_HEIGHT;
                case DIR_LEFT_TO_RIGHT:   return pos - t / 2f > Constants.WORLD_WIDTH;
                case DIR_RIGHT_TO_LEFT:   return pos + t / 2f < 0;
            }
            return false;
        }

        static float startPos(int dir) {
            switch (dir) {
                case DIR_TOP_TO_BOTTOM:  return Constants.WORLD_HEIGHT + Constants.BEAM_THICKNESS;
                case DIR_BOTTOM_TO_TOP:  return -Constants.BEAM_THICKNESS;
                case DIR_LEFT_TO_RIGHT:  return -Constants.BEAM_THICKNESS;
                case DIR_RIGHT_TO_LEFT:  return Constants.WORLD_WIDTH + Constants.BEAM_THICKNESS;
            }
            return 0;
        }
    }

    // ---- Fields ----
    protected final MainGame game;
    protected final int dojoId;
    private final String bgTexture;
    private final float beamSpeed;
    private final float spawnInterval;
    private final boolean hasVerticalBeams;  // if true, L/R beams also spawn

    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;
    private final ShapeRenderer shapeRenderer;

    // Player
    private float playerX;
    private float playerY;
    private float targetX;
    private float targetY;
    private final Rectangle playerHitbox = new Rectangle();

    // Beams
    private final Array<Beam> beams = new Array<>();
    private float spawnTimer;

    // Score / lives / combo
    private int  score;
    private int  lives;
    private int  comboCount;
    private float scoreTimer;
    private int  sessionScrolls;

    // Invincibility after hit
    private float invincibleTimer;
    private static final float INVINCIBLE_DURATION = 1.5f;

    // HUD labels
    private Label scoreLabel;
    private Label comboLabel;
    private Label scrollLabel;

    // Game state
    private boolean gameOver;
    private boolean paused;

    // ---- Constructor ----
    protected BaseGameScreen(MainGame game, int dojoId, String bgTexture,
                              float beamSpeed, float spawnInterval, boolean hasVerticalBeams) {
        this.game            = game;
        this.dojoId          = dojoId;
        this.bgTexture       = bgTexture;
        this.beamSpeed       = beamSpeed;
        this.spawnInterval   = spawnInterval;
        this.hasVerticalBeams = hasVerticalBeams;

        camera       = new OrthographicCamera();
        viewport     = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage        = new Stage(viewport, game.batch);
        shapeRenderer = new ShapeRenderer();

        loadAssets();
        reset();
        buildHUD();
        registerInput();

        game.playMusic("sounds/music/music_gameplay.ogg");
    }

    private void loadAssets() {
        if (!game.manager.isLoaded(bgTexture)) {
            game.manager.load(bgTexture, Texture.class);
        }
        // Load selected skin
        int skinIdx = Gdx.app.getPreferences(Constants.PREFS_NAME)
                .getInteger(Constants.PREF_SKIN, 0);
        skinIdx = MathUtils.clamp(skinIdx, 0, SKIN_SPRITES.length - 1);
        if (!game.manager.isLoaded(SKIN_SPRITES[skinIdx])) {
            game.manager.load(SKIN_SPRITES[skinIdx], Texture.class);
        }
        game.manager.finishLoading();
    }

    private void reset() {
        playerX     = Constants.PLAYER_START_X;
        playerY     = Constants.PLAYER_START_Y;
        targetX     = playerX;
        targetY     = playerY;
        lives       = Constants.MAX_LIVES;
        score       = 0;
        comboCount  = 0;
        scoreTimer  = 0f;
        spawnTimer  = spawnInterval;
        sessionScrolls = 0;
        invincibleTimer = 0f;
        gameOver    = false;
        paused      = false;
        beams.clear();
        updatePlayerHitbox();
    }

    private void updatePlayerHitbox() {
        // Smaller hitbox for forgiveness: 24×40 centered on player
        float hbW = 24f;
        float hbH = 40f;
        playerHitbox.set(
            playerX + (Constants.PLAYER_WIDTH  - hbW) / 2f,
            playerY + (Constants.PLAYER_HEIGHT - hbH) / 2f,
            hbW, hbH
        );
    }

    private void buildHUD() {
        TextButton.TextButtonStyle pauseStyle = UiFactory.makeRoundStyle(game.manager, game.fontSmall);

        // PAUSE button — top-Y=20, x=right@20, size=50x50 → libgdxY=854-20-50=784
        TextButton pauseBtn = UiFactory.makeButton("II", pauseStyle,
                Constants.BTN_PAUSE_W, Constants.BTN_PAUSE_H);
        pauseBtn.setPosition(Constants.WORLD_WIDTH - Constants.BTN_PAUSE_W - 20f, 784f);
        pauseBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                if (!gameOver) {
                    playClick();
                    paused = true;
                    game.setScreen(new PauseScreen(game, BaseGameScreen.this, dojoId));
                }
            }
        });
        stage.addActor(pauseBtn);

        // Score label — top-Y=30, x=left@20, size=150x40 → libgdxY=854-30-40=784
        Label.LabelStyle whiteStyle = new Label.LabelStyle(game.fontBody, Color.WHITE);
        Label.LabelStyle accentStyle = new Label.LabelStyle(game.fontBody, new Color(1f, 0.09f, 0.267f, 1f));
        Label.LabelStyle smallStyle = new Label.LabelStyle(game.fontSmall, Color.WHITE);

        scoreLabel = new Label("0", whiteStyle);
        scoreLabel.setSize(150f, 40f);
        scoreLabel.setPosition(20f, 784f);
        scoreLabel.setAlignment(Align.left);
        stage.addActor(scoreLabel);

        // Combo label — top-Y=30, x=centered, size=200x40 → libgdxY=784
        comboLabel = new Label("", accentStyle);
        comboLabel.setSize(200f, 40f);
        comboLabel.setPosition((Constants.WORLD_WIDTH - 200f) / 2f, 784f);
        comboLabel.setAlignment(Align.center);
        stage.addActor(comboLabel);

        // Scrolls earned label — bottom-Y=30, x=centered, size=180x40 → libgdxY=30
        scrollLabel = new Label("Scrolls: 0", smallStyle);
        scrollLabel.setSize(180f, 40f);
        scrollLabel.setPosition((Constants.WORLD_WIDTH - 180f) / 2f, 10f);
        scrollLabel.setAlignment(Align.center);
        stage.addActor(scrollLabel);
    }

    private void registerInput() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) {
                    game.setScreen(new MainMenuScreen(game));
                    return true;
                }
                return false;
            }

            @Override public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                return updateTarget(screenX, screenY);
            }

            @Override public boolean touchDragged(int screenX, int screenY, int pointer) {
                return updateTarget(screenX, screenY);
            }

            private boolean updateTarget(int screenX, int screenY) {
                // Convert screen coords to world coords
                float worldX = screenX * (Constants.WORLD_WIDTH  / Gdx.graphics.getWidth());
                float worldY = (Gdx.graphics.getHeight() - screenY)
                        * (Constants.WORLD_HEIGHT / Gdx.graphics.getHeight());
                targetX = MathUtils.clamp(worldX - Constants.PLAYER_WIDTH  / 2f,
                        0, Constants.WORLD_WIDTH  - Constants.PLAYER_WIDTH);
                targetY = MathUtils.clamp(worldY - Constants.PLAYER_HEIGHT / 2f,
                        0, Constants.WORLD_HEIGHT - Constants.PLAYER_HEIGHT);
                return false; // don't consume — let stage also handle
            }
        }));
    }

    // ---- Update ----
    private void update(float delta) {
        if (gameOver) return;

        // Score over time
        scoreTimer += delta;
        if (scoreTimer >= 1f) {
            score += Constants.SCORE_PER_SECOND;
            scoreTimer -= 1f;
        }

        // Move player toward target (smooth follow)
        float speed = Constants.PLAYER_MOVE_SPEED;
        float dx = targetX - playerX;
        float dy = targetY - playerY;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);
        if (dist > 2f) {
            float move = speed * delta;
            if (move >= dist) {
                playerX = targetX;
                playerY = targetY;
            } else {
                playerX += (dx / dist) * move;
                playerY += (dy / dist) * move;
            }
        }

        // Also follow direct touch for immediate response
        if (Gdx.input.isTouched()) {
            float worldX = Gdx.input.getX() * (Constants.WORLD_WIDTH / Gdx.graphics.getWidth());
            float worldY = (Gdx.graphics.getHeight() - Gdx.input.getY())
                    * (Constants.WORLD_HEIGHT / Gdx.graphics.getHeight());
            playerX = MathUtils.clamp(worldX - Constants.PLAYER_WIDTH / 2f,
                    0, Constants.WORLD_WIDTH - Constants.PLAYER_WIDTH);
            playerY = MathUtils.clamp(worldY - Constants.PLAYER_HEIGHT / 2f,
                    0, Constants.WORLD_HEIGHT - Constants.PLAYER_HEIGHT);
            targetX = playerX;
            targetY = playerY;
        }
        updatePlayerHitbox();

        // Invincibility countdown
        if (invincibleTimer > 0f) invincibleTimer -= delta;

        // Spawn beams
        spawnTimer -= delta;
        if (spawnTimer <= 0f) {
            spawnBeam();
            spawnTimer = spawnInterval;
        }

        // Update beams
        for (int i = beams.size - 1; i >= 0; i--) {
            Beam beam = beams.get(i);
            beam.update(delta, beamSpeed);

            // Collision check (only when active and not invincible)
            if (beam.active && invincibleTimer <= 0f) {
                if (playerHitbox.overlaps(beam.hitRect)) {
                    onPlayerHit();
                    beams.removeIndex(i);
                    continue;
                }
            }

            // Beam exited screen → dodge scored
            if (beam.isOffScreen()) {
                if (!beam.dodgeCounted) {
                    awardDodge();
                    beam.dodgeCounted = true;
                }
                beams.removeIndex(i);
            }
        }

        // Update HUD
        scoreLabel.setText(String.valueOf(score));
        String comboText = comboCount >= Constants.COMBO_THRESHOLD_1
                ? "COMBO x" + comboCount : "";
        comboLabel.setText(comboText);
        scrollLabel.setText("Scrolls: " + sessionScrolls);
    }

    private void spawnBeam() {
        int dir;
        if (hasVerticalBeams) {
            // Choose any direction
            dir = MathUtils.random(3);
        } else {
            // Only horizontal sweeps (top-to-bottom or bottom-to-top)
            dir = MathUtils.random(1) == 0 ? DIR_TOP_TO_BOTTOM : DIR_BOTTOM_TO_TOP;
        }
        float pos = Beam.startPos(dir);
        beams.add(new Beam(dir, pos));
    }

    private void awardDodge() {
        comboCount++;
        float mult = getComboMultiplier();
        score += (int)(Constants.SCORE_PER_DODGE * mult);
        sessionScrolls += Constants.SCROLL_PER_DODGE;

        // Bonus scrolls at combo milestones
        if (comboCount == Constants.COMBO_THRESHOLD_1
         || comboCount == Constants.COMBO_THRESHOLD_2
         || comboCount == Constants.COMBO_THRESHOLD_3) {
            sessionScrolls += Constants.SCROLL_PER_COMBO_BONUS;
        }
    }

    private float getComboMultiplier() {
        if (comboCount >= Constants.COMBO_THRESHOLD_3) return Constants.COMBO_SCORE_MULT_3;
        if (comboCount >= Constants.COMBO_THRESHOLD_2) return Constants.COMBO_SCORE_MULT_2;
        if (comboCount >= Constants.COMBO_THRESHOLD_1) return Constants.COMBO_SCORE_MULT_1;
        return 1f;
    }

    private void onPlayerHit() {
        lives--;
        comboCount = 0;
        invincibleTimer = INVINCIBLE_DURATION;
        playHit();

        if (lives <= 0) {
            triggerGameOver();
        }
    }

    private void triggerGameOver() {
        gameOver = true;
        // Play game over SFX (music is handled by GameOverScreen constructor)
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_game_over.ogg", Sound.class).play(1.0f);

        // Ensure selectedDojo is current so GameOverScreen shows correct name
        game.selectedDojo = dojoId;

        // GameOverScreen handles music, score persistence, and leaderboard update
        game.setScreen(new GameOverScreen(game, score, sessionScrolls));
    }

    // ---- Render ----
    @Override
    public void render(float delta) {
        if (!paused) update(delta);

        Gdx.gl.glClearColor(0.04f, 0.04f, 0.04f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Background
        game.batch.begin();
        game.batch.draw(game.manager.get(bgTexture, Texture.class),
                0, 0, Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT);
        game.batch.end();

        // Draw beams (ShapeRenderer)
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (Beam beam : beams) {
            if (beam.active) {
                // Active beam: bright cyan
                shapeRenderer.setColor(0f, 0.898f, 1f, 0.9f);
            } else {
                // Warning beam: dim orange glow
                shapeRenderer.setColor(1f, 0.5f, 0f, 0.35f);
            }
            shapeRenderer.rect(beam.hitRect.x, beam.hitRect.y,
                    beam.hitRect.width, beam.hitRect.height);
        }
        shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);

        // Draw player sprite
        int skinIdx = Gdx.app.getPreferences(Constants.PREFS_NAME)
                .getInteger(Constants.PREF_SKIN, 0);
        skinIdx = MathUtils.clamp(skinIdx, 0, SKIN_SPRITES.length - 1);

        game.batch.begin();
        // Blink when invincible
        boolean visible = invincibleTimer <= 0f
                || ((int)(invincibleTimer * 8) % 2 == 0);
        if (visible && game.manager.isLoaded(SKIN_SPRITES[skinIdx])) {
            game.batch.draw(game.manager.get(SKIN_SPRITES[skinIdx], Texture.class),
                    playerX, playerY,
                    Constants.PLAYER_WIDTH, Constants.PLAYER_HEIGHT);
        }
        game.batch.end();

        // Draw lives (colored dots)
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        float lifeR = 10f;
        float lifeBaseX = (Constants.WORLD_WIDTH - (Constants.MAX_LIVES * (lifeR * 2 + 4))) / 2f;
        float lifeY = 80f;
        for (int i = 0; i < Constants.MAX_LIVES; i++) {
            if (i < lives) {
                shapeRenderer.setColor(1f, 0.09f, 0.267f, 1f); // accent red = alive
            } else {
                shapeRenderer.setColor(0.3f, 0.3f, 0.3f, 0.8f); // grey = lost
            }
            shapeRenderer.circle(lifeBaseX + i * (lifeR * 2 + 4) + lifeR, lifeY, lifeR);
        }
        shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);

        // Stage (HUD buttons + labels)
        stage.act(delta);  // Always act — even when paused so pause button fires
        stage.draw();
    }

    // ---- Audio helpers ----
    private void playClick() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_click.ogg", Sound.class).play(1.0f);
    }

    private void playHit() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_hit.ogg", Sound.class).play(1.0f);
    }

    // ---- Screen lifecycle ----
    @Override
    public void show() {
        paused = false;
        registerInput();
    }

    @Override public void resize(int w, int h) { viewport.update(w, h, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
        shapeRenderer.dispose();
    }
}
