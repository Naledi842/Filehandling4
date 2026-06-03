import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

     public class Main {
         public static void main(String[] args){
             Scanner input = new Scanner(System.in);
             System.out.println("Enter Your Name ");

             String name = input.nextLine();
             try{


             FileWriter writer = new FileWriter("user.txt");
             writer.write(name);
             writer.close();
             System.out.println("Saved Successfully");
         }
         catch(IOException e) {
             System.out.println("Error occured");
         }
         }
   }
