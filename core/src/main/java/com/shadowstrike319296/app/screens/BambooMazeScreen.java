package com.shadowstrike319296.app.screens;

import com.shadowstrike319296.app.Constants;
import com.shadowstrike319296.app.MainGame;

/**
 * Bamboo Maze dojo — Easy difficulty.
 * Horizontal beams only (top-to-bottom / bottom-to-top sweeps).
 */
public class BambooMazeScreen extends BaseGameScreen {

    public BambooMazeScreen(MainGame game) {
        super(game,
              Constants.DOJO_BAMBOO_MAZE,
              "ui/bamboo_maze_gameplay.png",
              Constants.BEAM_SPEED_EASY,
              Constants.BEAM_SPAWN_INTERVAL_EASY,
              false /* horizontal sweeps only */);
    }
}
