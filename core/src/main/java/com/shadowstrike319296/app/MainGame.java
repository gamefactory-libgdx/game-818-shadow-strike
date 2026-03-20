package com.shadowstrike319296.app;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.shadowstrike319296.app.screens.MainMenuScreen;

public class MainGame extends Game {

    public SpriteBatch batch;
    public AssetManager manager;

    // Shared fonts — generated once, used by all screens
    public BitmapFont fontTitle;
    public BitmapFont fontBody;
    public BitmapFont fontSmall;
    public BitmapFont fontScore;

    // Audio state
    public boolean musicEnabled = true;
    public boolean sfxEnabled   = true;
    public Music   currentMusic = null;

    // Selected dojo carried between DojoSelect → GameScreen → GameOver
    public int selectedDojo = Constants.DOJO_BAMBOO_MAZE;

    @Override
    public void create() {
        batch   = new SpriteBatch();
        manager = new AssetManager();

        generateFonts();
        loadCoreAssets();
        manager.finishLoading();

        setScreen(new MainMenuScreen(this));
    }

    // -----------------------------------------------------------------------
    // Font generation
    // -----------------------------------------------------------------------

    private void generateFonts() {
        // Title font: Electroharmonix (sci-fi display)
        FreeTypeFontGenerator titleGen = new FreeTypeFontGenerator(
                Gdx.files.internal("fonts/Electroharmonix.otf"));
        // Body font: Xirod (sci-fi readable)
        FreeTypeFontGenerator bodyGen = new FreeTypeFontGenerator(
                Gdx.files.internal("fonts/Xirod.otf"));

        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();

        // Title font — large
        p.size        = Constants.FONT_SIZE_TITLE;
        p.borderWidth = 3;
        p.borderColor = new Color(0f, 0f, 0f, 0.85f);
        fontTitle = titleGen.generateFont(p);

        // Score font
        p.size        = Constants.FONT_SIZE_SCORE;
        p.borderWidth = 3;
        fontScore = bodyGen.generateFont(p);

        // Body font
        p.size        = Constants.FONT_SIZE_BODY;
        p.borderWidth = 2;
        fontBody = bodyGen.generateFont(p);

        // Small font
        p.size        = Constants.FONT_SIZE_SMALL;
        p.borderWidth = 2;
        fontSmall = bodyGen.generateFont(p);

        titleGen.dispose();
        bodyGen.dispose();
    }

    // -----------------------------------------------------------------------
    // Asset loading
    // -----------------------------------------------------------------------

    private void loadCoreAssets() {
        // UI backgrounds
        manager.load("ui/main_menu.png",                Texture.class);
        manager.load("ui/dojo_select.png",              Texture.class);
        manager.load("ui/bamboo_maze_gameplay.png",     Texture.class);
        manager.load("ui/shadow_sanctum_gameplay.png",  Texture.class);
        manager.load("ui/void_chamber_gameplay.png",    Texture.class);
        manager.load("ui/game_over.png",                Texture.class);
        manager.load("ui/leaderboard.png",              Texture.class);
        manager.load("ui/shop.png",                     Texture.class);
        manager.load("ui/settings.png",                 Texture.class);
        manager.load("ui/how_to_play.png",              Texture.class);

        // UI buttons
        manager.load("ui/buttons/button_rectangle_depth_gradient.png", Texture.class);
        manager.load("ui/buttons/button_rectangle_depth_flat.png",     Texture.class);
        manager.load("ui/buttons/button_round_depth_gradient.png",     Texture.class);
        manager.load("ui/buttons/button_round_depth_flat.png",         Texture.class);

        // Music
        manager.load("sounds/music/music_menu.ogg",      Music.class);
        manager.load("sounds/music/music_gameplay.ogg",  Music.class);
        manager.load("sounds/music/music_game_over.ogg", Music.class);

        // SFX
        manager.load("sounds/sfx/sfx_button_click.ogg",   Sound.class);
        manager.load("sounds/sfx/sfx_button_back.ogg",    Sound.class);
        manager.load("sounds/sfx/sfx_toggle.ogg",         Sound.class);
        manager.load("sounds/sfx/sfx_hit.ogg",            Sound.class);
        manager.load("sounds/sfx/sfx_game_over.ogg",      Sound.class);
        manager.load("sounds/sfx/sfx_power_up.ogg",       Sound.class);
        manager.load("sounds/sfx/sfx_coin.ogg",           Sound.class);
    }

    // -----------------------------------------------------------------------
    // Music helpers
    // -----------------------------------------------------------------------

    /** Start (or keep) looping music. Avoids restart if already playing. */
    public void playMusic(String path) {
        Music requested = manager.get(path, Music.class);
        if (requested == currentMusic && currentMusic.isPlaying()) return;
        if (currentMusic != null) currentMusic.stop();
        currentMusic = requested;
        currentMusic.setLooping(true);
        currentMusic.setVolume(0.7f);
        if (musicEnabled) currentMusic.play();
    }

    /** Play music once (game over jingle — must NOT loop). */
    public void playMusicOnce(String path) {
        if (currentMusic != null) currentMusic.stop();
        currentMusic = manager.get(path, Music.class);
        currentMusic.setLooping(false);
        currentMusic.setVolume(0.7f);
        if (musicEnabled) currentMusic.play();
    }

    // -----------------------------------------------------------------------
    // Lifecycle
    // -----------------------------------------------------------------------

    @Override
    public void dispose() {
        super.dispose();
        batch.dispose();
        manager.dispose();
        fontTitle.dispose();
        fontBody.dispose();
        fontSmall.dispose();
        fontScore.dispose();
    }
}
