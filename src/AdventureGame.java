import java.util.Scanner;
import java.util.Random;

/**
 * Die Klasse AdventureGame implementiert ein textbasiertes Adventure-Spiel.
 * Der Spieler kann zwischen verschiedenen Aktionen wählen und muss verschiedene Herausforderungen meistern,
 * um das Spiel zu gewinnen.
 */
public class AdventureGame {

    // Diese Lösung ist bei weitem nicht perfekt, aber sie funktioniert und erfüllt die Bedingungen

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    private static final int INITIAL_PLAYER_HP = 10;
    private static final int INITIAL_MONSTER_HP = 15;
    private static final int FIST_DAMAGE = 5;
    private static final int SWORD_DAMAGE = 8;
    private static final int MONSTER_DAMAGE = SWORD_DAMAGE-1;

    private enum Weapon {
        FIST, SWORD
    }

    private int playerHP = INITIAL_PLAYER_HP;
    private int monsterHP = INITIAL_MONSTER_HP;
    private String playerName;
    private Weapon playerWeapon = Weapon.FIST;
    private boolean hasSilverRing = false;
    private boolean hasWater = false;

    /**
     * Die main-Methode startet das Spiel, indem eine neue Instanz der AdventureGame-Klasse erstellt wird
     * und die Methode setupPlayer() aufgerufen wird.
     * @param args Die Kommandozeilenargumente (werden in diesem Spiel nicht verwendet)
     */
    public static void main(String[] args) {
        AdventureGame game = new AdventureGame();
        game.setupPlayer();
        game.crossroad();
    }

    private void setupPlayer() {
        System.out.println("Your HP: " + playerHP);
        System.out.println("Your weapon: " + playerWeapon);
        System.out.println("Please enter your name:");
        playerName = SCANNER.nextLine();
        System.out.println("Welcome, " + playerName + ". Let the adventure begin!");
    }

    private void mainGate() {
        while (true) {
            if (hasSilverRing) {
                concludeGame();
                System.exit(0);
            }
            System.out.println("\n--- Main Gate ---");
            System.out.println("A guard stands before you.");
            System.out.println("1: Speak to the guard");
            System.out.println("2: Fight the guard");
            System.out.println("3: Go to the crossroad");
            System.out.println("Your HP: " + playerHP);
            System.out.println("Enemy HP: " + monsterHP);
            System.out.println("Your weapon: " + playerWeapon);
            int choice = Integer.parseInt(SCANNER.nextLine());

            if (choice == 1) {
                speakToGuard();
            } else if (choice == 2) {
                fightGuard();
            } else if (choice == 3) {
                crossroad();
            } else {
                System.out.println("Invalid choice. Choose again.");
            }
        }
    }

    private void speakToGuard() {
        System.out.println("\n--- Speak to Guard ---");
        
        if (monsterHP == INITIAL_MONSTER_HP) {
            System.out.println("Guard: No entry for strangers. Come back later.");
        }
        else if (monsterHP > 0) {
            System.out.println("Guard: Let's finish this before the majesty arrives.");
        } else {
            System.out.println("You've already defeated the guard.");
        }
    }

    /**
     * Die Methode fightGuard() führt einen Kampf gegen den Wachmann durch.
     * Der Spieler und der Wachmann greifen sich abwechselnd an, bis einer von ihnen besiegt ist.
     * Der Schaden, den der Spieler und der Wachmann verursachen, hängt von ihrer Waffe ab.
     * Wenn der Spieler gewinnt, erhält er einen Silberring.
     */
    private void fightGuard() {
        System.out.println("\n--- Fight Guard ---");
        int playerDamage = 0;
        if (playerWeapon == Weapon.FIST) {
            playerDamage = RANDOM.nextInt(FIST_DAMAGE);
        } else if (playerWeapon == Weapon.SWORD) {
            playerDamage = RANDOM.nextInt(SWORD_DAMAGE);
        }
        int enemyDamage = RANDOM.nextInt(MONSTER_DAMAGE);
        System.out.println("You attack the guard and deal " + playerDamage + " damage.");
        monsterHP -= playerDamage;
        if (monsterHP <= 0) {
            System.out.println("The guard falls to the ground!");
            System.out.println("You acquire his Silver Ring.");
            hasSilverRing = true;
        } else {
            System.out.println("The guard attacks you and deals " + enemyDamage + " damage.");
            playerHP -= enemyDamage;
            if (playerHP <= 0) {
                System.out.println("You are defeated.");
                System.exit(0);
            }
        }
    }

    private void crossroad() {
        while (true) {
            System.out.println("\n--- Crossroad ---");
            System.out.println("1: Go north");
            System.out.println("2: Go east");
            System.out.println("3: Go west");
            System.out.println("4: Go south");
            System.out.println("");
            System.out.println("Your HP: " + playerHP);
            System.out.println("Your weapon: " + playerWeapon);
            int choice = Integer.parseInt(SCANNER.nextLine());

            if (choice == 1) {
                north();
            } else if (choice == 2) {
                east();
            } else if (choice == 3) {
                mainGate();
            } else if (choice == 4) {
                south();
            } else {
                System.out.println("Invalid choice. Choose again.");
            }
        }
    }

    private void south( ) {
        System.out.println("\n--- Desert ---");
        if(hasWater) {
            System.out.println("You find a silver ring next to some bones.");
            hasSilverRing = true;
            System.out.println("You find your way back to the crossroad");
            crossroad();
        }
        System.out.println("You are lost in the desert and cannot find your way back.");
        System.out.println("You die from dehydration.");
        System.exit(0);
    }

    private void north() {
        System.out.println("\n--- River ---");
        System.out.println("You rest and recover your HP.");
    if (playerWeapon == Weapon.SWORD) {
            if (hasWater==false) {
                System.out.println("Travelers get scared from your appearence and run away.");
                System.out.println("You find a bottle of water.");
                hasWater = true;
            }
            else {
                System.out.println("You find nothing.");
            }
        }
        playerHP = INITIAL_PLAYER_HP;
        System.out.println("Your HP: " + playerHP);
    }

    private void east() {
        System.out.println("\n--- Forest ---");
        if (playerWeapon == Weapon.FIST) {
            System.out.println("You find a Sword!");
            playerWeapon = Weapon.SWORD;
        } else {
            System.out.println("You find nothing.");
        }
            System.out.println("Your weapon: " + playerWeapon);
    }

    private void concludeGame() {
        System.out.println("\n--- The End ---");
        System.out.println("Guard: You must be the chosen one! Welcome back to the kingdom!");
    }
}