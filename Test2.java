package jojo;
import java.util.Scanner;
public class Test2 {

	public static void main(String[] args) {
		

	Scanner sc = new Scanner(System.in);

	int numbers[][]= {{100,200,300,400},{10,20,30,40},{1,2,3,4},{5,15,30,90}};
	for(int i=0; i<numbers.length;i++) {
		for(int j=0; j<numbers[i].length;j++) {
			System.out.print(numbers[i][j]+" ");
		}
		System.out.println("");
		}
	for(int i=0; i<numbers.length;i++) {
		for(int j=0; j<numbers[i].length;j++) {
			if(numbers[i][j]==15) {
			System.out.println("\nNumbers 15 is found at indices " + i + " & " + j);
				}
			}
		}
	System.out.println("\nUpdated Array:");
	for(int i=0; i<numbers.length;i++) {
		for(int j=0; j<numbers[i].length;j++) {
			if(numbers[i][j]==15) {
				numbers[i][j] = 99;
				}
			System.out.print(numbers[i][j]+" ");
		}
		System.out.println("");
		}
	}
}