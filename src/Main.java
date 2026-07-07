import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        Random random = new Random();

        String player = "P";
        String castle = "C";

        int mapSize = 5;

        int playerX = 1;
        int playerY = mapSize;
        int playerLives = 3;

        int step = 0;

        int castleX = random.nextInt(mapSize);
        int castleY = 0;

        String[][] map = getMapArray(mapSize);

        // Минимум 20% клеток заполнено монстрами
        // Максимум 80% клеток заполнено монстрами
        int minMonstersCount = (int) ((mapSize * mapSize) * 0.2f);
        int maxMonstersCount = (int) ((mapSize * mapSize) * 0.8f);
        int countMonsters = (int) (Math.random() * (maxMonstersCount - minMonstersCount + 1)) + minMonstersCount;

        addMonsters(map, mapSize, countMonsters, random);
        map[castleY][castleX] = castle;

        System.out.println("Welcome to the game!" + "\n"
                + "=========================" + "\n"
                + "Are you ready? (Yes or No)");

        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();

        System.out.println(answer);

        switch(answer.toLowerCase())
        {
            case "yes" -> {
                System.out.println("Game started...");

                System.out.println("Choose difficulty: " + "\n"
                        + "Easy, Normal, Hard");
                List<String> difficulties = new ArrayList<>();

                difficulties.add("easy");
                difficulties.add("normal");
                difficulties.add("hard");

                String choosedDifficulty = scanner.nextLine();
                while(!difficulties.contains(choosedDifficulty.toLowerCase()))
                {
                    System.out.println("Choose difficulty: " + "\n"
                            + "Easy, Normal, Hard");
                    choosedDifficulty = scanner.nextLine();
                }

                System.out.println("Your choose:" + "\n"
                            + choosedDifficulty);

                while(true)
                {
                    map[playerY - 1][playerX - 1] = player;

                    outputMap(map, playerLives);

                    System.out.println("Choose next move for your player: (x, y)");

                    int x = scanner.nextInt();
                    int y = scanner.nextInt();

                    boolean isValidMove = (Math.abs(x - playerX) == 1 && y == playerY) ||
                            (Math.abs(y - playerY) == 1 && x == playerX);

                    if(!isValidMove)
                    {
                        System.out.println("Not valid move");
                    }
                    else
                    {
                        step++;
                        if (map[y - 1][x - 1].equals(" "))
                        {
                            map[playerY - 1][playerX - 1] = " ";

                            playerX = x;
                            playerY = y;

                            System.out.println("Your player moved to:" + playerX + ", " + playerY + "\n"
                                    + "Step number: " + step);
                        }
                        else if(map[y - 1][x - 1].equals("S") || map[y - 1][x - 1].equals("B"))
                        {
                            System.out.println("Monster attacked you!" + "\n"
                            + "To win you need to solve math task!");

                            int multiplier = 1;
                            if (map[y - 1][x - 1].equals("B"))
                            {
                                multiplier += 1;
                            }

                            if (monsterFight(choosedDifficulty, random, scanner, multiplier))
                            {
                                System.out.println("You win a monster with your math skills!");

                                map[playerY - 1][playerX - 1] = "  ";

                                playerX = x;
                                playerY = y;
                            }
                            else
                            {
                                System.out.println("Unfortunately, your math skills was not enough to win monster :(");

                                playerLives--;

                                if(isPlayerDead(playerLives))
                                {
                                    System.out.println("Unfortunately, you died(");
                                    break;
                                }
                            }
                        }
                        else if(map[y - 1][x - 1].equals("C"))
                        {
                            System.out.println("You arrived to the castle!");
                            break;
                        }
                    }
                }
            }
        }
    }

    private static boolean isPlayerDead(int lives)
    {
        return lives <= 0;
    }

    private static String[][] getMapArray(int mapSize)
    {
        String[][] mapArray = new String[mapSize][mapSize];

        for (int y = 0; y < mapSize; y++) {
            for (int x = 0; x < mapSize; x++) {
                mapArray[y][x] = " ";
            }
        }

        return mapArray;
    }

    private static void addMonsters(String[][] mapArray, int mapSize, int monstersCount, Random random)
    {
        List<String> monsters = new ArrayList<>();

        monsters.add("S");
        monsters.add("B");

        for (int i = 0; i <= monstersCount; i++) {
            String currentMonster = monsters.get(random.nextInt(2));
            mapArray[random.nextInt(mapSize - 1)][random.nextInt(mapSize)] = currentMonster;
        }
    }

    private static boolean monsterFight(String difficulty, Random random, Scanner scanner, int multiplier)
    {
        int a = 0;
        int b = 0;

        switch (difficulty)
        {
            case "easy" ->
            {
                a = random.nextInt(100);
                b = random.nextInt(100);
            }
            case "normal" ->
            {
                a = random.nextInt(300);
                b = random.nextInt(300);
            }
            case "hard" ->
            {
                a = random.nextInt(1000);
                b = random.nextInt(1000);
            }
        }

        a *= multiplier;
        b *= multiplier;

        int trueAnswer = a * multiplier + b;

        System.out.println("Your math task is:" + "\n"
                + a + " + " + b + " = ?");

        int answer = scanner.nextInt();

        return answer == trueAnswer;
    }

    private static void outputMap(String[][] map, int lives) {
        String leftBlock = "| ";
        String rightBlock = "|";
        String wall = "+ —— + —— + —— + —— +";

        for (String[] raw : map) {
            System.out.println(wall);
            for (String col : raw) {
                System.out.print(leftBlock + col + " ");
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);


        System.out.println("Player lives:\t" + lives + "\n");
    }
}