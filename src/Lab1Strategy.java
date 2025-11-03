import java.util.Scanner;

public class Lab1Strategy {

    interface Strategy {
        int move();
    }

    static class RideStrategy implements Strategy {
        public int move() {
            return 15;
        }
    }

    static class WalkStrategy implements Strategy {
        public int move() {
            return 5;
        }
    }

    static class FlyStrategy implements Strategy {
        public int move() {
            return 40;
        }
    }

    static class Hero {
        private Strategy strategy;

        public void setStrategy(Strategy strategy) {
            this.strategy = strategy;
        }

        public int move() {
            if (strategy != null){
                return strategy.move();
            }
            else {
                return -1;
            }
        }
    }

    private static Hero hero = new Hero();
    private static int moveSpeed = 0;
    private static int distance = 100;
    private static boolean gameActive = true;

    public static String executeSingleCommand(String inputText) {
        StringBuilder output = new StringBuilder();

        if (!gameActive) {
            output.append("Игра завершена. Выберите лабораторную работу 1 снова для перезапуска.\n");
            return output.toString();
        }

        Scanner scanner = new Scanner(inputText);

        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    hero.setStrategy(new WalkStrategy());
                    moveSpeed = hero.move();
                    output.append("Твой герой теперь идет пешком\n");
                    break;
                case 2:
                    hero.setStrategy(new RideStrategy());
                    moveSpeed = hero.move();
                    output.append("Твой герой теперь скачет на коне\n");
                    break;
                case 3:
                    hero.setStrategy(new FlyStrategy());
                    moveSpeed = hero.move();
                    output.append("Твой герой теперь летит\n");
                    break;
                case 4:
                    distance -= Math.min(moveSpeed, distance);
                    output.append("До пункта назначения " + distance + " километров\n");
                    break;
                default:
                    gameActive = false;
                    output.append("Выход из программы\n");
                    break;
            }
        } else {
            output.append("Введена не цифра!\n");
        }

        scanner.close();

        if (distance <= 0) {
            output.append("Вы в пункте назначения!\n");
            gameActive = false;
        }

        return output.toString();
    }

    public static void resetGame() {
        hero = new Hero();
        moveSpeed = 0;
        distance = 100;
        gameActive = true;
    }

    public static String execute(String inputText) {
        resetGame();
        StringBuilder output = new StringBuilder();
        Scanner scanner = new Scanner(inputText);

        output.append("До пункта назначения " + distance + " километров\n");
        output.append("Выберите метод передвижения: \n 1. Пешком \n 2. На коне \n 3. Летить " +
                "\n 4. Выполнить передвижение \n Любое другое - Выйти\n\n");

        while (gameActive && distance > 0 && scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            String result = executeSingleCommand(String.valueOf(choice));
            output.append(result);
        }

        scanner.close();
        return output.toString();
    }
}