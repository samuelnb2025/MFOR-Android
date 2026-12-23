Metroid Fusion Open Randomizer v2024.02.10

Special thanks to biospark for his tremendous work in advancing the Metroid Fusion modding scene, to interdpth and P.J.boy for their contributions as well, especially due to the fact that one of P.J.boy's ASM decompilations is what got me interested in GBA modding in the first place. Also thanks to byuu for the bps file format, to Alcaro, the developer of FLIPS, and to everyone who's helped with testing and feedback.

Double click MFOR.exe to launch the Windows app. Select your options, click Generate, then browse to an original copy of the game and press OK to generate a randomized game.

Advanced users can run MFOR.exe <options> from the command line. See the table below for command line options. All defaults are false unless otherwise noted for the setting. The r option will randomly pick a setting for this option.

-file <path>              The full path to a US copy of the game. If this option is omitted, the GUI will launch.
-seed <value>             Optional seed value (random if left blank)
-difficulty <value or r>  Trick difficulty level (0-5 or random, default 0)
-race <t f r>             Generate a race seed with no spoiler log
-hidden <t f r>           ALL items, not just major items, will appear as ? tanks
-limit <t f r>            Limit major items to boss, data, and E-tank locations only
-missiles <t f r>         Missile upgrades enable the missile launcher
-bombs <t f r>            Enable Power Bombs without normal Bombs
-hazards <t f r>          Logic can require hazard runs
-security <t f r>         Each security level must be separately unlocked (by default, highest security level unlocks all lower levels)
-sectors <t f r>          Randomize the layout of the Sectors relative to the Main Deck
-tubes <t f r>            Randomize the tube connections between the sectors (if false, sectors will connect to their adjacent sectors)
-num <#>                  Number of seeds to generate (default 1)
-patch                    Generate a BPS patch with the seed (for easy sharing)
-palettes <options>       Use palette shuffle. Options are <t>ilesets, <b>eams, <s>uits, s<p>rites (EX -palettes ts for tilesets and suits)

If you are new to Fusion randomizer, the goal of the game is to get to the Operations Deck and defeat the SA-X, then trigger the end sequence by starting the propulsion sequence. In order to get the SA-X to appear, you need a certain set of items, which Adam will tell you about in-game. You also need a way to reach the Red door on the Operations Deck (some type of jump, or Speed Booster).

Some Shinespark tricks can come into play on higher difficulties. Above level 0, you may be required to Shinespark through the Quarantine Bay in order to get to the main elevator. At level 2 and up, you may be required to Shinespark through the Super Missile barrier at the entrance of Sector 6. At level 3 and up, you may be required to Shinespark into the Atmospheric Stabilizers in Sector 1 in order to destroy them.

When the difficulty level is set higher than 0, defeating bosses who don't spawn X refills can become required without the Charge Beam. In this case, there will be enough missile tanks available to ensure that you're able to beat the boss. A few extra missile tanks will be placed depending on how high your difficutly level is set - higher difficulty means fewer extra tanks are placed.

Ridley normally requires both Charge Beam and Plasma in order to be considered beatable, but higher difficulty levels have fewer item requirements. At difficulty 3 and above, Plasma may not be required. At difficulty 4 and above, Charge Beam may not be required.

Enemy sets across the station will change with various sets of equipment. In Sector 2, the Zoros will crystalize once you beat Zazabi. They will become Kihunters once you have either Varia or Gravity Suit and Space Jump. In Sector 3, enemies will start spawning in some rooms once you unlock level 2 doors. B.O.X. will be available once you unlock green doors and have the means to destroy it (either Charge Beam or Missiles). In Sector 6, Mega Core-X will require Charge Beam and Missiles, since both are needed to defeat it.

Sector 5 will flood during the course of the game. In order to trigger this, you need to unlock Yellow doors and have some means of getting back down below the flooded area of Sector 5. At present, this means it requires either Wave Beam and some means to climb out of the flooded hallway (some form of Ice, or Hi-Jump), or it requires Gravity Suit and Speed Booster. Either set of items requires Yellow doors to be unlocked. Once you do this, when you return to an entrance of the sector (either the elevator or the left connecting tube), the sector will break and make more areas accessible. Alternatively, if you enter from the tube connection on the right side of the sector, it will break immediately and will remain this way for the rest of the game. Seed logic assumes that the broken state is the normal state, meaning it will expect you to have either Wave and Yellow Doors or Gravity and Speed Booster to get below either version of the room.

If you run into any issues beyond those discussed here, feel free to either post in the Metroid Construction topic, or reach out to me on Discord. My Discord handle is Kazuto88
