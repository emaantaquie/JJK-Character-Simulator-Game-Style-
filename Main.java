//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;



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
    String message;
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
        if (health > 30 &&  cursedEnergy >=40) {
            if (r < strength) {

                health -= 30;
                cursedEnergy -= 40;
                experience += 100;
               message = "You won the fight!";
            } else {

                health -= 30;
                cursedEnergy -= 40;
                experience += 20;
               message = "You lost the fight.";

            }
        }

        else{
               message = "You're drained out of health or energy!";
            }



        }

    void cursedTechnique(){


        }
    void domainExpansion(){


        }

    void rest(){
        health = maxHealth;
        cursedEnergy = maxCE;
        message = ( name + " is resting!");


    }

    void level(){

        if (experience >= 450){
            experience -= 450;
            level++;
            maxHealth +=15;
            maxCE += 15;
            strength += 5;
           message = ("New level unlocked!");

        }
        else{
            message = ("Could not level up!");
        }


    }
    String displayText(){
        return ("Character:" + name + "\n"
        + "Health: " + health +  "/" + maxHealth + "\n"
        + "Strength: " + strength + "\n"
      + "Cursed Energy: " + cursedEnergy + "/" + maxCE+ "\n"
       + "Experience: " + experience + "\n"
       + "Level: " + level);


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

            message = ("Your progress is now being saved.");



        }
        catch(IOException e){
            message = ("Progress could not be saved.");
        }

    }

    void loadProgress(){
        try {
            File myFile = new File(name + ".txt");
            Scanner input = new Scanner(myFile);
            health = input.nextInt();
            maxHealth = input.nextInt();
            cursedEnergy = input.nextInt();
            maxCE = input.nextInt();
            strength = input.nextInt();
            experience = input.nextInt();
            level = input.nextInt();

            input.close();
            message = ("Loading Progress...");
        }

        catch(FileNotFoundException e){
            message = ("No progress was saved. ");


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

                   message = ("Hollow Purple!");


                }
                else{
                    message =("Not enough cursed energy ");


                }
            }
            @Override
                    void domainExpansion(){
                if (cursedEnergy >= 250){
                    cursedEnergy -=250;
                    experience+= 150;
                    message =("Unlimited Void!");
                }
                else{
                    message =("Not enough cursed energy!");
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
            message =("Black Flash!");


        } else {
            message =("Not enough cursed energy ");


        }
    }

    @Override
    void domainExpansion() {
        if (cursedEnergy >= 100) {
            cursedEnergy -= 100;
            experience += 75;
            message =("Domain Expansion!");
        } else {
            message =("Not enough cursed energy!");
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
            message =("Dismantle!");


        } else {
            message =("Not enough cursed energy ");


        }
    }

    @Override
    void domainExpansion() {
        if (cursedEnergy >= 200) {
            cursedEnergy -=200;
            experience += 125;
            message =("Malevolent Shrine!");
        } else {
            message =("Not enough cursed energy!");
        }
    }
}





public class Main {
    public static void main(String[] args) {

// TO DO: SELECTION MENU - GUI
        Character[] characters = {
                new Gojo(), new Yuji(), new Sukuna()
        };
//PANEL & FRAME 1 - USE FOR CHARACTER SELECTION
        JFrame frame = new JFrame("JJK Character Simulator");
        JPanel panel = new JPanel();
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel charc = new JLabel("Select your chracter");
        JButton gojo = new JButton("Gojo");
        JButton yuji = new JButton("Yuji");
        JButton sukuna = new JButton("Sukuna");

        panel.add(charc);
        panel.add(gojo);
        panel.add(yuji);
        panel.add(sukuna);
        frame.add(panel);
        frame.setVisible(true);


        Character[] s = new Character[1];

        JTextArea display = new JTextArea();
        JLabel start = new JLabel("Start the simulator!");
        display.setEditable(false);

//PANEL2 & FRAME2 - USE FOR ACTIONS, MESSAGES, AND CONNECT TO CHARACTER
        JFrame frame2 = new JFrame("Action Menu");
        JPanel panel2 = new JPanel();
        frame2.setSize(500, 400);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JButton menu = new JButton("Select action ");
        JButton fight = new JButton("1. Fight");
        JButton technique = new JButton("2. Cursed Technique");
        JButton domain = new JButton("3. Domain Expansion");
        JButton rest = new JButton("4. Rest");
        JButton level = new JButton("5. Level Up");
        JButton sProgress = new JButton("6. Save Progress");
        JButton lProgress = new JButton("7. Load Progress");
        JButton exit = new JButton("8. Exit Game");

//DISPLAY INFO & MSGS FOR ACTIONS - IMPLEMENT ACTIONS
        fight.addActionListener(e -> {
            s[0].fight();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        technique.addActionListener(e -> {
            s[0].cursedTechnique();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        domain.addActionListener(e -> {
            s[0].domainExpansion();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        rest.addActionListener(e -> {
            s[0].rest();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        level.addActionListener(e -> {
            s[0].level();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        sProgress.addActionListener(e -> {
            s[0].saveProgress();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        lProgress.addActionListener(e -> {
            s[0].loadProgress();
            display.setText(s[0].displayText());
            start.setText(s[0].message);


        });
        exit.addActionListener(e -> {
            System.exit(0);


        });

        panel2.add(menu);
        panel2.add(fight);
        panel2.add(technique);
        panel2.add(domain);
        panel2.add(rest);
        panel2.add(level);
        panel2.add(sProgress);
        panel2.add(lProgress);
        panel2.add(exit);
        panel2.add(display);
        panel2.add(start);
        frame2.add(panel2);

//DISPLAY INFO AND MSGS FOR SPECIFIC CHARACTER
        gojo.addActionListener(e -> {

            s[0] = characters[0];
            display.setText(s[0].displayText());
            frame.dispose();
            frame2.setVisible(true);

        });
        yuji.addActionListener(e -> {

            s[0] = characters[1];
            display.setText(s[0].displayText());
            frame.dispose();
            frame2.setVisible(true);
        });

        sukuna.addActionListener(e -> {

            s[0] = characters[2];
            display.setText(s[0].displayText());
            frame.dispose();
            frame2.setVisible(true);
        });


    }
}