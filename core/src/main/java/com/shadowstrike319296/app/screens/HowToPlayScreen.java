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

public class HowToPlayScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/how_to_play.png";

    public HowToPlayScreen(MainGame game) {
        this.game = game;
        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);

        if (!game.manager.isLoaded(BG)) {
            game.manager.load(BG, Texture.class);
            game.manager.finishLoading();
        }

        buildUI();
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.BACK) { goBack(); return true; }
                return false;
            }
        }));
    }

    private void buildUI() {
        TextButton.TextButtonStyle btnStyle    = UiFactory.makeRectStyle(game.manager, game.fontBody);
        TextButton.TextButtonStyle backStyle   = UiFactory.makeRectStyle(game.manager, game.fontSmall);
        Label.LabelStyle headStyle  = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle bodyStyle  = new Label.LabelStyle(game.fontSmall, Color.WHITE);
        Label.LabelStyle titleStyle = new Label.LabelStyle(game.fontTitle, Color.WHITE);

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
        Label heading = new Label("HOW TO PLAY", titleStyle);
        heading.setSize(300f, 40f);
        heading.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 734f);
        heading.setAlignment(Align.center);
        stage.addActor(heading);

        // ---- Card 1: SWIPE MECHANIC ---- top-Y=130 → libgdxY=854-130-20=704
        Label h1 = new Label("SWIPE TO DODGE", headStyle);
        h1.setSize(300f, 20f);
        h1.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 704f);
        h1.setAlignment(Align.center);
        stage.addActor(h1);

        // top-Y=160 → libgdxY=854-160-80=614
        Label d1 = new Label("Drag your finger anywhere on screen to move your ninja. Keep moving to survive!", bodyStyle);
        d1.setSize(260f, 80f);
        d1.setPosition(80f, 614f);
        d1.setAlignment(Align.topLeft);
        d1.setWrap(true);
        stage.addActor(d1);

        // ---- Card 2: DODGE MECHANICS ---- top-Y=280 → libgdxY=854-280-20=554
        Label h2 = new Label("AVOID THE BEAMS", headStyle);
        h2.setSize(300f, 20f);
        h2.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 554f);
        h2.setAlignment(Align.center);
        stage.addActor(h2);

        // top-Y=310 → libgdxY=854-310-80=464
        Label d2 = new Label("Beams flash a warning before striking. Move out of the beam path before it activates!", bodyStyle);
        d2.setSize(260f, 80f);
        d2.setPosition(80f, 464f);
        d2.setAlignment(Align.topLeft);
        d2.setWrap(true);
        stage.addActor(d2);

        // ---- Card 3: COMBO SYSTEM ---- top-Y=430 → libgdxY=854-430-20=404
        Label h3 = new Label("BUILD YOUR COMBO", headStyle);
        h3.setSize(300f, 20f);
        h3.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 404f);
        h3.setAlignment(Align.center);
        stage.addActor(h3);

        // top-Y=460 → libgdxY=854-460-80=314
        Label d3 = new Label("Dodge 5+ beams in a row for 1.5x score. 10+ for 2x. 20+ for 3x multiplier!", bodyStyle);
        d3.setSize(260f, 80f);
        d3.setPosition(80f, 314f);
        d3.setAlignment(Align.topLeft);
        d3.setWrap(true);
        stage.addActor(d3);

        // ---- Card 4: SCORING ---- top-Y=580 → libgdxY=854-580-20=254
        Label h4 = new Label("EARN SCROLLS", headStyle);
        h4.setSize(300f, 20f);
        h4.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 254f);
        h4.setAlignment(Align.center);
        stage.addActor(h4);

        // top-Y=610 → libgdxY=854-610-60=184
        Label d4 = new Label("Earn scrolls by dodging beams. Spend them in the Shop to unlock new ninja skins!", bodyStyle);
        d4.setSize(260f, 60f);
        d4.setPosition(80f, 184f);
        d4.setAlignment(Align.topLeft);
        d4.setWrap(true);
        stage.addActor(d4);

        // GOT IT button — top-Y=800 → libgdxY=854-800-56=-2 → use 10
        TextButton gotItBtn = UiFactory.makeButton("GOT IT!", btnStyle,
                Constants.BTN_WIDE_W, Constants.BTN_WIDE_H);
        gotItBtn.setPosition((Constants.WORLD_WIDTH - Constants.BTN_WIDE_W) / 2f, 10f);
        gotItBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                playClick();
                goBack();
            }
        });
        stage.addActor(gotItBtn);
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
