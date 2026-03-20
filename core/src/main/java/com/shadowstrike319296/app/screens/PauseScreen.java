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
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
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

public class PauseScreen implements Screen {

    private final MainGame game;
    private final Screen previousScreen;
    private final int dojoId;

    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;
    private final ShapeRenderer shape;

    public PauseScreen(MainGame game, Screen previousScreen, int dojoId) {
        this.game           = game;
        this.previousScreen = previousScreen;
        this.dojoId         = dojoId;

        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);
        shape    = new ShapeRenderer();

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) {
                    returnToGame();
                    return true;
                }
                return false;
            }
        }));

        buildUI();
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle = UiFactory.makeRectStyle(game.manager, game.fontBody);

        // Title
        Label.LabelStyle titleStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label title = new Label("PAUSED", titleStyle);
        title.setSize(300f, 60f);
        title.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 620f);
        title.setAlignment(Align.center);
        stage.addActor(title);

        // RESUME — libgdxY = 854-340-56=458
        TextButton resumeBtn = UiFactory.makeButton("RESUME", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        resumeBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 458f);
        resumeBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                returnToGame();
            }
        });
        stage.addActor(resumeBtn);

        // RESTART — libgdxY = 854-420-56=378
        TextButton restartBtn = UiFactory.makeButton("RESTART", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        restartBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 378f);
        restartBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                restart();
            }
        });
        stage.addActor(restartBtn);

        // MAIN MENU — libgdxY = 854-500-56=298
        TextButton menuBtn = UiFactory.makeButton("MAIN MENU", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        menuBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 298f);
        menuBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.setScreen(new MainMenuScreen(game));
            }
        });
        stage.addActor(menuBtn);
    }

    private void returnToGame() {
        game.setScreen(previousScreen);
    }

    private void restart() {
        Screen newGame;
        switch (dojoId) {
            case Constants.DOJO_SHADOW_SANCTUM:
                newGame = new ShadowSanctumScreen(game);
                break;
            case Constants.DOJO_VOID_CHAMBER:
                newGame = new VoidChamberScreen(game);
                break;
            default:
                newGame = new BambooMazeScreen(game);
                break;
        }
        game.setScreen(newGame);
    }

    private void playClick() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_click.ogg", Sound.class).play(1.0f);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) {
                    returnToGame();
                    return true;
                }
                return false;
            }
        }));
    }

    @Override
    public void render(float delta) {
        // Draw semi-transparent dark overlay
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shape.setProjectionMatrix(camera.combined);
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0f, 0f, 0f, 0.75f);
        shape.rect(0, 0, Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT);
        shape.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);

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
        shape.dispose();
    }
}
