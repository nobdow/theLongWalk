import javax.swing.text.FlowView;
import java.util.Scanner;

public class Main {

        // Player stat definitions
        static int playerHealth = 100;
        static String healthBar = "██████████";
        static boolean male = true;
        static String playerName = "Rudyard";
        static int tenacity = 1;
        static int belief = 1;
        static int discernment = 1;
        static int reputation = 5;
        static int reputationBar = 5;

        //Player inventory
        static int rations = 1;

        //Game Logic
        static String ansiReset = "\u001B[0m";
        static String ansiBold = "\u001b[1m";
        static String ansiHide = "\033[?25l";
        static String ansiShow = "\033[?25h";
        static String[] fractions = {"▏", "▎", "▍", "▌", "▋", "▊", "▉", "█"};
        static int choice = 0;
        static int choiceMax = 2;
        static int result = 0;
        static String question = "";
        static int distance = 0;

        static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {


        //Launch animation
//        System.out.print(ansiHide);
//        System.out.println("⊹⊱─────────────⊰⊹");
//        System.out.println(ansiBold + "   THE LONG WALK" + ansiReset);
//        System.out.println("⊹⊱─────────────⊰⊹");
//        System.out.println("");
//        System.out.println("     loading:");
//
//
//        for (int i = 0; i < 8; i++) {
//            System.out.print("\r     [" + fractions[i] + "   ]");
//            Thread.sleep(100);
//        }
//
//        for (int i = 0; i < 8; i++) {
//            System.out.print("\r     [█" + fractions[i] + "  ]");
//            Thread.sleep(100);
//        }
//
//        for (int i = 0; i < 8; i++) {
//            System.out.print("\r     [██" + fractions[i] + " ]");
//            Thread.sleep(100);
//        }
//
//        for (int i = 0; i < 8; i++) {
//            System.out.print("\r     [███" + fractions[i] + "]");
//            Thread.sleep(100);
//        }
//
//        Thread.sleep(1500);
//
//        clearScreen();
//
//        System.out.println("⊹⊱─────────────⊰⊹");
//        System.out.println(ansiBold + "   THE LONG WALK" + ansiReset);
//        System.out.println("⊹⊱─────────────⊰⊹");
//
//        System.out.println("");
//        System.out.println("       Start");
//        System.out.println("   (press enter)");
//        scanner.nextLine();

        //Story introduction
        displayStats();

        System.out.print(ansiShow);
        System.out.println("It's dark, and you have been walking for so long through the silent night. As you take one more tired step, you hear distant noises that start to sound like faint memories.");
        System.out.println();

        //Player questions
        System.out.println("What is it they used to call you?");
        playerName = scanner.nextLine();
        System.out.println();

        displayStats();

        System.out.println("Hmm, " + ansiBold + playerName + ansiReset + ". That does sound right.");

        question = "That has a very masculine feel, doesn't it?";
        result = displayQuestion(2,"Yes, it does.", "Not at all.", "", "");

        switch (result) {
            case 1:
                break;
            case 2:
                male = false;
                break;
        }

        displayStats();
        question = "As you continue walking, you notice that the path begins to change to a rougher uneven gravel road, and you start to ask, what keep you going?";
        result = displayQuestion(2,"Your self-determination", "Trust in guidance", "", "");

        switch (result) {
            case 1:
                tenacity = tenacity + 1;
                displayStats();
                System.out.println("[✦ +1 Tenacity ✦]");
                break;
            case 2:
                belief = belief + 1;
                displayStats();
                System.out.println("[✦ +1 Belief ✦]");
                break;
        }

        question = "You have always had some sense of assurance in the direction you walk, even on the most difficult roads. Is it that though, or is your judgment setting the course?";
        result = displayQuestion(2,"Assurance", "Judgment", "", "");

        switch (result) {
            case 1:
                belief = belief + 1;
                displayStats();
                System.out.println("[✦ +1 Belief ✦]");
                break;
            case 2:
                discernment = discernment + 1;
                displayStats();
                System.out.println("[✦ +1 Discernment ✦]");
                break;
        }

        question = "Even when your perception is telling you to stop, this journey is too difficult, do you listen to your persistence and keep walking?";
        result = displayQuestion(2,"Perception", "Persistence", "", "");

        switch (result) {
            case 1:
                discernment = discernment + 1;
                displayStats();
                System.out.println("[✦ +1 Discernment ✦]");
                break;
            case 2:
                tenacity = tenacity + 1;
                displayStats();
                System.out.println("[✦ +1 Tenacity ✦]");
                break;
        }

        question = "That is enough introspection for this time of night, lest you get too tired to continue. Maybe it is best that you find a place to take a rest though.";
        result = displayQuestion(2,"Push on anyway [Tenacity]", "Stop and rest", "", "");

        switch (result) {
            case 1:
                if (tenacity > 1) {
                    distance = distance + 1;
                    displayStats();
                    System.out.println("You walk for a few more hours before you see a beautiful sunrise cresting the mountains to the East.");
                    checkStatus();
                } else {
                    loseHealth(20);
                    displayStats();
                    System.out.println("You walk for a little less than an hour before you collapse of exhaustion. The next morning you wake up feeling the pain of trying to push through).");
                    System.out.println();
                    System.out.println("[✦ -20 Health ✦]");
                    checkStatus();
                }
                break;
            case 2:
                displayStats();
                System.out.println("You step aside from the road to rest under a large tree. After a few hours of sleep you wake to a beautiful sunrise cresting the mountains to the East.");
                break;
        }

        question = "Rummaging through your backpack, you find your last pack of rations. Do you...";
        result = displayQuestion(3,"Eat it now and start walking", "Look around for another option [Discernment]", "Push on without eating", "");

        switch (result) {
            case 1:
                distance = distance + 1;
                rations = 0;
                displayStats();
                System.out.println("After quickly finishing off the remaining food, you depart attempting to make progress before the sun gets too high.");
                checkStatus();
                break;
            case 2:
                if (discernment == 3) {
                    distance = distance + 1;
                    displayStats();
                    System.out.println("Looking around you spot a bush with little red berries. Remembering these are safe to eat if they are fully ripe, they make for a great breakfast while walking.");
                    checkStatus();
                } else if (discernment == 2) {
                    loseHealth(10);
                    displayStats();
                    System.out.println("Looking around you spot a bush with little red berries but you do not remembering if they are safe to eat so you just start walking although you feel the pains of hunger.");
                    System.out.println();
                    System.out.println("[✦ -10 Health ✦]");
                    checkStatus();
                } else {
                    loseHealth(20);
                    displayStats();
                    System.out.println("Looking around you spot a bush with little red berries but you do not remember if they are safe to eat. Feeling the pains of hunger you try both the ripe and unripe ones anyway but they cause serious stomach distress.");
                    System.out.println();
                    System.out.println("[✦ -20 Health ✦]");
                    checkStatus();                }
                break;
            case 3:
                loseHealth(10);
                distance = distance + 1;
                displayStats();
                System.out.println("Getting going, you try to cover some distance before the sun gets too high but you feel the pains of hunger as you walk.");
                System.out.println();
                System.out.println("[✦ -10 Health ✦]");
                checkStatus();
        }
    }

