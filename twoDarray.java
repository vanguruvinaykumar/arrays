package com.codegnan.arrays;

import java.util.Scanner;

public class twoDarray {

	public static void main(String[] args) {
		/*int[][] numbers= {{100,110,45} , {60,80}};
		for(int i=0;i<numbers.length;i++) {
			for(int j=0;j<numbers[i].length;j++) {
				System.out.println(numbers[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("printing 2d array elements in enhanced for loop");
		for(int[] row:numbers) {
			for(int x: row) {
				System.out.println(x+" ");
				
			}
			System.out.println();
		}*/
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows = sc.nextInt();
		System.out.println("enter number of columns");
		int columns = sc.nextInt();
		int [][] arr=new int[rows][columns];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				System.out.println("element [" + i + "][" + j + "]:");
				arr[i][j]=sc.nextInt();			
				}
			
		}
	}
}

		

		

