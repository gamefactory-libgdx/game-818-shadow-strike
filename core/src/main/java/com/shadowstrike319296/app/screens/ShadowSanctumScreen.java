package com.shadowstrike319296.app.screens;

import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;

/**
 * Shadow Sanctum dojo — Medium difficulty.
 * Both horizontal and vertical beam sweeps.
 */
public class ShadowSanctumScreen extends BaseGameScreen {

    public ShadowSanctumScreen(MainGame game) {
        super(game,
              Constants.DOJO_SHADOW_SANCTUM,
              "ui/shadow_sanctum_gameplay.png",
              Constants.BEAM_SPEED_MEDIUM,
              Constants.BEAM_SPAWN_INTERVAL_MEDIUM,
              true /* both horizontal and vertical beams */);
    }
}
