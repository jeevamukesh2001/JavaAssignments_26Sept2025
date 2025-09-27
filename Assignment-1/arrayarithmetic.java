package week2_assignments;

import java.util.Scanner;

public class arrayarithmetic {
    public static void main(String[] args) {
        int[][] array = {
            {3, 5, 6, 10},
            {12, 15, 18, 20},
            {21, 25, 30, 35}
        };

        int sum = 0;
        int count = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                int num = array[i][j];
                if (num % 3 == 0) {
                    sum+=num;
                }
                if (num % 5 == 0) {
                    count++;
                }
            }
        }
        System.out.println("Sum = " + sum);
        System.out.println("Count = " + count);
    }
}