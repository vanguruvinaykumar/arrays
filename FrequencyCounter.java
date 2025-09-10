package com.codegnan.arrays;

public class FrequencyCounter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] array= {1,2,3,1,4,1,2,9,2,4};
		boolean[] processed=new boolean[array.length];
		for(int i=0;i<array.length;i++) {
			if(processed[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<array.length;j++) {
				if(array[j] == array[i]) {
					count++;
					processed[j]=true;
					
				}
			}
			System.out.println(array[i]+ " occurs "+ count);
			
		}
		
		
		

	}

}
