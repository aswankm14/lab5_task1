import java.util.Scanner;

 class Task1 {
    public static void main(String[] args) {

        int[] numbers = new int[10];

        numbers[0] = 9;
        numbers[1] = 8;
        numbers[2] = 7;
        numbers[3] = 6;
        numbers[4] = 5;
        numbers[5] = 4;
        numbers[6] = 3;
        numbers[7] = 2;
        numbers[8] = 1;
        numbers[9] = 0;

        System.out.println("The array contains:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        System.out.println("Now using for-each loop:");

        for (int num : numbers) {
            System.out.println(num);
        }

    }
}