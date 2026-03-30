import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Hi, welcome to our slot machine");
        int balance = 100;
        boolean running = true;

        while(running){
            System.out.println("Do you want to bet? Y/N");
            System.out.println("Your balance is " + balance + "$");
            char response = scanner.next().charAt(0);
            if(response == 'Y' || response == 'y'){
                System.out.println("How much do you want to bet?");
                int amount = scanner.nextInt();
                if(amount > balance){
                    System.out.println("Insuficient funds");
                    continue;
                }
                else if(amount <= 0){
                    System.out.println("Your bet is to small");
                    continue;
                }
                else{
                    balance -= amount;
                    System.out.println("Your bet is ready. Your bet is " + amount + "$ " + " and your balance is " + balance + "$");
                    int checkWinner = spinRow();
                    if(checkWinner == 1){
                        System.out.println("Jackpot!");
                        balance += amount * 5;
                        System.out.println("You won " + (amount * 5) + " $");
                        System.out.println("Your new balance is " + balance + "$");
                    }
                    else if(checkWinner == 2){
                        System.out.println("You won!");
                        balance += amount * 2;
                        System.out.println("You won " + (amount * 2) + " $");
                        System.out.println("Your new balance is " + balance + "$");
                    }
                    else {
                        System.out.println("You lost");
                        System.out.println("Your balance is " + balance + "$");
                    }
                }
            }
            else if(response == 'N' || response == 'n'){
                running = false;
                System.out.println("Thanks for playing with us. See you!");
            }
            else{
                System.out.println("Invalid input");
            }
        }
        scanner.close();
    }
    static int spinRow(){
        String[] fruits = {"🍒", "🍋", "🍇", "🍉", "🍎"};
        Random random = new Random();
        System.out.println("Spinning...");

        String slot1 = fruits[random.nextInt(fruits.length)];   
        String slot2 = fruits[random.nextInt(fruits.length)];
        String slot3 = fruits[random.nextInt(fruits.length)];

        System.out.println(slot1 + " | " + slot2 + " | " + slot3 + " | ");

        if(slot1.equals(slot2) && slot1.equals(slot3)){
            return 1;
        }
        else if(slot1.equals(slot2) || slot1.equals(slot3) || slot2.equals(slot3)){
            return 2;
        }
        else return 0;
    }
}
