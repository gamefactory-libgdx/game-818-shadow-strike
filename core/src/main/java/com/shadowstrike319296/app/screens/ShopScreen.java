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

public class ShopScreen implements Screen {

    private final MainGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final Stage stage;

    private static final String BG = "ui/shop.png";

    // Skin definitions
    private static final String[] SKIN_NAMES   = {
        "Bamboo\nWarrior", "Shadow\nMaster", "Void\nPhantom",
        "Neon\nStriker",   "Golden\nSage",   "Crimson\nBlade"
    };
    private static final int[] SKIN_PRICES = {
        Constants.SKIN_BAMBOO_WARRIOR_PRICE,
        Constants.SKIN_SHADOW_MASTER_PRICE,
        Constants.SKIN_VOID_PHANTOM_PRICE,
        Constants.SKIN_NEON_STRIKER_PRICE,
        Constants.SKIN_GOLDEN_SAGE_PRICE,
        Constants.SKIN_CRIMSON_BLADE_PRICE
    };
    // Sprite textures for preview (use robot variants)
    private static final String[] SKIN_SPRITES = {
        "sprites/character/robot_blue.png",
        "sprites/character/robot_green.png",
        "sprites/character/robot_red.png",
        "sprites/character/robot_yellow.png",
        "sprites/character/robot_3Dblue.png",
        "sprites/character/robot_3Dred.png"
    };

    private Preferences prefs;
    private int scrollBalance;
    private int ownedSkins;  // bitmask
    private int selectedSkin;

    private Label scrollBalanceLabel;

    public ShopScreen(MainGame game) {
        this.game = game;
        camera   = new OrthographicCamera();
        viewport = new StretchViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);
        stage    = new Stage(viewport, game.batch);

        if (!game.manager.isLoaded(BG)) {
            game.manager.load(BG, Texture.class);
            game.manager.finishLoading();
        }

        // Load skin sprites
        for (String path : SKIN_SPRITES) {
            if (!game.manager.isLoaded(path)) {
                game.manager.load(path, Texture.class);
            }
        }
        game.manager.finishLoading();

        prefs        = Gdx.app.getPreferences(Constants.PREFS_NAME);
        scrollBalance = prefs.getInteger(Constants.PREF_SCROLLS, 0);
        ownedSkins    = prefs.getInteger(Constants.PREF_OWNED_SKINS, 1); // skin 0 always owned
        selectedSkin  = prefs.getInteger(Constants.PREF_SKIN, 0);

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
        TextButton.TextButtonStyle backStyle  = UiFactory.makeRectStyle(game.manager, game.fontSmall);
        TextButton.TextButtonStyle btnStyle   = UiFactory.makeRectStyle(game.manager, game.fontSmall);
        Label.LabelStyle titleStyle  = new Label.LabelStyle(game.fontTitle, Color.WHITE);
        Label.LabelStyle bodyStyle   = new Label.LabelStyle(game.fontBody,  Color.WHITE);
        Label.LabelStyle smallStyle  = new Label.LabelStyle(game.fontSmall, Color.WHITE);
        Label.LabelStyle goldStyle   = new Label.LabelStyle(game.fontSmall, new Color(1f, 0.843f, 0f, 1f)); // gold

        // BACK button — top-Y=20 → libgdxY=790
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

        // SHOP heading — top-Y=70 → libgdxY=854-70-40=744
        Label heading = new Label("SHOP", titleStyle);
        heading.setSize(300f, 40f);
        heading.setPosition((Constants.WORLD_WIDTH - 300f) / 2f, 744f);
        heading.setAlignment(Align.center);
        stage.addActor(heading);

        // Scrolls display — top-Y=30 → libgdxY=854-30-40=784, x=right@20
        scrollBalanceLabel = new Label("Scrolls: " + scrollBalance, goldStyle);
        scrollBalanceLabel.setSize(140f, 40f);
        scrollBalanceLabel.setPosition(Constants.WORLD_WIDTH - 140f - 20f, 784f);
        scrollBalanceLabel.setAlignment(Align.right);
        stage.addActor(scrollBalanceLabel);

