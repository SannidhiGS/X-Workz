package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class GameRunner {
    public static void main(String[] args) {

        Game game1 = new Game(1, "Chess");
        Game game2 = new Game(2, "Carrom");
        Game game3 = new Game(3, "Ludo");
        Game game4 = new Game(4, "Scrabble");
        Game game5 = new Game(5, "Monopoly");
        Game game6 = new Game(6, "Uno");
        Game game7 = new Game(7, "Clash of Clans");
        Game game8 = new Game(8, "PUBG Mobile");
        Game game9 = new Game(9, "Fortnite");
        Game game10 = new Game(10, "Call of Duty");
        Game game11 = new Game(11, "FIFA");
        Game game12 = new Game(12, "Mario Kart");
        Game game13 = new Game(13, "Minecraft");
        Game game14 = new Game(14, "Valorant");
        Game game15 = new Game(15, "Among Us");
        Game game16 = new Game(16, "Pac-Man");
        Game game17 = new Game(17, "Candy Crush");
        Game game18 = new Game(18, "Angry Birds");
        Game game19 = new Game(19, "Temple Run");
        Game game20 = new Game(20, "Subway Surfers");

        List<Game> games = new ArrayList<>();
        games.add(game1);
        games.add(game2);
        games.add(game3);
        games.add(game4);
        games.add(game5);
        games.add(game6);
        games.add(game7);
        games.add(game8);
        games.add(game9);
        games.add(game10);
        games.add(game11);
        games.add(game12);
        games.add(game13);
        games.add(game14);
        games.add(game15);
        games.add(game16);
        games.add(game17);
        games.add(game18);
        games.add(game19);
        games.add(game20);

        for (Game game : games) {
            System.out.println(game);
        }
    }
}
