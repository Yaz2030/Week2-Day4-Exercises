//
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionsExercise {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        /*1. Write a Java program to print
//        the sum (addition), multiply, subtract, divide and remainder of
//two numbers , takes two numbers as input
//Test Data:
//Input first number: 125
//Input second number: 24
//Expected Output :
//125 + 24 = 149
//125 - 24 = 101
//125 x 24 = 3000
//125 / 24 = 5
//125 mod 24 = 5  */
//
//
//
//
        int num1;
        int num2;
        System.out.println("Input first number: ");
        try {
            num1 = sc.nextInt();

            System.out.println("Input second number: ");
                num2 = sc.nextInt();
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));

                    System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                    System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));
                }catch (ArithmeticException e){
                    System.out.println("You cannot divide by zero.");
                }
            catch (InputMismatchException e){
                System.out.println("Enter just an integer number!");

        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");

        }






//
//
//
//        /*2. Write a Java program that takes a number as input
//         and prints its multiplication table up to 10.
//Test Data:
//Input a number: 8
//Output :
//8 x 1 = 8
//8 x 2 = 16
//8 x 3 = 24
//...
//8 x 10 = 80  */
        System.out.print("Input a number: ");
        try {
            int num = sc.nextInt();
            for (int i = 1; i <= 10; i++){
                System.out.println(num + " x " + i + " = " + num * i);
            }
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }



