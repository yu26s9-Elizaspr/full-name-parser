import java.util.Scanner;

public class parser {

    public static void main (String [] args) {
                Scanner input = new Scanner(System.in);

                System.out.println("Please enter your name: ");
                String name = input.nextLine();

                String [] titles = name.split(" ");

                String firstName = titles [0];
                String middleName = titles [1];
                String lastName = titles [2];

        System.out.println("First name : " + firstName);
        System.out.println("Middle name : "+ middleName);
        System.out.println("Last name : "  + lastName);




            }
        }

