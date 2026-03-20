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

public class LeaderboardScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/leaderboard.png";

    public LeaderboardScreen(MainGame game) {
        this.game = game;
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

        buildUI();
    }

    /**
     * Saves a score into the top-10 leaderboard in SharedPreferences.
     * Call from GameOverScreen.
     */
    public static void addScore(int score) {
        Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
        int[] scores = loadScores(prefs);

        // Insert and re-sort descending
        for (int i = 0; i < Constants.LEADERBOARD_SIZE; i++) {
            if (score > scores[i]) {
                // Shift down
                for (int j = Constants.LEADERBOARD_SIZE - 1; j > i; j--) {
                    scores[j] = scores[j - 1];
                }
                scores[i] = score;
                break;
            }
        }

        saveScores(prefs, scores);
    }

    private static int[] loadScores(Preferences prefs) {
        int[] scores = new int[Constants.LEADERBOARD_SIZE];
        for (int i = 0; i < Constants.LEADERBOARD_SIZE; i++) {
            scores[i] = prefs.getInteger(Constants.PREF_LEADERBOARD + "_" + i, 0);
        }
        return scores;
    }

    private static void saveScores(Preferences prefs, int[] scores) {
        for (int i = 0; i < Constants.LEADERBOARD_SIZE; i++) {
            prefs.putInteger(Constants.PREF_LEADERBOARD + "_" + i, scores[i]);
        }
        prefs.flush();
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle  = UiFactory.makeRectStyle(game.manager, game.fontBody);
        TextButton.TextButtonStyle backStyle = UiFactory.makeRectStyle(game.manager, game.fontSmall);

        Label.LabelStyle headingStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label.LabelStyle bodyStyle    = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle accentStyle  = new Label.LabelStyle(game.fontBody,  new Color(1f, 0.09f, 0.267f, 1f));

        // BACK button — top-Y=20 → libgdxY=854-20-44=790
        TextButton backBtn = UiFactory.makeButton("BACK", backStyle,
                Constants.BTN_BACK_W, Constants.BTN_BACK_H);
        backBtn.setPosition(20f, 790f);
        backBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new MainMenuScreen(game));
            }
        });
        stage.addActor(backBtn);

        // LEADERBOARD heading — top-Y=110 → libgdxY=854-110-30=714
        Label headingLabel = new Label("LEADERBOARD", headingStyle);
        headingLabel.setSize(300f, 30f);
        headingLabel.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 714f);
        headingLabel.setAlignment(Align.center);
        stage.addActor(headingLabel);

        // Load scores and display 10 rows
        Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
        int[] scores = loadScores(prefs);

        // Row positions: top-Y=140 for rank1 → libgdxY=654, each row height=60, step=65
        float rowStartY = Constants.WORLD_HEIGHT - 140f - 60f; // = 654
        float rowStep   = 65f;

        for (int i = 0; i < Constants.LEADERBOARD_SIZE; i++) {
            float rowY = rowStartY - i * rowStep;
            String rankStr = (i + 1) + ".";
            String scoreStr = scores[i] > 0 ? String.valueOf(scores[i]) : "---";

            Label.LabelStyle rowStyle = (i == 0) ? accentStyle : bodyStyle;
            Label rowLabel = new Label(rankStr + "  " + scoreStr, rowStyle);
            rowLabel.setSize(300f, 60f);
            rowLabel.setPosition(80f, rowY);
            rowLabel.setAlignment(Align.left);
            stage.addActor(rowLabel);
        }

        // MAIN MENU button at bottom — REFRESH button per Figma, but top-Y=810 is off-screen (854-810-56=-12)
        // Place at y=10 (bottom of screen)
        TextButton menuBtn = UiFactory.makeButton("MAIN MENU", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        menuBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 10f);
        menuBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new MainMenuScreen(game));
            }
        });
        stage.addActor(menuBtn);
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
