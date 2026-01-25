import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // Player stat definitions
        int playerHealth = 100;
        String healthBar = "██████████";
        int playerLevel = 1;
        boolean male = true;
        String playerName = "Rudyard";
        int tenacity = 1;
        int belief = 1;
        int discernment = 1;
        int love = 50;

//        D vs T - Even when  your perception is telling you to stop, this journey is too difficult, do you listen to your persistence and keep walking?

        //Game Logic
        String ansiReset = "\u001B[0m";
        String ansiBold = "\u001b[1m";
        String ansiHide = "\033[?25l";
        String ansiShow = "\033[?25h";
        String[] fractions = {"▏", "▎", "▍", "▌", "▋", "▊", "▉", "█"};
        int choice = 0;
        int choiceMax = 2;
        int result = 0;
        String question = "";
        int destination = 0;

        Scanner scanner = new Scanner(System.in);

        //Launch animation
        System.out.print(ansiHide);
        System.out.println("⊹⊱─────────────⊰⊹");
        System.out.println(ansiBold + "   THE LONG WALK" + ansiReset);
        System.out.println("⊹⊱─────────────⊰⊹");
        System.out.println("");
        System.out.println("     loading:");


        for (int i = 0; i < 8; i++) {
            System.out.print("\r     [" + fractions[i] + "   ]");
            Thread.sleep(100);
        }

        for (int i = 0; i < 8; i++) {
            System.out.print("\r     [█" + fractions[i] + "  ]");
            Thread.sleep(100);
        }

        for (int i = 0; i < 8; i++) {
            System.out.print("\r     [██" + fractions[i] + " ]");
            Thread.sleep(100);
        }

        for (int i = 0; i < 8; i++) {
            System.out.print("\r     [███" + fractions[i] + "]");
            Thread.sleep(100);
        }

        Thread.sleep(1500);

        clearScreen();

        System.out.println("⊹⊱─────────────⊰⊹");
        System.out.println(ansiBold + "   THE LONG WALK" + ansiReset);
        System.out.println("⊹⊱─────────────⊰⊹");

        System.out.println("");
        System.out.println("       Start");
        System.out.println("   (press enter)");
        scanner.nextLine();

        //Story introduction
        displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        System.out.println(ansiShow);
        System.out.println();
        System.out.println("It's dark, and you have been walking for so long through the silent night. As you take one more tired step, you hear distant noises that start to sound like faint memories.");
        System.out.println();

        //Player questions
        System.out.println("What is it they used to call you?");
        playerName = scanner.nextLine();
        System.out.println();

        displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        System.out.println("Hmm, " + ansiBold + playerName + ansiReset + ". That does sound right.");
        System.out.println();

        question = "That has a very masculine feel, doesn't it? \n" + ansiBold + "1)" + ansiReset + " Yes, it does. \n" + ansiBold + "2)" + ansiReset + " Not at all.";
        result = displayQuestion(choice, choiceMax = 2, question, scanner, playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        switch (result) {
            case 1:
                break;
            case 2:
                male = false;
                playerHealth = playerHealth - 30;
                break;
        }

        displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
        question = "As you continue walking, you notice that the path begins to change to a rougher uneven gravel road, and you start to ask, is it your self-determination or your trust in guidance that keeps you going? \n\n" + ansiBold + "1)" + ansiReset + " Self-determination \n" + ansiBold + "2)" + ansiReset + " Trust";
        result = displayQuestion(choice, choiceMax = 2, question, scanner, playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        switch (result) {
            case 1:
                tenacity = tenacity + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 tenacity ✦)");
                System.out.println();
                break;
            case 2:
                belief = belief + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 belief ✦)");
                System.out.println();
                break;
        }

        question = "You have always had some sense of assurance in the direction you walk, even on the most difficult roads. Is it that though, or is your judgment setting the course? \n\n" + ansiBold + "1)" + ansiReset + " Assurance \n" + ansiBold + "2)" + ansiReset + " Judgment";
        result = displayQuestion(choice, choiceMax = 2, question, scanner, playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        switch (result) {
            case 1:
                belief = belief + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 belief ✦)");
                System.out.println();
                break;
            case 2:
                discernment = discernment + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 discernment ✦)");
                System.out.println();
                break;
        }

        question = "Even when your perception is telling you to stop, this journey is too difficult, do you listen to your persistence and keep walking? \n\n" + ansiBold + "1)" + ansiReset + " Perception \n" + ansiBold + "2)" + ansiReset + " Persistence";
        result = displayQuestion(choice, choiceMax = 2, question, scanner, playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        switch (result) {
            case 1:
                discernment = discernment + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 discernment ✦)");
                System.out.println();
                break;
            case 2:
                tenacity = tenacity + 1;
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("(✦ +1 tenacity ✦)");
                System.out.println();
                break;
        }

        question = "That is enough introspection for this time of night, lest you get too tired to continue. Maybe it is best that you find a place to take a rest though.\n\n" + ansiBold + "1)" + ansiReset + " Push on anyway (tenacity) \n" + ansiBold + "2)" + ansiReset + " Stop and rest";
        result = displayQuestion(choice, choiceMax = 2, question, scanner, playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);

        switch (result) {
            case 1:
                if (tenacity > 1) {
                    destination = destination + 1;
                    displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                    System.out.println("You walk for a few more hours before you see a beautiful sunrise cresting the mountains to the East.");
                    System.out.println();
                } else {
                    playerHealth = playerHealth - 20;
                    displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                    System.out.println("You walk for a little less than an hour before you collapse of exhaustion. The next morning you wake up feeling the pain of trying to push through (✦ -20 health ✦).");
                    System.out.println();
                }
                break;
            case 2:
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("You step aside from the road to rest under a large tree. After a few hours of sleep you wake to a beautiful sunrise cresting the mountains to the East.");
                System.out.println();
                break;
        }
    }

    public static int displayQuestion(int choice, int choiceMax, String question, Scanner scanner, int playerHealth, String healthBar, int tenacity, int belief, int discernment, String ansiBold, String ansiReset) {

        while (choice < 1 || choice > choiceMax) {
            System.out.println(question);

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                System.out.println();

                if (choice == 1) {

                } else if (choice == 2 && choice <= choiceMax) {

                } else if (choice == 3 && choice <= choiceMax) {

                } else if (choice == 4 && choice <= choiceMax) {

                } else {
                    displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                    System.out.println("Hmm... that is not clear.");
                    choice = 0;
                }

            } else {
                displayStats(playerHealth, healthBar, tenacity, belief, discernment, ansiBold, ansiReset);
                System.out.println("Hmm... that is not clear.");
                scanner.next();

            }
        }
        return choice;
    }

    public static void displayStats(int playerHealth, String healthBar, int tenacity, int belief, int discernment, String ansiBold, String ansiReset){

        clearScreen();
        healthBar = changeHealthBar(playerHealth, healthBar);
        System.out.println("╔═══════════════════════╗");
        System.out.println(ansiBold + "  Traits: " + ansiReset + "T-" + tenacity + ", B-" + belief + ", D-" + discernment);
        System.out.println(ansiBold + "  Standing: " + ansiReset + "[────●────]");
        System.out.println(ansiBold + "  Health: " + ansiReset + healthBar + " " + playerHealth + "%");
        System.out.println("╚═══════════════════════╝");
        System.out.println();
    }

    public static String changeHealthBar (int playerHealth, String healthBar){

        if (playerHealth == 100) {
            healthBar = "██████████";
        } else if (playerHealth == 90) {
            healthBar = "█████████▒";
        } else if (playerHealth == 80) {
            healthBar = "████████▒▒";
        } else if (playerHealth == 70) {
            healthBar = "███████▒▒▒";
        } else if (playerHealth == 60) {
            healthBar = "██████▒▒▒▒";
        } else if (playerHealth == 50) {
            healthBar = "█████▒▒▒▒▒";
        } else if (playerHealth == 40) {
            healthBar = "████▒▒▒▒▒▒";
        } else if (playerHealth == 30) {
            healthBar = "███▒▒▒▒▒▒▒";
        } else if (playerHealth == 20) {
            healthBar = "██▒▒▒▒▒▒▒▒";
        } else if (playerHealth == 10) {
            healthBar = "█▒▒▒▒▒▒▒▒▒";
        } else if (playerHealth == 0) {
            healthBar = "▒▒▒▒▒▒▒▒▒▒";
        }
        return healthBar;
    }

    public static void clearScreen () {

        System.out.print("\033[H");
        System.out.print("\033[2J");
        System.out.flush();
    }

}
