import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        cartItem egg = new cartItem("Egg", 10.0, 0, false);
        cartItem milk = new cartItem("Milk", 20.0, 0, false);
        cartItem noodles = new cartItem("Noodles", 30.0, 0, false);

        while (true) {
            System.out.println("-----------------------------------------------------------------");

//            System.out.println("-----------------------------------------------------------------");
            System.out.println("Enter your option: ");
            System.out.println("1. Egg");
            System.out.println("2. Milk");
            System.out.println("3. Noodles");
            System.out.println("if your shopping done press 4");
            int choice = sc.nextInt();
            if (choice == 1) {
                while (true) {

                    System.out.println("5. +1 EGG");
                    System.out.println("6. -1 EGG");
                    System.out.println("7. Done Egg");
                    int choice2 = sc.nextInt();
                    if (choice2 == 5) {
                        egg.setQuantity(egg.getQuantity() + 1);
                        egg.setAddToCart(true);
                    }
                    if (choice2 == 6) {
                        if(egg.getQuantity()>1){
                            egg.setQuantity(egg.getQuantity() - 1);
                        }
                        else {
                            System.out.println("Quantity cannot be less than 1");
                        }
                    }
                    System.out.println("do you want to add more egg?");
                    System.out.println("-------------------------------------");
//                    System.out.println("if not then press 7");

                    if (choice2 == 7) {
                        break;
                    }
                }
            } else if (choice == 2) {
                while (true) {

                    System.out.println("5. +1 litter milk");
                    System.out.println("6. -1 litter milk");
                    System.out.println("7. Done milk");
                    int choice2 = sc.nextInt();
                    if (choice2 == 5) {
                        milk.setQuantity(milk.getQuantity() + 1);
                        milk.setAddToCart(true);
                    }
                    if (choice2 == 6) {
                        if(milk.getQuantity()>1){
                            milk.setQuantity(milk.getQuantity() - 1);
                        }
                        else {
                            System.out.println("Quantity cannot be less than 1");
                        }
                    }
                    System.out.println("do you want to add more milk?");
                    System.out.println("-------------------------------------");
//                    System.out.println("if not then press 7");

                    if (choice2 == 7) {
                        break;
                    }
                }
            } else if (choice == 3) {
                while (true) {
                    System.out.println("5. +1 packet noodles");
                    System.out.println("6. -1 packet noodles");
                    System.out.println("7. Done noodles");
                    int choice2 = sc.nextInt();
                    if (choice2 == 5) {
                        noodles.setQuantity(noodles.getQuantity() + 1);
                        noodles.setAddToCart(true);
                    }
                    if (choice2 == 6) {
                        if(noodles.getQuantity()>1){
                            noodles.setQuantity(noodles.getQuantity() - 1);
                        }
                        else {
                            System.out.println("Quantity cannot be less than 1");
                        }
                    }
                    System.out.println("do you want to add more noodles?");
                    System.out.println("-------------------------------------");

                    if (choice2 == 7) {
                        break;
                    }
                }
            }


        if(choice==4){
            double total=0;
            System.out.println("-----------------your final cart------------");
            if(egg.isAddToCart()){
                System.out.println(egg);
                total+=egg.getQuantity()*egg.getUnitPrice();
            }

            if(milk.isAddToCart()){
                System.out.println(milk);
                total+=milk.getQuantity()*milk.getUnitPrice();
            }

            if(noodles.isAddToCart()){
                System.out.println(noodles);
                total+=noodles.getQuantity()*noodles.getUnitPrice();
            }
            System.out.println("Final amount: "+total + "TK");
            break;
        }

            System.out.println("My cart");
            if(egg.getQuantity()>1){
            System.out.println("egg in cart = "+egg.getQuantity());
            }
            if(milk.getQuantity()>1){

            System.out.println("milk in cart = "+milk.getQuantity()+" litter");
            }
            if(noodles.getQuantity()>1){
            System.out.println("noodles in cart = "+noodles.getQuantity()+" packet");

            }
        }
    }
} 
