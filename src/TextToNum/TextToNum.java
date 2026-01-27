package TextToNum;

import java.util.Scanner;

public class TextToNum {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter a number in text form: ");
        String[] input = scanner.nextLine().split(" ");
        while(!input[0].equals("exit")) {
            System.out.println(NumberTranslator.getNumInt(input));
            input = scanner.nextLine().split(" ");
        }
    }
}

