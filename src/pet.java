import java.util.Random;
import java.util.Scanner;

public class pet {

    Random ran = new Random();
    Scanner sc = new Scanner(System.in);

         public String name = sc.nextLine();
         public int tries = 0;
         public int Hunger = ran.nextInt(1, 100);
         public int Energy = ran.nextInt(1, 100);
         public int Mood = ran.nextInt(1, 100);



    public void feed(){
        Hunger -=20;
        Mood +=5;
    }
    public void play(){
        Mood+=20;
        Hunger+=10;
        Energy -=15;
    }
    public void sleep(){
        Energy+=25;
        Hunger+=10;
    }
    public void tick(){
        Hunger +=3;
        Mood -=2 ;
        Energy -= 1;
    }
    public boolean isAlive(){
        boolean a;
        if (Hunger>=100 || Energy<=0 || Mood<=0){
            a=false;
        }
        else{
            a=true;
        }
        return a;
    }
    public void printStatus(){
        System.out.print("Name:" + name + ", ");
        System.out.print("Hunger:"+ Hunger +",");
        System.out.print("Energy:"+Energy+",");
        System.out.println("Mood:"+Mood);


    }
    public void cycleStart() {


        printStatus();
        while (isAlive()) {
            System.out.println("1 - Feed");
            System.out.println("2 - Play");
            System.out.println("3 - Sleep");
            System.out.println("4 - Wait");
            System.out.println("5 - Exit");
            int choose = sc.nextInt();
            if (1<=choose && choose<=5) {
                if (choose==5){
                    System.out.println("Bye");
                    break;
                }
                else {
                    switch (choose) {
                        case 1:
                            feed();
                            break;
                        case 2:
                            play();
                            break;
                        case 3:
                            sleep();
                            break;
                        case 4:
                            Hunger += 5;
                            Mood -= 5;
                            break;

                    }
                }
                tick();
                if (Hunger > 100) {
                    Hunger = 100;
                } else if (Hunger < 0) {
                    Hunger = 0;
                }
                if (Energy > 100) {
                    Energy = 100;
                } else if (Energy < 0) {
                    Energy = 0;
                }
                if (Mood > 100) {
                    Mood = 100;
                } else if (Mood < 0) {
                    Mood = 0;
                }

                printStatus();
                tries ++;
            }
            else{
                break;
            }

        }
        System.out.println("Your pet is dead");
    }
}