package com.multigenesys.pattern;

import java.util.Scanner;

public class DiamondPattern
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter thw number of rows:\t");
		int num = sc.nextInt();

		diamondPattern(num);

		sc.close();
	}

	private static void diamondPattern(int num)
	{
		for (int i = 1; i <= num; i++) {

            for (int j = i; j < num; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int i = num - 1; i >= 1; i--) {

            for (int j = num; j > i; j--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
	}

}
