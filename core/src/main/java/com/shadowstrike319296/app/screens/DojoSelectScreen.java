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

public class DojoSelectScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/dojo_select.png";

    public DojoSelectScreen(MainGame game) {
        this.game = game;
        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);

        if (!game.manager.isLoaded(BG)) {
            game.manager.load(BG, Texture.class);
            game.manager.finishLoading();
        }

        game.playMusic("sounds/music/music_menu.ogg");
        buildUI();

        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) { goBack(); return true; }
                return false;
            }
        }));
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle  = UiFactory.makeRectStyle(game.manager, game.fontBody);
        TextButton.TextButtonStyle backStyle = UiFactory.makeRectStyle(game.manager, game.fontSmall);
        TextButton.TextButtonStyle selStyle  = UiFactory.makeRectStyle(game.manager, game.fontSmall);
        Label.LabelStyle titleStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label.LabelStyle headStyle  = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle badgeStyle = new Label.LabelStyle(game.fontSmall, new Color(0f, 0.898f, 1f, 1f)); // cyan

        // BACK button — top-Y=20 → libgdxY=854-20-44=790
        TextButton backBtn = UiFactory.makeButton("BACK", backStyle,
                Constants.BTN_BACK_W, Constants.BTN_BACK_H);
        backBtn.setPosition(20f, 790f);
        backBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playBack();
                goBack();
            }
        });
        stage.addActor(backBtn);

        // Heading — top-Y=80 → libgdxY=854-80-40=734
        Label heading = new Label("SELECT A DOJO", titleStyle);
        heading.setSize(300f, 40f);
        heading.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 734f);
        heading.setAlignment(Align.center);
        stage.addActor(heading);

        // ---- DOJO CARD 1: Bamboo Maze (Easy) ----
        // Card top-Y=150 → card libgdxY=854-150-140=564
        addDojoCard(headStyle, badgeStyle, selStyle,
                "BAMBOO MAZE", "Easy",
                564f,
                Constants.DOJO_BAMBOO_MAZE);

        // ---- DOJO CARD 2: Shadow Sanctum (Medium) ----
        // Card top-Y=320 → libgdxY=854-320-140=394
        addDojoCard(headStyle, badgeStyle, selStyle,
                "SHADOW SANCTUM", "Medium",
                394f,
                Constants.DOJO_SHADOW_SANCTUM);

        // ---- DOJO CARD 3: Void Chamber (Hard) ----
        // Card top-Y=490 → libgdxY=854-490-140=224
        addDojoCard(headStyle, badgeStyle, selStyle,
                "VOID CHAMBER", "Hard",
                224f,
                Constants.DOJO_VOID_CHAMBER);
    }

    /**
     * Adds a dojo selection card.
     * @param cardY  bottom-left Y of the 340x140 card in LibGDX coords
     * @param dojoId the dojo constant to pass when selected
     */
    private void addDojoCard(Label.LabelStyle nameStyle, Label.LabelStyle badgeStyle,
                              TextButton.TextButtonStyle selStyle,
                              String name, String difficulty, float cardY, int dojoId) {
        float cardX = (Constants.WORLD_WIDTH - 340f) / 2f;  // centered: (480-340)/2 = 70

        // Dojo name — inside card, near top
        // figma: Dojo Name top-Y relative = card top+10 → ~20px from card top in libgdx (card top = cardY+140-10=cardY+130)
        Label nameLabel = new Label(name, nameStyle);
        nameLabel.setSize(300f, 30f);
        nameLabel.setPosition(cardX + 20f, cardY + 100f);
        nameLabel.setAlignment(Align.center);
        stage.addActor(nameLabel);

        // Difficulty badge — bottom-left of card
        Label badge = new Label(difficulty, badgeStyle);
        badge.setSize(80f, 24f);
        badge.setPosition(cardX + 20f, cardY + 10f);
        badge.setAlignment(Align.left);
        stage.addActor(badge);

        // SELECT button — bottom-right of card
        TextButton selectBtn = UiFactory.makeButton("SELECT", selStyle, 100f, 32f);
        selectBtn.setPosition(cardX + 340f - 100f - 20f, cardY + 6f);
        selectBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                game.selectedDojo = dojoId;
                launchDojo(dojoId);
            }
        });
        stage.addActor(selectBtn);
    }

    private void launchDojo(int dojoId) {
        switch (dojoId) {
            case Constants.DOJO_BAMBOO_MAZE:
                game.setScreen(new BambooMazeScreen(game));
                break;
            case Constants.DOJO_SHADOW_SANCTUM:
                game.setScreen(new ShadowSanctumScreen(game));
                break;
            case Constants.DOJO_VOID_CHAMBER:
                game.setScreen(new VoidChamberScreen(game));
                break;
        }
    }

    private void goBack() {
        game.setScreen(new MainMenuScreen(game));
    }

    private void playClick() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_click.ogg", Sound.class).play(1.0f);
    }

    private void playBack() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_button_back.ogg", Sound.class).play(1.0f);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) { goBack(); return true; }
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