    public static int displayQuestion(int choiceMax,String choice1, String choice2, String choice3, String choice4) {

        choice = 0;

        while (choice < 1 || choice > choiceMax) {
            System.out.println();
            System.out.println(question);
            System.out.println();
            System.out.println("──────────────────────");

            if (choiceMax >= 1) {
                System.out.print(ansiBold + "⟦1⟧ " + ansiReset);
                System.out.println(choice1);
            }

            if (choiceMax >= 2 && choice <= choiceMax) {
                System.out.print(ansiBold + "⟦2⟧ " + ansiReset);
                System.out.println(choice2);
            }

            if (choiceMax >= 3 && choice <= choiceMax) {
                System.out.print(ansiBold + "⟦3⟧ " + ansiReset);
                System.out.println(choice3);
            }

            if (choiceMax == 4 && choice <= choiceMax) {
                System.out.print(ansiBold + "⟦4⟧ " + ansiReset);
                System.out.println(choice4);
            }
            System.out.println("──────────────────────");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                System.out.println();

                if (choice == 1) {

                } else if (choice == 2 && choice <= choiceMax) {

                } else if (choice == 3 && choice <= choiceMax) {

                } else if (choice == 4 && choice <= choiceMax) {

                } else {
                    displayStats();
                    System.out.println("Hmm... that is not clear.");
                    choice = 0;
                }

            } else {
                displayStats();
                System.out.println("Hmm... that is not clear.");
                scanner.next();

            }
        }
        return choice;
    }

    public static void displayStats(){

        clearScreen();
        changeHealthBar();

        System.out.println("╔═══════════════════════╗");
        System.out.println(ansiBold + "  Traits: " + ansiReset + "T-" + tenacity + ", B-" + belief + ", D-" + discernment);
        System.out.println(ansiBold + "  Health: " + ansiReset + healthBar + " " + playerHealth + "%");
        System.out.println(ansiBold + "  Reputation: " + ansiReset + "[────●────]");
        System.out.println("╚═══════════════════════╝");
        System.out.println();
    }

    public static void loseHealth(int changedHealth) {
        playerHealth = playerHealth - changedHealth;
        if (playerHealth <= 0) {
            playerHealth = 0;
        }
    }
    public static void gainHealth(int changedHealth) {
        playerHealth = playerHealth + changedHealth;
        if (playerHealth >= 100) {
            playerHealth = 100;
        }
    }

    public static void changeHealthBar (){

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
        } else if (playerHealth <= 0) {
            healthBar = "▒▒▒▒▒▒▒▒▒▒";
        }
    }

    public static void changeReputation (){

        if (reputation == 9) {
            healthBar = "[────────●]";
        } else if (reputation == 8) {
            healthBar = "[───────●─]";
        } else if (reputation == 7) {
            healthBar = "[──────●──]";
        } else if (reputation == 6) {
            healthBar = "[─────●───]";
        } else if (reputation == 5) {
            healthBar = "[────●────]";
        } else if (reputation == 4) {
            healthBar = "[───●─────]";
        } else if (reputation == 3) {
            healthBar = "[──●──────]";
        } else if (reputation == 2) {
            healthBar = "[─●───────]";
        } else if (reputation == 1) {
            healthBar = "[●────────]";
        }
    }

    public static void clearScreen () {

        System.out.print("\033[H");
        System.out.print("\033[2J");
        System.out.flush();
    }

    public static void checkStatus() {

        if (distance == 15) {
            question = "Well, you to appear to have finally made it...";
            result = displayQuestion(1,"Win", "", "", "");

            switch (result) {
                case 1:
                    System.out.println("You win!!!");
                    break;
            }
        }

        if (playerHealth <= 0) {
            System.out.println("You lose...");
            System.exit(0);
        }
    }

}
