package me.sevend.config;

import java.util.List;

/**
 * Represents the main configuration for the Hytale Build Battle plugin.
 * <p>
 * This class is intended to be serialized and deserialized using Gson.
 * All nested classes correspond to sections in config.json.
 * </p>
 */
public class AppConfig {

    // ================================
    // Core Game Control
    // ================================

    /** Global toggles that affect the entire game */
    public GameControl gameControl = new GameControl();

    public static class GameControl {
        /** Instantly join a game upon login */
        public boolean instantJoin = false;

        /** Spawn location in string format: "world,x,y,z,yaw,pitch" */
        public String spawn = "default,0,80,0,90,0";
    }

    // ================================
    // Chat Settings
    // ================================

    /** Controls chat behavior in-game */
    public Chat chat = new Chat();

    public static class Chat {
        /** Enable isolated chat per game map */
        public boolean perMapChat = true;

        /** Block global chat messages during the game */
        public boolean blockGlobalChat = false;
    }

    // ================================
    // Time Manager
    // ================================

    /** Game phase timing configuration in seconds */
    public TimeManager timeManager = new TimeManager();

    public static class TimeManager {
        /** Countdown before the game starts */
        public int starting = 100;

        /** Countdown when lobby is full */
        public int startingWhenFull = 20;

        /** Countdown when choosing a subject */
        public int subject = 20;

        /** Main in-game duration */
        public int inGame = 200;

        /** Voting time each round */
        public int voting = 15;

        /** Ending / win screen duration */
        public int ending = 15;
    }

    // ================================
    // Scoreboard
    // ================================

    /** Scoreboard settings */
    public Scoreboard scoreboard = new Scoreboard();

    public static class Scoreboard {
        /** Enable or disable the scoreboard */
        public boolean enabled = true;

        /** Scoreboard for lobby */
        public TypeScoreboard lobbyScoreboard = new TypeScoreboard(
                265, 320, "&9Server",
                List.of(
                        " ",
                        "&eRank",
                        "{rank}",
                        " ",
                        "Right click your lantern to",
                        "join a game!",
                        " ",
                        "&8play.server.net"
                )
        );

        /** Scoreboard while waiting for game start */
        public TypeScoreboard gameWaitingScoreboard = new TypeScoreboard(
                265, 320, "&9Server",
                List.of(
                        " ",
                        "&ePlayers",
                        "{players}/{max}",
                        " ",
                        "You will have the chance",
                        "to choose a subject soon!",
                        " ",
                        "&8play.server.net"
                )
        );

        /** Scoreboard while waiting for game start */
        public TypeScoreboard subjectScoreboard = new TypeScoreboard(
                265, 320, "&9Server",
                List.of(
                        " ",
                        "&ePlayers",
                        "{players}/{max}",
                        " ",
                        "Click on one of the",
                        "subjects!",
                        " ",
                        "&8play.server.net"
                )
        );

        /** Scoreboard during active gameplay */
        public TypeScoreboard gamePlayingScoreboard = new TypeScoreboard(
                337, 320, "&9Server",
                List.of(
                        " ",
                        "&eBuilding",
                        "{subject}",
                        " ",
                        "&ePlayers",
                        "{players} players",
                        " ",
                        "&eTime Left",
                        "{timer} seconds ",
                        " ",
                        "&8play.server.net"
                )
        );

        /** Scoreboard when the murderer wins */
        public TypeScoreboard votingScoreboard = new TypeScoreboard(
                193, 320, "&9Server",
                List.of(
                        " ",
                        "&eBuilder:",
                        "{builder}",
                        " ",
                        "&8play.server.net"
                )
        );

        /** Scoreboard when the murderer wins */
        public TypeScoreboard gameEndedMurderWinScoreboard = new TypeScoreboard(
                193, 320, "&9Server",
                List.of(
                        " ",
                        "&eWinner:",
                        "{winner}",
                        " ",
                        "&8play.server.net"
                )
        );
    }

    public static class TypeScoreboard {
        public int height;
        public int width;
        public String title;
        public List<String> lines;

        public TypeScoreboard(int height, int width, String title, List<String> lines) {
            this.height = height;
            this.width = width;
            this.title = title;
            this.lines = lines;
        }
    }

    // ================================
    // Player Items
    // ================================

    /** Configuration for items given to players */
    public PlayerItems playerItems = new PlayerItems();

    public static class PlayerItems {
        /** Items given in the lobby */
        public List<ConfiguredItem> lobbyItems = List.of(
                new ConfiguredItem("Recipe_Book_Magic_Air", 0, "tutorial"),
                new ConfiguredItem("Deco_Lantern", 4, "join"),
                new ConfiguredItem("Furniture_Dungeon_Chest_Epic", 8, "stats")
        );

        /** Items given in the waiting room */
        public List<ConfiguredItem> waitingRoomItems = List.of(
                new ConfiguredItem("Recipe_Book_Magic_Air", 4, "tutorial")
        );

        /** Items given in when choosing a subject */
        public List<ConfiguredItem> subjectItems = List.of(
                new ConfiguredItem("Recipe_Book_Magic_Air", 4, "vote")
        );

        /** Items given in when building in slot 8 */
        public ConfiguredItem buildingItem = new ConfiguredItem("Deco_Lantern", 8, "building");

        /** Items given in when voting */
        public List<ConfiguredItem> votingItems = List.of(
                new ConfiguredItem("Cloth_Block_Wool_Black", 0, "vote 0"),
                new ConfiguredItem("Cloth_Block_Wool_Blue", 1, "vote 1"),
                new ConfiguredItem("Cloth_Block_Wool_Green", 2, "vote 2"),
                new ConfiguredItem("Cloth_Block_Wool_Orange", 3, "vote 3"),
                new ConfiguredItem("Cloth_Block_Wool_Yellow", 4, "vote 4")
        );
    }

    public static class ConfiguredItem {
        /** Material name (e.g., BOW, COMPASS, GOLD_INGOT) */
        public String material;

        /** Inventory slot (0–8 hotbar, 9+ inventory) */
        public int slot;

        /** Command executed on use (optional) */
        public String command;

        public ConfiguredItem(String material, int slot, String command) {
            this.material = material;
            this.slot = slot;
            this.command = command;
        }
    }
}