//
//        /*3. Write a Java program to print the area and perimeter of a circle.
//        * Test Data:
//Radius = 7.5
//Expected Output
//Perimeter is = 47.12388980384689
//Area is = 176.71458676442586  */
//
        System.out.println("Calculate the perimeter and area of a circle, enter the below pls.");
        System.out.print("Radius: ");
        try {
            double r = sc.nextDouble();
            checkRadius(r);
            System.out.println("Perimeter is: " + (r * 3.14 * 2));
            System.out.println("Area is: " + (r * 3.14 * r));
        }catch (InputMismatchException e){
            System.out.println("Sorry, enter a double or integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//        /*4. Java program to find out the average of a set of integers
//Enter the count of numbers:
//5
//Enter an integer:
//3
//Enter an integer:
//8
//Enter an integer:
//6
//Enter an integer:
//7
//Enter an integer:
//2
//The average is: 5.2  */
//
        System.out.print("Enter the count of numbers: ");
        try {
            int count = sc.nextInt();
            checkCountNotZero(count);
            double sum = 0;
            for (int i = count; i >= 1; i--) {
                System.out.println("Enter an integer:");
                int number = sc.nextInt();
                sum += number;
            }

            System.out.print("The average number is: " + sum/count);
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//
//        /*5. Write a Java program that accepts three integers as input, adds the first two integers
//together, and then determines whether the sum is equal to the third integer.
//
//Sample Output:
//Input the first number : 5
//Input the second number: 10
//Input the third number : 15
//The result is: true  --------
//Input the first number : 10
//Input the second number: 20
//Input the third number : 25
//The result is: false  */
        try {
            System.out.print("Input the first number: ");
            int num = sc.nextInt();
            System.out.print("Input the second number: ");
            int num2 = sc.nextInt();
            System.out.print("Input the third number: ");
            int num3 = sc.nextInt();

            if (num + num2 == num3) {
                System.out.println("The result is: true");
            } else {
                System.out.println("The result is: false");
            }
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//        /*6. Write a Java program to reverse a word.
//Sample Output:
//Input a word: dsaf
//Reverse word: fasd
//*/
//
//
        // There os no necessary to write try-catch here.
        System.out.print("Input a word: ");
        String word = sc.nextLine();
        String reversedWord = "";

        for (int i = word.length() - 1 ; i >= 0; i--){
            reversedWord += word.charAt(i);
        }
        System.out.print("Reverse word: " + reversedWord);
//
//
//
//
//
//
//
//
//        /*7 -  Java program to check whether the given number is even or odd
//Enter a number:
//33
//The number is Odd
//Enter a number:
//24
//The number is Even  */
//
//
        System.out.print("Enter a number: ");
        try {
            int num = sc.nextInt();
            if (num % 2 == 0){
                System.out.println("The number is even");
            }else {
                System.out.println("The number is odd");
            }
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//
//        /*8 - Java program to convert the temperature in Centigrade to Fahrenheit
//3
//Enter temperature in Centigrade:
//43
//Temperature in Fahrenheit is: 109.4  */
//
        System.out.print("Enter temperature in Centigrade: ");
        try {
            int c = sc.nextInt();
            double f = (c * 1.8) + 32;
            System.out.print("Temperature in Fahrenheit is " + f);
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }
//
//
//
//        /*9.Write a Java program that takes a string and a number from the user,then prints the
//character in the given index.
//Test Data:
//Input a string: Java Bootcamp
//Input a number: 1
//Expected Output:
//a */
            try {

                System.out.print("Input a string:");
                String str = sc.nextLine();
                System.out.print("Input a number:");
                int num = sc.nextInt();
                checkLengthOfString(str, num);
                System.out.print(str.charAt(num));

            }catch (InputMismatchException e){
                    System.out.println("Sorry, Enter an integer number.");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }



//
//
//        /*10. Write a Java program to print the area and perimeter of a rectangle.
//Test Data:
//Width = 5.5 Height = 8.5
//Expected Output
//Area is 5.6 * 8.5 = 47.60
//Perimeter is 2 * (5.6 + 8.5) = 28.20  */
//
        double w = 5.5;
        double h = 8.5;
        System.out.println("Width = " + w +  " Height = " + h);
        System.out.println("Area is: " + (h * w) );
        System.out.println("Perimeter is: " + ( (2 * h) + (2 * w) ) );
//
//
//
//        /*11. Write a Java program to compare two numbers.
//Input Data:
//Input first integer: 25
//Input second integer: 39
//Expected Output
//25 != 39
//25 < 39
//25 <= 39  */
//
        try {
            System.out.print("input first integer: ");
            int first = sc.nextInt();
            System.out.print("input second integer: ");
            int second = sc.nextInt();
            if (first < second) {
                System.out.println(first + " != " + second);
                System.out.println(first + " < " + second);
                System.out.println(first + " <= " + second);
            } else if (first > second) {
                System.out.println(first + "!=" + second);
                System.out.println(first + " > " + second);
                System.out.println(first + " >= " + second);
            } else {
                System.out.println(first + " = " + second);
            }
        }catch (InputMismatchException e){
                    System.out.println("Sorry, Enter an integer number.");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }
//
//
//        /*12. Write a Java program to convert seconds to hours, minutes and seconds.
//Sample Output:
//Input seconds: 86399
//23:59:59 */
        try {
            System.out.print("Input seconds: ");
            int seconds = sc.nextInt();
            checkNonNegativeNum(seconds);
            int hours = seconds/3600;
            int minutes = (seconds%3600)/60;
            int second = seconds%60;
            System.out.println(hours + ":" + minutes + ":" + second);
        }catch (InputMismatchException e){
                    System.out.println("Sorry, Enter an integer number.");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//        /*13. Write a Java program that accepts four integers from the user and prints equal if all
//four are equal, and not equal otherwise.
//Sample Output:
//Input first number: 25
//Input second number: 37
//Input third number: 45
//Input fourth number: 23
//Numbers are not equal! */
//
        try {
            System.out.print("Input first number: ");
            int first = sc.nextInt();
            System.out.print("Input second number: ");
            int second = sc.nextInt();
            System.out.print("Input third number: ");
            int third = sc.nextInt();
            System.out.print("Input fourth number: ");
            int fourth = sc.nextInt();

            if (first == second && first == third && first == fourth){
                System.out.println("Numbers are equal!");
            }else {
                System.out.println("Numbers are not equal!");
            }
        }catch (InputMismatchException e){
                    System.out.println("Sorry, Enter an integer number.");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//
//
//
//        /*14. Write a Java program that reads an integer and check whether it is negative, zero, or
//positive.
//Test Data
// Input a number: 7
// Expected Output :
//Number is positive
// */
//
        try {
            System.out.print("Input a number: ");
            int number = sc.nextInt();

            if (number > 0){
                System.out.println("Number is positive");
            }
            else if (number < 0){
                System.out.println("Number is negative");
            }else{
                System.out.println("Number is zero");
            }
        }catch (InputMismatchException e){
                    System.out.println("Sorry, Enter an integer number.");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//
//
//
//
//
//        /*15.Write a program to enter the numbers till the user wants and at the end it
//should display the count of positive, negative and zeros entered  (End loop use -1 ,
//Don’t count -1).
//
//Test data
//1
//3
//0    -2    -4    -1
//2 positives
//1 zero
//2 negatives
//*/
//
        try {
            int positivenumbers = 0;
            int negativenumbers = 0;
            int zeronumbers = 0;
            System.out.println("Enter many numbers as you want to enter ( to end enter ( -1 ) ):");

            while (true){
                int num = sc.nextInt();
                if (num == -1){
                    break;
                } else if (num > 0){
                    positivenumbers++;
                }else if (num < 0) {
                    negativenumbers++;
                }else {
                    zeronumbers++;
                }
            }
            System.out.println(positivenumbers + " positives");
            System.out.println(negativenumbers + " negatives");
            System.out.println(zeronumbers + " zero");
        }catch (InputMismatchException e){
        System.out.println("Sorry, Enter an integer number.");
    }catch (Exception e){
        System.out.println(e.getMessage());
    }finally {
                    sc.close();
                    System.out.println("I closed scanner.");
                }

//
//
//
//
//
//
//
//
//
//
//        /*16 - Write a program that prompts the user to input an integer and then outputs the
//number with the digits reversed.
//For example, if the input is 12345, the output should be 54321.*/
//
        try {


            System.out.print("Input integer number: ");
            int num = sc.nextInt();
            int reversed = 0;
            while (num > 0) {
                reversed = num % 10;
                num = num / 10;
                System.out.print(reversed);
            }
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//        /*17 - Write a program to enter the numbers till the user wants and at the end the
//program should display the largest and smallest numbers entered.
//enter the number : 4
//enter the number : 5
//enter the number : -1
//enter the number : 9
//the large number : 9
//the small number : -1 */
//
        try {


            int largestNum = 0;
            int smallestNum = 0;
            while (true) {
                System.out.print("Enter the number or 0 to quit: ");
                int num = sc.nextInt();
                if (num == 0) {
                    break;
                }
                if (num > largestNum) {
                    largestNum = num;
                }
                if (num < smallestNum) {
                    smallestNum = num;
                }
            }
            System.out.println("The largest number is " + largestNum);
            System.out.println("The smallest number is " + smallestNum);
        }catch (InputMismatchException e){
            System.out.println("Sorry, Enter an integer number.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }

//
//
//
//
//
//
//
//        /*18 - Determine and print the number of times the character ‘a’ appears in the input
//entered by the user.
//Enter String:
//Java bootcamp
//Output: Number of a's: 3*/
//
        try {
        System.out.println("Enter String:");
        String str = sc.nextLine();

        int count = 0;
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == 'a'){
                count++;
            }
        }
        System.out.println("Number of a is: " + count);

        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("I closed scanner.");
        }



//
//
//


        } //main


    public static void checkLengthOfString(String str, int num) throws Exception{

            if(num < 0 || num >= str.length()){
                throw new Exception("Index out of range.");
            }

        }

        public static void checkRadius(double r) throws Exception{

            if(r <= 0){
                throw new Exception("Radius must be positive.");
        }

        }

        public static void checkNonNegativeNum(int n) throws Exception{
        if (n < 0){
            throw new Exception("Cannot enter a negative number.");
        }
        }

        public static void checkCountNotZero(int count) throws Exception{
        if(count <= 0){
            throw new Exception("The count must be above 0");
        }
        }


    }



//
