import java.util.Scanner;
import java.util.Random;
public class Main {

    public static void main(String[] args){
Scanner userInput = new Scanner(System.in);
Random random = new Random();
System.out.println(" __          __  _                                  _                   _                   _____      _      \n" +
        " \\ \\        / / | |                                | |                 | |                 / ____|    | |     \n" +
        "  \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___        | |_ ___            | | __ ___   ____ _| |     __ _| | ___ \n" +
        "   \\ \\/  \\/ / _ \\ |/ __m/ _ \\| '_ ` _ \\ / _ \\       | __/ _ \\       _   | |/ _` \\ \\ / / _` | |    / _` | |/ __|\n" +
        "    \\  /\\  /  __/ | (_| (_) | | | | | |  __/       | || (_) |     | |__| | (_| |\\ V / (_| | |___| (_| | | (__ \n" +
        "     \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|        \\__\\___/       \\____/ \\__,_| \\_/ \\__,_|\\_____\\__,_|_|\\___|\n" +
        "                                                                                                              \n" +
        "                                                                                                              ");


System.out.println("What operator do you wanna use? \n 1. Addition \n 2. Subtraction \n 3. Multiplication \n 4. Division \n 5. Others \n 6. Im feeling lucky \n 7. Even or Odd?");
int option = userInput.nextInt();

String firstval = "Enter the first value > ";
String secondval = "Enter the second value > ";

// option 1
if(option == 1){
    System.out.println("---Addition--- \n");
    System.out.print(firstval);
    int firstvalueaddition = userInput.nextInt();

    System.out.print("Enter the second value > ");
    int secondvalueaddition = userInput.nextInt();

    int resultaddition = firstvalueaddition + secondvalueaddition;
    System.out.println("The result is " + resultaddition);
}
// option 2
        if(option == 2){
            System.out.println("---Subtraction--- \n");
            System.out.print(firstval);
            int firstvaluesubtraction = userInput.nextInt();

            System.out.print(secondval);
            int secondvaluesubtraction = userInput.nextInt();

            int resultsubtraction = firstvaluesubtraction - secondvaluesubtraction;
            System.out.println("The result is " + resultsubtraction);
        }
        // option 3

        if(option == 3){
            System.out.println("---Multiplication--- \n");
            System.out.print(firstval);
            int firstvaluemultiplication = userInput.nextInt();

            System.out.print(secondval);
            int secondvaluemultiplication = userInput.nextInt();

            int resultmultiplication = firstvaluemultiplication * secondvaluemultiplication;
            System.out.println("The result is " + resultmultiplication);
        }
if(option == 4){

    System.out.println("---Division--- \n");
    System.out.print(firstval);
    int firstvaluedivision = userInput.nextInt();

    System.out.print(secondval);
    int secondvaluedivision = userInput.nextInt();

    int resultdivision = firstvaluedivision / secondvaluedivision;
    System.out.println("The result is " + resultdivision);
}
if(option == 6){
    double randomoption = random.nextDouble(1, 999999999);
    System.out.println("Today's number is " + randomoption);
    if(randomoption == Math.PI){

        System.out.println("You got PI!");
    }
}
if(option == 7){
    System.out.println("Enter the number");
    int evenorodd = userInput.nextInt();

if(evenorodd % 2 == 0){
System.out.println(evenorodd + " is even");
}
else{
    System.out.println(evenorodd + " is odd");

}
}

if(option == 5){
    System.out.println("What more do you want to calculate? \n 1. Area of a Square \n 2. Circle Radius \n 3. Percentage (increase) \n 4. Percentage (decrease) \n 5. I WANT MORE"); //this line is getting bigger than it should
    int moreoptions = userInput.nextInt();

    if(moreoptions == 1){
        System.out.println("enter the side of the square");
        int side = userInput.nextInt();
        int squarearea = side * side;
        System.out.println("and the result is.... " + squarearea + ". impressive isnt it?");
    }
    if(moreoptions == 2){
        System.out.print("Enter the circumference");
        double circumference = userInput.nextDouble();
        double radius = circumference / (2 * Math.PI);

        System.out.println("and the result is.... " + radius + ". holy shit");
    }
//THERES WAY MORE
    if(moreoptions == 3){
        System.out.println("enter the value");
        double value = userInput.nextDouble();

        System.out.println("enter the percentage");
        double percentage = userInput.nextDouble();

        double resultpercentageadd = value * (1 + (percentage / 100.0));
        System.out.println("and the result is.... " + resultpercentageadd);
    }
    if(moreoptions == 4){
        System.out.println("enter the value");
        double value = userInput.nextDouble();

        System.out.println("enter the percentage");
        double percentage = userInput.nextDouble();

        double resultpercentagedecrease = value * (1 - (percentage / 100.0));
        System.out.println("and the result is.... " + resultpercentagedecrease);
    }

    // MOREEE
    System.out.println("1. Celsius to Fahrenheit \n 2. Fahrenheit to Celsius \n 3. Finances");


    int iwantmoreoptions = userInput.nextInt();
    if(iwantmoreoptions == 1){

        System.out.println("Enter the Celsius value");
        double celsius = userInput.nextDouble();

        double fahrenheitresult = (celsius * 1.8) + 32;
        System.out.println("the result is " + fahrenheitresult);
    }
    if(iwantmoreoptions == 2){

        System.out.println("Enter the Fahrenheit value");
        double fahrenheit = userInput.nextDouble();

        double celsiusresult = (fahrenheit - 32) / 1.8;
        System.out.println("the result is " + celsiusresult);
    }
    if(iwantmoreoptions == 3){
        System.out.println("1. Simple Interest");
        int financeoptions = userInput.nextInt();

        if(financeoptions == 1){

            System.out.println("enter the principal");
            double principal = userInput.nextDouble();

            System.out.println("enter the rate");
            double rate = userInput.nextDouble();

            System.out.println("enter the time (years)");
            double time = userInput.nextDouble();

            double interest = principal * (rate / 100) * time;
            double totalamountinterest = principal + interest;
            System.out.println("the interest amount is " + interest);
            System.out.println("the total amount is " + totalamountinterest);
        }

    }
}
userInput.close();
// i mean, if it works....
        // >_<
    }
}
