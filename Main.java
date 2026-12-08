//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
import java.io.IOException;

//CONSTRUCTOR AND SUPERCLASS
class Character{
    String name;
    int health;
    int maxHealth;
    int cursedEnergy;
    int maxCE;
    int strength;
    int experience;
    int level;
    Random random = new Random();


    Character(String n,int h, int c, int s){
        name = n;
        health = h;
        maxHealth = h;
        cursedEnergy = c;
        maxCE = c;
        strength = s;
        experience = 0;
        level = 1;

    }
    void fight (){
        int r = random.nextInt(100);
        if (health > 25 &&  cursedEnergy >=20) {
            if (r < strength) {

                health -= 20;
                cursedEnergy -= 20;
                experience += 100;
                System.out.println("You won the fight!");
            } else {

                health -= 30;
                cursedEnergy -= 40;
                experience += 20;
                System.out.println("You lost the fight.");

            }
        }

        else{
                System.out.println("You're drained out of health or energy!");
            }



        }

    void cursedTechnique(){


        }
    void domainExpansion(){


        }

    void rest(){
        health = maxHealth;
        cursedEnergy = maxCE;
        System.out.println( name + " is resting!");


    }

    void level(){

        if (experience >= 450){
            experience -= 450;
            level++;
            maxHealth +=15;
            maxCE += 15;
            strength += 5;
            System.out.println("New level unlocked!");

        }
        else{
            System.out.println("Could not level up!");
        }


    }
    void display(){
        System.out.println("Character:" + name );
        System.out.println("Health: " + health +  "/" + maxHealth );
        System.out.println("Strength: " + strength );
        System.out.println("Cursed Energy: " + cursedEnergy + "/" + maxCE);
        System.out.println("Expereience: " + experience );
        System.out.println("Level: " + level);


    }

    void saveProgress(){
        try{
            FileWriter writer = new FileWriter(name + ".txt");
            writer.write(  health + "\n");
            writer.write( maxHealth + "\n");
            writer.write( cursedEnergy + "\n");
            writer.write(  maxCE + "\n");
            writer.write(strength + "\n");
            writer.write(experience + "\n");
            writer.write( level + "\n");


            writer.close();

            System.out.println("Your progress is now being saved.");



        }
        catch(IOException e){
            System.out.println("Progress could not be saved.");
        }

    }

    void loadProgress(){
        try {
            File myFile = new File(name + ".txt");
            Scanner input = new Scanner(myFile);
            System.out.print("Loading Progress...");
            health = input.nextInt();
            maxHealth = input.nextInt();
            cursedEnergy = input.nextInt();
            maxCE = input.nextInt();
            strength = input.nextInt();
            experience = input.nextInt();
            level = input.nextInt();

            input.close();
        }

        catch(FileNotFoundException e){
            System.out.println("No progress was saved. ");


        }

    }

    }

    //SUBCLASS 1: GOJO - CURSED TECH & DOMAIN
    class Gojo extends Character{
        Gojo(){
            super("Gojo", 100, 250, 50);}

            @Override
             void cursedTechnique(){
                if (cursedEnergy >= 100){
                    cursedEnergy -= 100;
                    experience += 100;
                    System.out.println("Hollow Purple!");


                }
                else{
                    System.out.println("Not enough cursed energy ");


                }
            }
            @Override
                    void domainExpansion(){
                if (cursedEnergy >= 300){
                    cursedEnergy -=300;
                    experience+= 150;
                    System.out.println("Unlimited Void!");
                }
                else{
                    System.out.println("Not enough cursed energy!");
                }
            }

    }

//SUBCLASS 2: YUJI - CURSED TECH & DOMAIN
class Yuji extends Character {

    Yuji() {
        super("Yuji", 100, 100, 35);
    }

    @Override
    void cursedTechnique() {
        if (cursedEnergy >= 75) {
            cursedEnergy -= 75;
            experience += 50;
            System.out.println("Black Flash!");


        } else {
            System.out.println("Not enough cursed energy ");


        }
    }

    @Override
    void domainExpansion() {
        if (cursedEnergy >= 150) {
            cursedEnergy -= 150;
            experience += 75;
            System.out.println("Domain Expansion!");
        } else {
            System.out.println("Not enough cursed energy!");
        }

    }

}

//SUBCLASS 3: SUKUNA - CURSED TECH & DOMAIN
class Sukuna extends Character {

    Sukuna() {
        super("Sukuna", 100, 200, 50);
    }

    @Override
    void cursedTechnique() {
        if (cursedEnergy >= 100) {
            cursedEnergy -= 100;
            experience += 100;
            System.out.println("Dismantle!");


        } else {
            System.out.println("Not enough cursed energy ");


        }
    }

    @Override
    void domainExpansion() {
        if (cursedEnergy >= 250) {
            cursedEnergy -=250;
            experience += 125;
            System.out.println("Malevolent Shrine!");
        } else {
            System.out.println("Not enough cursed energy!");
        }
    }
}





public class Main {
    public static void main(String[] args) {

// TO DO: SELECTION MENU, WHILE LOOP, FILE STORAGE , GUI (OPTIONAL)

        Character [] characters = {
        new Gojo(), new Yuji(), new Sukuna()
        };

        Scanner input  = new Scanner(System.in);
        System.out.println("Enter character selection: ");
        System.out.println("1. Gojo");
        System.out.println("2.Yuji");
        System.out.println("3. Sukuna");
        int selection = input.nextInt();

        Character s = characters[selection - 1];






        System.out.println("Enter actions: ");
        System.out.println("1. Fight");
        System.out.println("2. Cursed Technique");
        System.out.println("3. Domain Expansion");
        System.out.println("4. Rest");
        System.out.println("5. Level Up");
        System.out.println("6. Save Progress");
        System.out.println("7. Load Progress");

        System.out.println("8. Exit Game");


    int action  = 0;
    while( action != 8) {

        action = input.nextInt();


        if (action == 1) {
            s.fight();
        } else if (action == 2) {
            s.cursedTechnique();
        } else if (action == 3) {
            s.domainExpansion();

        } else if (action == 4) {
            s.rest();
        } else if (action == 5) {
            s.level();
        }
        else if(action == 6){
            s.saveProgress();
        } else if (action == 7) {
            s.loadProgress();

        } else if (action == 8) {
            System.out.println("You are exiting out of the game!");

        } else {
            System.out.println("Invalid input.");
        }
        s.display();

    }




    }
    }



