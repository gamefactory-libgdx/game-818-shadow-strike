package com.shadowstrike319296.app.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;
import com.shadowstrike319296.app.UiFactory;

public class MainMenuScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/main_menu.png";

    public MainMenuScreen(MainGame game) {
        this.game = game;
        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) {
                    Gdx.app.exit();
                    return true;
                }
                return false;
            }
        }));

        if (!game.manager.isLoaded(BG)) {
            game.manager.load(BG, Texture.class);
            game.manager.finishLoading();
        }

        game.playMusic("sounds/music/music_menu.ogg");

        buildUI();
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle = UiFactory.makeRectStyle(game.manager, game.fontBody);

        // Title label
        Label.LabelStyle titleStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label titleLabel = new Label("SHADOW STRIKE", titleStyle);
        titleLabel.setSize(340f, 50f);
        titleLabel.setPosition((Constants.WORLD_WIDTH - 340f) / 2f,
                Constants.WORLD_HEIGHT - 100f - 50f);  // top-Y=100 → libgdxY=704
        titleLabel.setAlignment(com.badlogic.gdx.utils.Align.center);
        stage.addActor(titleLabel);

        // PLAY button — top-Y=220 → libgdxY=854-220-56=578
        TextButton playBtn = UiFactory.makeButton("PLAY", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        playBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 578f);
        playBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new DojoSelectScreen(game));
            }
        });
        stage.addActor(playBtn);

        // SHOP button — top-Y=300 → libgdxY=854-300-56=498
        TextButton shopBtn = UiFactory.makeButton("SHOP", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        shopBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 498f);
        shopBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new ShopScreen(game));
            }
        });
        stage.addActor(shopBtn);

        // LEADERBOARD button — top-Y=380 → libgdxY=854-380-56=418
        TextButton lbBtn = UiFactory.makeButton("LEADERBOARD", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        lbBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 418f);
        lbBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new LeaderboardScreen(game));
            }
        });
        stage.addActor(lbBtn);

        // HOW TO PLAY button — top-Y=460 → libgdxY=854-460-56=338
        TextButton htpBtn = UiFactory.makeButton("HOW TO PLAY", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        htpBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 338f);
        htpBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new HowToPlayScreen(game));
            }
        });
        stage.addActor(htpBtn);

        // SETTINGS button — top-Y=540 → libgdxY=854-540-56=258
        TextButton settingsBtn = UiFactory.makeButton("SETTINGS", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        settingsBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 258f);
        settingsBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new SettingsScreen(game));
            }
        });
        stage.addActor(settingsBtn);

        // Scroll count display — top-right, top-Y=30 → libgdxY=854-30-30=794
        int scrolls = Gdx.app.getPreferences(Constants.PREFS_NAME)
                .getInteger(Constants.PREF_SCROLLS, 0);
        Label.LabelStyle bodyStyle = new Label.LabelStyle(game.fontSmall, new Color(1f, 0.09f, 0.267f, 1f));
        Label scrollLabel = new Label("Scrolls: " + scrolls, bodyStyle);
        scrollLabel.setSize(100f, 30f);
        scrollLabel.setPosition(Constants.WORLD_WIDTH - 100f - 20f, 794f);
        scrollLabel.setAlignment(com.badlogic.gdx.utils.Align.right);
        stage.addActor(scrollLabel);
    }

    private void playClick() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_click.ogg", com.badlogic.gdx.audio.Sound.class).play(1.0f);
    }

    @Override public void show() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) { Gdx.app.exit(); return true; }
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
