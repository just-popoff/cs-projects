package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;
import edu.princeton.cs.algs4.StdDraw;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class Engine {
    TERenderer ter = new TERenderer();
    /* Feel free to change the width and height. */
    public static final int WIDTH = 80;
    public static final int HEIGHT = 40;
    public static final int THIRTEEN = 13;
    public static final int THIRTY = 30;
    public static final int SIXTEEN = 16;
    public static final int TEN = 10;
    public static final int TWELVE = 12;
    public static final int FOURTYEIGHT = 48;
    public static final double FOURSIXFIVE = 46.5;
    public static final int FIFTY = 50;

    private Random rand;
    private Avatar avatar;
    private List<Room> listOfRooms;
    private String stringSeed;
    private TETile[][] finalWorldFrame;
    private String movement;


    public Engine() {
        rand = null;
        listOfRooms = new ArrayList<>();
        finalWorldFrame = new TETile[WIDTH][HEIGHT];
        avatar = null;
        movement = "";
        stringSeed = "";
    }


    /**
     * Method used for exploring a fresh world. This method should handle all inputs,
     * including inputs from the main menu.
     */

    public void interactWithKeyboard() {
        StdDraw.setCanvasSize(WIDTH * SIXTEEN, HEIGHT * SIXTEEN);
        Font fontBig = new Font("Monaco", Font.BOLD, THIRTY);
        StdDraw.setFont(fontBig);
        StdDraw.setXscale(0, WIDTH * SIXTEEN);
        StdDraw.setYscale(0, HEIGHT * SIXTEEN);
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.enableDoubleBuffering();

        drawFirstFrame();
        String gameMode = chooseGameMode();
        switch (gameMode) {
            case "n":
                String gameArgs = gameMode + extractSeed() + "s";
                beginGame(gameArgs);
                break;
            case "l":
                beginGame(gameMode);
                break;
            case "r":
                replayGame();
                break;
            case "q":
                System.exit(0);
                break;
            default:
                System.out.println("Invalid game mode.");
                break;
        }
    }

    public void drawFirstFrame() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.text(WIDTH * 8, HEIGHT * TWELVE, "CS61B: TILE GAME");
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(WIDTH * 8, HEIGHT * TEN, "NEW GAME (N)");
        StdDraw.text(WIDTH * 8, HEIGHT * 8, "LOAD GAME (L)");
        StdDraw.text(WIDTH * 8, HEIGHT * 6, "REPLAY GAME (R)");
        StdDraw.text(WIDTH * 8, HEIGHT * 4, "QUIT GAME (Q)");
        StdDraw.show();
    }

    public String chooseGameMode() {
        String validModes = "nlqr";
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char input = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (validModes.indexOf(input) != -1) {
                    return Character.toString(input);
                }
            }
        }
    }

    public String extractSeed() {
        String s = "";
        char c = 0; // empty character
        while (c != 's') {
            drawSeedInputFrame(s);
            if (StdDraw.hasNextKeyTyped()) {
                c = Character.toLowerCase(StdDraw.nextKeyTyped());
                s += c;
            }
        }
        return s.substring(0, s.length() - 1);
    }

    public void drawSeedInputFrame(String seed) {
        StdDraw.clear(StdDraw.BOOK_RED);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(WIDTH * 8, HEIGHT * TWELVE, "ENTER A SEED");
        StdDraw.text(WIDTH * 8, HEIGHT * TEN, "SEED: " + seed);
        StdDraw.show();
    }

    public void beginGame(String input) {
        TERenderer ter1 = new TERenderer();
        ter1.initialize(WIDTH, HEIGHT + 3, 0, 0);
        interactWithInputString(input);

        boolean isPlaying = true;
        while (isPlaying) {
            if (StdDraw.hasNextKeyTyped()) {
                char inputChar = Character.toLowerCase(StdDraw.nextKeyTyped());
                isPlaying = modifyFrame(inputChar);
            }
            renderHUDFrame("PLAY");
            ter1.renderFrame(this.finalWorldFrame);
        }
        System.exit(0);
    }

    public boolean modifyFrame(char inputC) {
        if (inputC != 'w' && inputC != 'a' && inputC != 's' && inputC != 'd' && inputC != ':' && inputC != 'q') {
            return true; //if other keys are pressed nothing should happen
        }
        if (movement.length() > 0) {
            char l = movement.charAt(movement.length() - 1);
            if (l != ':' && inputC == 'q') {
                return true;
            }
            if (l == ':' && inputC == 'q') { //quit game after saving moves into file
                try {
                    FileWriter writer = new FileWriter("data.txt");
                    int lastIndex = this.movement.length() - 1;
                    writer.write(this.stringSeed + this.movement.substring(0, lastIndex));
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return false;
            }
            if (l == ':' && inputC != 'q') { // don't quit if q is not pressed
                movement = movement.substring(0, movement.length() - 1);
            }
        }
        int avatarXpos = this.avatar.accessX();
        int avatarYpos = this.avatar.accessY();
        int shiftX = 0;
        int shiftY = 0;
        switch (inputC) {
            case 'a':
                shiftX = -1;
                break;
            case 'd':
                shiftX = 1;
                break;
            case 's':
                shiftY = -1;
                break;
            case 'w':
                shiftY = 1;
                break;
            default:
                break;
        }

        //check if player is not aiming at wall and move the avatar
        if (!finalWorldFrame[avatarXpos + shiftX][avatarYpos + shiftY].equals(Tileset.WALL)) {
            finalWorldFrame[avatarXpos][avatarYpos] = Tileset.FLOOR; //replace the previous tile with floor
            finalWorldFrame[avatarXpos + shiftX][avatarYpos + shiftY] = this.avatar.getTile(); //set avatar tile
            this.avatar.modifyX(avatarXpos + shiftX);
            this.avatar.modifyY(avatarYpos + shiftY); // set avatar coordinates
            this.movement += inputC; //record move in movement string
        } else if (inputC == ':' || inputC == 'q') {
            this.movement += inputC;
        }
        return true;
    }

    public void renderHUDFrame(String state) {
        StdDraw.setPenColor(StdDraw.BOOK_LIGHT_BLUE);
        int mouseX = Math.min((int) StdDraw.mouseX(), WIDTH - 1);
        int mouseY = Math.min((int) StdDraw.mouseY(), HEIGHT - 1);
        TETile mouseTile = this.finalWorldFrame[mouseX][mouseY];
        StdDraw.text(4, HEIGHT + 2, mouseTile.description());

        StdDraw.setPenColor(StdDraw.YELLOW);
        if (state.equals("REPLAY")) {
            StdDraw.text(FOURTYEIGHT, HEIGHT + 2, "Press [SPACE] to advance one frame");
        } else if (state.equals("REPLAY OVER")) {
            StdDraw.text(FOURSIXFIVE, HEIGHT + 2, "Type :r to replay from start");
            StdDraw.text(FOURSIXFIVE, HEIGHT + 1, "Type :h to game menu options");
        }
        StdDraw.setPenColor(StdDraw.MAGENTA);
        //@Source: Stackoverflow
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
        Date date = new Date(System.currentTimeMillis());
        StdDraw.text(WIDTH - 8, HEIGHT + 2, formatter.format(date));
        StdDraw.show();
        StdDraw.pause(FIFTY);
    }

    //Source: chatgpt
    public void replayGame() {
        TERenderer ter1 = new TERenderer();
        ter1.initialize(WIDTH, HEIGHT + 3, 0, 0);
        String input = "";
        try { //load the game from file
            FileReader reader = new FileReader("data.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            input = bufferedReader.readLine();
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        //divide the string from the saved file into two parts = seed + moves
        int findseed = input.indexOf("s") + 1;
        interactWithInputString(input.substring(0, findseed));
        String loggedMoves = input.substring(findseed);

        int i = 0;
        String pressedKeys = "";
        boolean playing = true;
        while (playing && i < loggedMoves.length()) {
            renderHUDFrame("REPLAY");
            if (StdDraw.hasNextKeyTyped()) {
                char k = Character.toLowerCase(StdDraw.nextKeyTyped());
                pressedKeys += k;
                if (k == ' ') {
                    modifyFrame(loggedMoves.charAt(i)); //replays the game
                    i++;
                }
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":q")) {
                playing = false;
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":r")) {
                stringSeed = "";
                movement = "";
                listOfRooms = new ArrayList<>();
                replayGame();
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":h")) {
                restartWorld();
                interactWithKeyboard();
            }
            ter1.renderFrame(this.finalWorldFrame);
        }

        StdDraw.clear();
        while (playing) {
            renderHUDFrame("REPLAY OVER");
            ter1.renderFrame(this.finalWorldFrame);
            if (StdDraw.hasNextKeyTyped()) {
                char k = Character.toLowerCase(StdDraw.nextKeyTyped());
                pressedKeys += k;
                modifyFrame(k);
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":q")) {
                playing = false;
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":r")) {
                stringSeed = "";
                movement = "";
                listOfRooms = new ArrayList<>();
                replayGame();
            }
            if (pressedKeys.length() > 1 && pressedKeys.substring(pressedKeys.length() - 2).equals(":h")) {
                restartWorld();
                interactWithKeyboard();
            }
        }
        System.exit(0);
    }

    public void restartWorld() {
        this.rand = null;
        this.avatar = null;
        this.stringSeed = "";
        this.movement = "";
        this.listOfRooms = new ArrayList<>();
    }

    /**
     * Method used for autograding and testing your code. The input string will be a series
     * of characters (for example, "n123sswwdasdassadwas", "n123sss:q", "lwww". The engine should
     * behave exactly as if the user typed these characters into the engine using
     * interactWithKeyboard.
     *
     * Recall that strings ending in ":q" should cause the game to quite save. For example,
     * if we do interactWithInputString("n123sss:q"), we expect the game to run the first
     * 7 commands (n123sss) and then quit and save. If we then do
     * interactWithInputString("l"), we should be back in the exact same state.
     *
     * In other words, running both of these:
     *   - interactWithInputString("n123sss:q")
     *   - interactWithInputString("lww")
     *
     * should yield the exact same world state as:
     *   - interactWithInputString("n123sssww")
     *
     * @param input the input string to feed to your program
     * @return the 2D TETile[][] representing the state of the world
     */
    public TETile[][] interactWithInputString(String input) {
        // passed in as an argument, and return a 2D tile representation of the
        // world that would have been drawn if the same inputs had been given
        // to interactWithKeyboard().
        //
        // See proj3.byow.InputDemo for a demo of how you can make a nice clean interface
        // that works for many different input types.
        // parse input string
        if (input.charAt(0) == 'l') {
            try {
                FileReader reader = new FileReader("data.txt");
                BufferedReader bufferedReader = new BufferedReader(reader);
                input = bufferedReader.readLine() + input.substring(1);
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        int index;
        for (index = 0; index < input.length(); index++) {
            char currentChar = input.charAt(index);
            this.stringSeed += currentChar;
            if (currentChar == 's') {
                index++;
                break;
            }
        }
        // seed the random generator
        Long seed = Long.parseLong(this.stringSeed.substring(1, this.stringSeed.length() - 1));
        rand = new Random(seed);

        // initialize tiles
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                finalWorldFrame[x][y] = Tileset.NOTHING;
            }
        }

        // generate rooms
        int numberOfRooms = 6 + rand.nextInt(6);
        for (int x = 0; x < numberOfRooms; x++) {
            Room z = createRoom(x);
            listOfRooms.add(z);
            drawRoom(z);
        }

        // generate hallways
        UnionFind uf = new UnionFind(listOfRooms.size());
        for (int i = 0; i < listOfRooms.size(); i++) {
            int p = rand.nextInt(listOfRooms.size());
            int q = rand.nextInt(listOfRooms.size());
            Room room1 = listOfRooms.get(p); //select random room at index p
            Room room2 = listOfRooms.get(q); //select random room at index q
            if (!uf.isConnected(p, q)) {
                uf.connect(p, q); //connect in disjoint set
                connect(room1, room2); //connect with hallway
            }
        }
        for (int i = 0; i < numberOfRooms; i++) {
            for (int j = 0; j < numberOfRooms; j++) {
                if (!uf.isConnected(i, j)) {
                    uf.connect(i, j);
                    connect(listOfRooms.get(i), listOfRooms.get(j));
                }
            }
        }
        // random player start position in world
        Room chooseRoom = listOfRooms.get(rand.nextInt(listOfRooms.size()));
        List<Position> roomSize = chooseRoom.getFloors();
        Position choosePosition = roomSize.get(rand.nextInt(roomSize.size()));
        avatar = new Avatar(choosePosition, Tileset.TREE);
        finalWorldFrame[avatar.accessX()][avatar.accessY()] = avatar.getTile();

        // execute saved player moves
        for (; index < input.length(); index++) {
            modifyFrame(input.charAt(index));
        }
        return finalWorldFrame;
    }

    public Room createRoom(int count) {
        Position sPos = randomPos();
        int height = 6 + rand.nextInt(6);
        int width = 6 + rand.nextInt(6);
        Room newRoomObject = new Room(sPos, width, height);
        for (Room r : listOfRooms) {
            if (count <= FIFTY && conflict(r, newRoomObject)) {
                return createRoom(count + 1);
            }
        }
        return newRoomObject;
    }

    public void drawRoom(Room r) {
        for (Position p : r.getFloors()) {
            finalWorldFrame[p.getX()][p.getY()] = Tileset.FLOOR;
        }
        for (Position p : r.getWalls()) {
            finalWorldFrame[p.getX()][p.getY()] = Tileset.WALL;
        }
    }

    public boolean conflict(Room p, Room q) {
        for (Position pa : q.getFloors()) {
            for (Position pb : p.getFloors()) {
                if (Math.abs(pa.getX() - pb.getX()) <= 3 && Math.abs(pa.getY() - pb.getY()) <= 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public Position randomPos() {
        int x = 1 + rand.nextInt(WIDTH - THIRTEEN);
        int y = 1 + rand.nextInt(HEIGHT - THIRTEEN);
        return new Position(x, y);
    }
    public void connect(Room room1, Room room2) {
        List<Position> floorA = room1.getFloors();
        List<Position> floorB = room2.getFloors();

        Position ptA = floorA.get(rand.nextInt(floorA.size()));
        Position ptB = floorB.get(rand.nextInt(floorB.size()));

        Position start = Position.compareX(ptA, ptB) < 0 ? ptA : ptB;
        Position end = start == ptA ? ptB : ptA;

        for (int row = start.getX() - 1; row < end.getX() + 2; row++) {
            for (int col = start.getY() - 1; col < start.getY() + 2; col++) {
                if (col == start.getY() && row >= start.getX() && row <= end.getX()) {
                    finalWorldFrame[row][col] = Tileset.FLOOR;
                } else if (finalWorldFrame[row][col] != Tileset.FLOOR) {
                    finalWorldFrame[row][col] = Tileset.WALL;
                }
            }
        }

        Position corner = new Position(end.getX(), start.getY());
        start = Position.compareY(corner, end) < 0 ? corner : end;
        end = start == corner ? end : corner;

        for (int col = start.getY() - 1; col < end.getY() + 2; col++) {
            for (int row = start.getX() - 1; row < end.getX() + 2; row++) {
                if (row == start.getX() && col >= start.getY() && col <= end.getY()) {
                    finalWorldFrame[row][col] = Tileset.FLOOR;
                } else if (finalWorldFrame[row][col] != Tileset.FLOOR) {
                    finalWorldFrame[row][col] = Tileset.WALL;
                }
            }
        }
    }
}
