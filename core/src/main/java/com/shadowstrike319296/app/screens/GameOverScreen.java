package com.shadowstrike319296.app.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;
import com.shadowstrike319296.app.UiFactory;

public class GameOverScreen implements Screen {

    private final MainGame game;
    private final int score;
    private final int scrollsEarned;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/game_over.png";

    /**
     * @param game          the main game instance
     * @param score         final score achieved this run
     * @param scrollsEarned scrolls earned this run (displayed as extra stat)
     */
    public GameOverScreen(MainGame game, int score, int scrollsEarned) {
        this.game          = game;
        this.score         = score;
        this.scrollsEarned = scrollsEarned;

        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) {
                    game.setScreen(new MainMenuScreen(game));
                    return true;
                }
                return false;
            }
        }));

        if (!game.manager.isLoaded(BG)) {
            game.manager.load(BG, Texture.class);
            game.manager.finishLoading();
        }

        game.playMusicOnce("sounds/music/music_game_over.ogg");

        // Persist score
        persistScore();

        buildUI();
    }

    private void persistScore() {
        Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
        int best = prefs.getInteger(Constants.PREF_HIGH_SCORE, 0);
        if (score > best) {
            prefs.putInteger(Constants.PREF_HIGH_SCORE, score);
        }
        // Add scrolls earned
        int total = prefs.getInteger(Constants.PREF_SCROLLS, 0) + scrollsEarned;
        prefs.putInteger(Constants.PREF_SCROLLS, total);
        prefs.flush();
        // Save to leaderboard
        LeaderboardScreen.addScore(score);
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle  = UiFactory.makeRectStyle(game.manager, game.fontBody);

        Label.LabelStyle titleStyle  = new Label.LabelStyle(game.fontTitle, new Color(1f, 0.09f, 0.267f, 1f));
        Label.LabelStyle bodyStyle   = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle accentStyle = new Label.LabelStyle(game.fontScore, new Color(1f, 0.09f, 0.267f, 1f));

        // GAME OVER heading — top-Y=140 → libgdxY=854-140-50=664
        Label gameOverLabel = new Label("GAME OVER", titleStyle);
        gameOverLabel.setSize(300f, 50f);
        gameOverLabel.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 664f);
        gameOverLabel.setAlignment(Align.center);
        stage.addActor(gameOverLabel);

        // Final Score — top-Y=220 → libgdxY=854-220-40=594
        Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
        int best = prefs.getInteger(Constants.PREF_HIGH_SCORE, 0);
        Label scoreLabel = new Label("Score: " + score + "  Best: " + best, bodyStyle);
        scoreLabel.setSize(280f, 40f);
        scoreLabel.setPosition((Constants.WORLD_WIDTH - 280f) / 2f, 594f);
        scoreLabel.setAlignment(Align.center);
        stage.addActor(scoreLabel);

        // Scrolls Earned — top-Y=340 → libgdxY=854-340-40=474
        Label scrollsLabel = new Label("Scrolls Earned: " + scrollsEarned, bodyStyle);
        scrollsLabel.setSize(280f, 40f);
        scrollsLabel.setPosition((Constants.WORLD_WIDTH - 280f) / 2f, 474f);
        scrollsLabel.setAlignment(Align.center);
        stage.addActor(scrollsLabel);

        // Dojo name — top-Y=400 → libgdxY=854-400-30=424
        String dojoName = getDojoName(game.selectedDojo);
        Label dojoLabel = new Label("Dojo: " + dojoName, bodyStyle);
        dojoLabel.setSize(260f, 30f);
        dojoLabel.setPosition((Constants.WORLD_WIDTH - 260f) / 2f, 424f);
        dojoLabel.setAlignment(Align.center);
        stage.addActor(dojoLabel);

        // RESTART button — top-Y=620 → libgdxY=854-620-56=178
        TextButton restartBtn = UiFactory.makeButton("RESTART", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        restartBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 178f);
        restartBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new DojoSelectScreen(game));
            }
        });
        stage.addActor(restartBtn);

        // BACK TO MENU button — top-Y=700 → libgdxY=854-700-56=98
        TextButton menuBtn = UiFactory.makeButton("MAIN MENU", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        menuBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 98f);
        menuBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new MainMenuScreen(game));
            }
        });
        stage.addActor(menuBtn);
    }

    private String getDojoName(int dojo) {
        switch (dojo) {
            case Constants.DOJO_BAMBOO_MAZE:    return "Bamboo Maze";
            case Constants.DOJO_SHADOW_SANCTUM: return "Shadow Sanctum";
            case Constants.DOJO_VOID_CHAMBER:   return "Void Chamber";
            default:                            return "Unknown";
        }
    }

    private void playClick() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_click.ogg", Sound.class).play(1.0f);
    }

    @Override public void show() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) { game.setScreen(new MainMenuScreen(game)); return true; }
                return false;
            }
        }));
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        game.batch.draw(game.manager.get(BG, Texture.class),
                0, 0, Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT);
        game.batch.end();

        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int w, int h) { viewport.update(w, h, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
    }
}
