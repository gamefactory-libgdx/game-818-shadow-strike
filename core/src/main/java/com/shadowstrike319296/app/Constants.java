package com.shadowstrike319296.app;

public class Constants {

    // World dimensions
    public static final float WORLD_WIDTH  = 480f;
    public static final float WORLD_HEIGHT = 854f;

    // Player
    public static final float PLAYER_WIDTH      = 60f;
    public static final float PLAYER_HEIGHT     = 100f;
    public static final float PLAYER_START_X    = (WORLD_WIDTH - PLAYER_WIDTH) / 2f;
    public static final float PLAYER_START_Y    = 300f;
    public static final float PLAYER_MOVE_SPEED = 320f;

    // Beams
    public static final float BEAM_THICKNESS       = 18f;
    public static final float BEAM_SPEED_EASY       = 160f;
    public static final float BEAM_SPEED_MEDIUM     = 260f;
    public static final float BEAM_SPEED_HARD       = 380f;
    public static final float BEAM_SPAWN_INTERVAL_EASY   = 2.0f;
    public static final float BEAM_SPAWN_INTERVAL_MEDIUM = 1.4f;
    public static final float BEAM_SPAWN_INTERVAL_HARD   = 0.9f;
    public static final float BEAM_WARN_DURATION    = 0.5f;

    // Lives
    public static final int MAX_LIVES = 3;

    // Scoring
    public static final int SCORE_PER_DODGE         = 10;
    public static final int SCORE_PER_SECOND        = 1;
    public static final int SCROLL_PER_DODGE        = 1;
    public static final int SCROLL_PER_COMBO_BONUS  = 5;

    // Combo
    public static final int  COMBO_THRESHOLD_1 = 5;
    public static final int  COMBO_THRESHOLD_2 = 10;
    public static final int  COMBO_THRESHOLD_3 = 20;
    public static final float COMBO_SCORE_MULT_1 = 1.5f;
    public static final float COMBO_SCORE_MULT_2 = 2.0f;
    public static final float COMBO_SCORE_MULT_3 = 3.0f;
    public static final float COMBO_RESET_GRACE  = 1.0f;

    // Dojo IDs
    public static final int DOJO_BAMBOO_MAZE     = 0;
    public static final int DOJO_SHADOW_SANCTUM  = 1;
    public static final int DOJO_VOID_CHAMBER    = 2;

    // Shop — ninja skin prices (in scrolls)
    public static final int SKIN_BAMBOO_WARRIOR_PRICE  = 0;    // default, free
    public static final int SKIN_SHADOW_MASTER_PRICE   = 80;
    public static final int SKIN_VOID_PHANTOM_PRICE    = 120;
    public static final int SKIN_NEON_STRIKER_PRICE    = 160;
    public static final int SKIN_GOLDEN_SAGE_PRICE     = 220;
    public static final int SKIN_CRIMSON_BLADE_PRICE   = 300;

    // UI — button sizes
    public static final float BTN_WIDE_W   = 280f;
    public static final float BTN_WIDE_H   = 56f;
    public static final float BTN_BACK_W   = 100f;
    public static final float BTN_BACK_H   = 44f;
    public static final float BTN_PAUSE_W  = 50f;
    public static final float BTN_PAUSE_H  = 50f;
    public static final float BTN_SMALL_W  = 130f;
    public static final float BTN_SMALL_H  = 40f;

    // Font sizes
    public static final int FONT_SIZE_TITLE  = 48;
    public static final int FONT_SIZE_BODY   = 28;
    public static final int FONT_SIZE_SMALL  = 20;
    public static final int FONT_SIZE_SCORE  = 36;

    // Leaderboard
    public static final int LEADERBOARD_SIZE = 10;

    // SharedPreferences keys
    public static final String PREFS_NAME       = "ShadowStrikePrefs";
    public static final String PREF_MUSIC       = "musicEnabled";
    public static final String PREF_SFX         = "sfxEnabled";
    public static final String PREF_HIGH_SCORE  = "highScore";
    public static final String PREF_SCROLLS     = "totalScrolls";
    public static final String PREF_SKIN        = "selectedSkin";
    public static final String PREF_LEADERBOARD = "leaderboard";
    public static final String PREF_VIBRATION   = "vibrationEnabled";
    public static final String PREF_SHOW_FPS    = "showFps";
    public static final String PREF_DIFFICULTY  = "difficulty";

    // Owned skins bitmask key (bit 0 = skin0 owned, etc.)
    public static final String PREF_OWNED_SKINS = "ownedSkins";
}