        // 2×3 grid of skin cards
        // Left column X=50, right column X=270
        // Rows (card top-Y FIGMA): 150, 380, 610 → libgdxY = 854-topY-200
        float[] rowY   = { 854f - 150f - 200f, 854f - 380f - 200f, 854f - 610f - 200f };
        float[] colX   = { 50f, 270f };
        int skinIndex  = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 2; col++) {
                if (skinIndex >= 6) break;
                addSkinCard(smallStyle, goldStyle, btnStyle,
                        colX[col], rowY[row], skinIndex);
                skinIndex++;
            }
        }
    }

    private void addSkinCard(Label.LabelStyle nameStyle, Label.LabelStyle priceStyle,
                              TextButton.TextButtonStyle btnStyle,
                              float cardX, float cardY, int skinIdx) {
        final int idx = skinIdx;

        // Skin preview sprite — top portion of card (100px)
        Texture skinTex = game.manager.get(SKIN_SPRITES[skinIdx], Texture.class);
        // We'll draw the sprite in render() — store positions. For now add a label placeholder area.
        // Actually, we'll use the stage to draw a Label overlay. The sprite is rendered in render().
        // Skin name — inside card near bottom of preview area
        Label nameLabel = new Label(SKIN_NAMES[skinIdx], nameStyle);
        nameLabel.setSize(140f, 40f);
        nameLabel.setPosition(cardX + 10f, cardY + 65f);
        nameLabel.setAlignment(Align.center);
        stage.addActor(nameLabel);

        // Price label
        boolean owned = (ownedSkins & (1 << skinIdx)) != 0;
        Label priceLabel;
        if (skinIdx == 0) {
            priceLabel = new Label("FREE", priceStyle);
        } else if (owned) {
            priceLabel = new Label("OWNED", priceStyle);
        } else {
            priceLabel = new Label(SKIN_PRICES[skinIdx] + " scrolls", priceStyle);
        }
        priceLabel.setSize(140f, 20f);
        priceLabel.setPosition(cardX + 10f, cardY + 45f);
        priceLabel.setAlignment(Align.center);
        stage.addActor(priceLabel);

        // BUY / SELECT button at bottom of card
        String btnLabel;
        if (owned) {
            btnLabel = (selectedSkin == skinIdx) ? "EQUIPPED" : "EQUIP";
        } else {
            btnLabel = "BUY";
        }
        TextButton actionBtn = UiFactory.makeButton(btnLabel, btnStyle,
                Constants.BTN_SMALL_W, Constants.BTN_SMALL_H);
        actionBtn.setPosition(cardX + (160f - Constants.BTN_SMALL_W) / 2f, cardY + 4f);
        actionBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                handleSkinAction(idx);
            }
        });
        stage.addActor(actionBtn);
    }

    private void handleSkinAction(int idx) {
        boolean owned = (ownedSkins & (1 << idx)) != 0;
        if (owned) {
            // Equip
            selectedSkin = idx;
            prefs.putInteger(Constants.PREF_SKIN, selectedSkin);
            prefs.flush();
            playClick();
            // Rebuild UI to refresh button labels
            stage.clear();
            buildUI();
        } else {
            // Try to buy
            if (scrollBalance >= SKIN_PRICES[idx]) {
                scrollBalance -= SKIN_PRICES[idx];
                ownedSkins |= (1 << idx);
                selectedSkin = idx;
                prefs.putInteger(Constants.PREF_SCROLLS, scrollBalance);
                prefs.putInteger(Constants.PREF_OWNED_SKINS, ownedSkins);
                prefs.putInteger(Constants.PREF_SKIN, selectedSkin);
                prefs.flush();
                playPowerUp();
                // Rebuild UI
                stage.clear();
                buildUI();
            } else {
                // Not enough scrolls — flash the label or play error sound
                if (game.sfxEnabled)
                    game.manager.get("sounds/sfx/sfx_hit.ogg", Sound.class).play(0.5f);
            }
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

    private void playPowerUp() {
        if (game.sfxEnabled)
            game.manager.get("sounds/sfx/sfx_power_up.ogg", Sound.class).play(1.0f);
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

        // Draw skin preview sprites in card top areas
        float[] rowY = { 854f - 150f - 200f, 854f - 380f - 200f, 854f - 610f - 200f };
        float[] colX = { 50f, 270f };
        int skinIndex = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 2; col++) {
                if (skinIndex >= 6) break;
                float cx = colX[col];
                float cy = rowY[row];
                // Draw sprite in top 100px of card (centered in 160px wide card)
                Texture tex = game.manager.get(SKIN_SPRITES[skinIndex], Texture.class);
                float spriteW = 64f;
                float spriteH = 90f;
                game.batch.draw(tex, cx + (160f - spriteW) / 2f, cy + 200f - 100f - 5f + (100f - spriteH) / 2f,
                        spriteW, spriteH);
                // Highlight selected skin with tint
                if (skinIndex == selectedSkin) {
                    game.batch.setColor(0f, 0.898f, 1f, 0.3f);
                    game.batch.draw(tex, cx + (160f - spriteW) / 2f, cy + 200f - 100f - 5f + (100f - spriteH) / 2f,
                            spriteW, spriteH);
                    game.batch.setColor(Color.WHITE);
                }
                skinIndex++;
            }
        }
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
