package org.example;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {
    static void main() {
        //Task1();
        //Task2();
        //Task3();
        //Task4();
        //Task5();
        //Task6();
        //Task7();
        //Task8();
        //Task9();
        //Task11();
        Task13();
    }
    static void Task1() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a month number");
        int number = input.nextInt();
        switch (number) {
            case 1:
                System.out.println("January");
                break;
            case 2:
                System.out.println("February");
                break;
            case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("June");
                break;
            case 7:
                System.out.println("July");
                break;
            case 8:
                System.out.println("August");
                break;
            case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("October");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("December");
                break;
                default:
                    System.out.println("Invalid input");
                    Task1();
        }
    }
    static void Task2() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a month number");
        int number = input.nextInt();
        if (number == 6||number == 7||number == 8) {
            System.out.println("Summer");
        }
        else if (number == 9||number == 10||number == 11) {
            System.out.println("Autumn");
        }
        else if (number ==12 ||number == 1||number ==2) {
            System.out.println("Winter");
        }
        else if (number == 3||number == 4||number==5) {
            System.out.println("Spring");
        }
        else {
            System.out.println("Invalid input");
            Task2();
        }
    }
    static void Task3() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a letter");
        char letter = input.next().charAt(0);
        letter = Character.toUpperCase(letter);
        if (letter =='A' || letter =='O' || letter =='U' || letter =='I'||letter=='E') {
            System.out.println("Vowel");
        }
        else {
            System.out.println("Constant");
        }
}
    static void Task4() {
        double result;
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter 1st number");
        double firstNumber = input.nextDouble();
        System.out.println("Please enter the operation (+,-,*,/)");
        char operation = input.next().charAt(0);
        System.out.println("Please enter 2nd number");
        double secondNumber = input.nextDouble();

        switch (operation) {
            case '+':
                result = firstNumber + secondNumber;
                System.out.println("The result is " + result);
                break;
            case  '-':
                result = firstNumber - secondNumber;
                System.out.println("The result is " + result);
                break;
            case '*':
                result = firstNumber * secondNumber;
                System.out.println("The result is " + result);
                break;
            case  '/':
                result = firstNumber / secondNumber;
                System.out.println("The result is " + result);
                break;
            default:
                System.out.println("Invalid input");
                Task4();
        }
    }
    static void Task5() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a number");
        double number = input.nextDouble();
        if (number>0) {
            System.out.println("The number is positive");
        }
        else {
            System.out.println("The number is negative");
        }
    }
    static void Task6() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a grade");
        char grade = input.next().charAt(0);
        grade = Character.toUpperCase(grade);
        switch (grade) {
            case 'A':
                System.out.println("Marks are 80 or above");
                break;
            case 'B':
                System.out.println("Marks are 60 or above but less than 80");
                break;
            case 'C':
                System.out.println("Marks are 40 or above but less than 60");
                break;
            case 'F':
                System.out.println("Marks are 40 or below");
                break;
            default:
                System.out.println("Invalid grade");
                Task6();
        }
    }
    static void Task7() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a number");
        double number = input.nextDouble();
        if (number%2==0) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
    static void Task8() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter  1st number");
        double firstNumber = input.nextDouble();
        System.out.println("Please enter  2nd number");
        double secondNumber = input.nextDouble();
        System.out.println("Please enter  3rd number");
        double thirdNumber = input.nextDouble();
        if (firstNumber>=secondNumber&&firstNumber>=thirdNumber) {
            if (secondNumber>=thirdNumber) {
                System.out.println(firstNumber +","+secondNumber +","+ thirdNumber);
            }
            else {
                System.out.println(firstNumber +","+thirdNumber +","+ secondNumber);
            }
        }
        else if (secondNumber>=firstNumber&&secondNumber>=thirdNumber) {
            if (firstNumber>=thirdNumber) {
                System.out.println(secondNumber +","+ firstNumber +","+ thirdNumber);
            }
            else {
                System.out.println(secondNumber +","+ thirdNumber +","+ firstNumber);
            }
        }
        else {
            if (firstNumber>=secondNumber) {
                System.out.println(thirdNumber +","+firstNumber +","+ secondNumber);
            }
            else {
                System.out.println(thirdNumber +","+secondNumber +","+ firstNumber);
            }
        }
    }
    static void Task9() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter  1st number");
        double firstNumber = input.nextDouble();
        System.out.println("Please enter  2nd number");
        double secondNumber = input.nextDouble();
        System.out.println("Please enter  3rd number");
        double thirdNumber = input.nextDouble();
        if (firstNumber>=secondNumber&&firstNumber>=thirdNumber) {
            if (secondNumber>=thirdNumber) {
                System.out.println("Max = "+ firstNumber+","+"Min = "+thirdNumber);
            }
            else {
                System.out.println("Max = "+firstNumber +","+"Min = "+secondNumber);
            }
        }
        else if (secondNumber>=firstNumber&&secondNumber>=thirdNumber) {
            if (firstNumber>=thirdNumber) {
                System.out.println("Max = "+secondNumber +","+"Min = "+thirdNumber);
            }
            else {
                System.out.println("Max = "+secondNumber +","+"Min = "+ firstNumber);
            }
        }
        else {
            if (firstNumber>=secondNumber) {
                System.out.println("Max = "+thirdNumber +","+"Min = "+ secondNumber);
            }
            else {
                System.out.println("Max = "+thirdNumber +","+"Min = "+ firstNumber);
            }
        }
    }
    static void Task11() {
        Scanner input = new Scanner(System.in);
        double postiveNumbers=0;
        double negativeNumbers=0;
        double[] numbers=new double[6];
        for (int i=0;i<numbers.length;i++ ) {
            System.out.println("Please enter "+(i+1)+" number");
            numbers[i]=input.nextDouble();
            if (numbers[i]>0) {
                postiveNumbers+=numbers[i];
            }
            else {
                negativeNumbers+=numbers[i];
            }
        }
        System.out.println("The postive numbers is "+postiveNumbers+" and "+negativeNumbers);

    }
    static void Task13(){
        Scanner input = new Scanner(System.in);
        double radius = input.nextDouble();
        System.out.println("The area is "+ (radius*radius*3.14));
    }

}

