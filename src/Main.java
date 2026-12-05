import java.util.Scanner;

public class Main {

    public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.println(" __          __  _                                  _                   _                   _____      _      \n" +
        " \\ \\        / / | |                                | |                 | |                 / ____|    | |     \n" +
        "  \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___        | |_ ___            | | __ ___   ____ _| |     __ _| | ___ \n" +
        "   \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\       | __/ _ \\       _   | |/ _` \\ \\ / / _` | |    / _` | |/ __|\n" +
        "    \\  /\\  /  __/ | (_| (_) | | | | | |  __/       | || (_) |     | |__| | (_| |\\ V / (_| | |___| (_| | | (__ \n" +
        "     \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|        \\__\\___/       \\____/ \\__,_| \\_/ \\__,_|\\_____\\__,_|_|\\___|\n" +
        "                                                                                                              \n" +
        "                                                                                                              ");


System.out.println("What operator do you wanna use? \n 1. Addition \n 2. Subtraction \n 3. Multiplication \n 4. Division \n 5. Others");
int option = scanner.nextInt();

String firstval = "Enter the first value > ";
String secondval = "Enter the second value > ";

// option 1
if(option == 1){
    System.out.println("---Addition--- \n");
    System.out.print(firstval);
    int firstvalueaddition = scanner.nextInt();

    System.out.print("Enter the second value > ");
    int secondvalueaddition = scanner.nextInt();

    int resultaddition = firstvalueaddition + secondvalueaddition;
    System.out.println("The result is " + resultaddition);
}
// option 2
        if(option == 2){
            System.out.println("---Subtraction--- \n");
            System.out.print(firstval);
            int firstvaluesubtraction = scanner.nextInt();

            System.out.print(secondval);
            int secondvaluesubtraction = scanner.nextInt();

            int resultsubtraction = firstvaluesubtraction - secondvaluesubtraction;
            System.out.println("The result is " + resultsubtraction);
        }
        // option 3

        if(option == 3){
            System.out.println("---Multiplication--- \n");
            System.out.print(firstval);
            int firstvaluemultiplication = scanner.nextInt();

            System.out.print(secondval);
            int secondvaluemultiplication = scanner.nextInt();

            int resultmultiplication = firstvaluemultiplication * secondvaluemultiplication;
            System.out.println("The result is " + resultmultiplication);
        }
if(option == 4){
    System.out.println("---Division--- \n");
    System.out.print(firstval);
    int firstvaluedivision = scanner.nextInt();

    System.out.print(secondval);
    int secondvaluedivision = scanner.nextInt();

    int resultdivision = firstvaluedivision / secondvaluedivision;
    System.out.println("The result is " + resultdivision);
}
        // THERES MORE, BABY
// this code right here will be a fucking mess its 1am right now
        System.out.println("What more do you want to calculate? \n 1. Area of a Square \n 2. Circle Radius");
        int moreoptions = scanner.nextInt();

        if(moreoptions == 1){
            System.out.println("enter the side of the square");
                    int side = scanner.nextInt();
            int squarearea = side * side;
                    System.out.println("and the result is.... " + squarearea + ". impressive isnt it?");
        }
        if(moreoptions == 2){
            System.out.print("Enter the circumference");
            double circumference = scanner.nextDouble();
double radius = circumference / (2 * Math.PI);

            System.out.println("and the result is.... " + radius + ". holy shit");

        }




scanner.close();
// i mean, if it works.....
    }
}
