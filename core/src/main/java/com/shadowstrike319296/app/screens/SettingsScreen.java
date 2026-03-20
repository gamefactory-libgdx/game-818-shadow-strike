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

public class SettingsScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/settings.png";

    // Track toggle state via labels so we can update them
    private TextButton musicBtn;
    private TextButton sfxBtn;

    public SettingsScreen(MainGame game) {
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

        // Load saved state
        Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
        game.musicEnabled = prefs.getBoolean(Constants.PREF_MUSIC, true);
        game.sfxEnabled   = prefs.getBoolean(Constants.PREF_SFX, true);

        buildUI();
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle  = UiFactory.makeRectStyle(game.manager, game.fontBody);
        TextButton.TextButtonStyle backStyle = UiFactory.makeRectStyle(game.manager, game.fontSmall);

        Label.LabelStyle headingStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label.LabelStyle bodyStyle    = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle smallStyle   = new Label.LabelStyle(game.fontSmall, Color.WHITE);

        // SETTINGS heading — top-Y=80 → libgdxY=854-80-40=734
        Label headingLabel = new Label("SETTINGS", headingStyle);
        headingLabel.setSize(300f, 40f);
        headingLabel.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 734f);
        headingLabel.setAlignment(Align.center);
        stage.addActor(headingLabel);

        // BACK button — top-Y=20 → libgdxY=854-20-44=790
        TextButton backBtn = UiFactory.makeButton("BACK", backStyle,
                Constants.BTN_BACK_W, Constants.BTN_BACK_H);
        backBtn.setPosition(20f, 790f);
        backBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playSound("sounds/sfx/sfx_button_back.ogg");
                game.setScreen(new MainMenuScreen(game));
            }
        });
        stage.addActor(backBtn);

        // --- AUDIO SETTINGS PANEL ---

        // SFX Toggle label — top-Y=160 → libgdxY=854-160-30=664
        Label sfxLabel = new Label("Sound Effects:", smallStyle);
        sfxLabel.setPosition(80f, 664f);
        stage.addActor(sfxLabel);

        sfxBtn = UiFactory.makeButton(game.sfxEnabled ? "ON" : "OFF", btnStyle, 100f, 40f);
        sfxBtn.setPosition(Constants.WORLD_WIDTH - 100f - 80f, 659f);
        sfxBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
                game.sfxEnabled = !game.sfxEnabled;
                prefs.putBoolean(Constants.PREF_SFX, game.sfxEnabled);
                prefs.flush();
                sfxBtn.setText(game.sfxEnabled ? "ON" : "OFF");
                playSound("sounds/sfx/sfx_toggle.ogg");
            }
        });
        stage.addActor(sfxBtn);

        // Music Toggle label — top-Y=200 → libgdxY=854-200-30=624
        Label musicLabel = new Label("Music:", smallStyle);
        musicLabel.setPosition(80f, 624f);
        stage.addActor(musicLabel);

        musicBtn = UiFactory.makeButton(game.musicEnabled ? "ON" : "OFF", btnStyle, 100f, 40f);
        musicBtn.setPosition(Constants.WORLD_WIDTH - 100f - 80f, 619f);
        musicBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                Preferences prefs = Gdx.app.getPreferences(Constants.PREFS_NAME);
                game.musicEnabled = !game.musicEnabled;
                prefs.putBoolean(Constants.PREF_MUSIC, game.musicEnabled);
                prefs.flush();
                musicBtn.setText(game.musicEnabled ? "ON" : "OFF");
                if (game.currentMusic != null) {
                    if (game.musicEnabled) game.currentMusic.play();
                    else game.currentMusic.pause();
                }
                playSound("sounds/sfx/sfx_toggle.ogg");
            }
        });
        stage.addActor(musicBtn);

        // CREDITS button — top-Y=750 → libgdxY=854-750-56=48
        TextButton creditsBtn = UiFactory.makeButton("CREDITS", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        creditsBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 48f);
        creditsBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playSound("sounds/sfx/sfx_button_click.ogg");
                // Credits: show simple info via toast-style label for now
            }
        });
        stage.addActor(creditsBtn);
    }

    private void playSound(String path) {
        if (game.sfxEnabled)
            game.manager.get(path, Sound.class).play(1.0f);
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
