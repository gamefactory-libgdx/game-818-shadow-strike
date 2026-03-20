package com.shadowstrike319296.app.screens;

import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;

/**
 * Void Chamber dojo — Hard difficulty.
 * Both horizontal and vertical beam sweeps at high speed.
 */
public class VoidChamberScreen extends BaseGameScreen {

    public VoidChamberScreen(MainGame game) {
        super(game,
              Constants.DOJO_VOID_CHAMBER,
              "ui/void_chamber_gameplay.png",
              Constants.BEAM_SPEED_HARD,
              Constants.BEAM_SPAWN_INTERVAL_HARD,
              true /* both horizontal and vertical beams */);
    }
}
