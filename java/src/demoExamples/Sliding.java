package demoExamples;

import java.util.Arrays;

public class Sliding {

	public static void main(String[] args) {
		int arr[]= {1,2,-3,5,9,0,6};
		int slide=3;
		
		int resultSize=arr.length-slide+1;
		int[] temp= new int[resultSize];
		
		for(int i=0;i<=arr.length-slide;i++) {
			int currentmax=arr[i];
			
			for(int j=1;j<slide;j++) {
				if(arr[i+j]>currentmax) {
					currentmax=arr[i+j];
				}
			}
			temp[i]=currentmax;
			
		}
		System.out.println(Arrays.toString(temp));
	}

}
