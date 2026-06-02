package lecture1.la.algorithm;

import java.util.Scanner;

public class Stars {

	public static void main(String[] args) {
		try(Scanner scanner = new Scanner(System.in)){
			int i = 0;
		//入力受付
		if (i < 0 && i > 5) {
			System.out.println("Number?");
			int num = scanner.nextInt();
			System.out.println("Error");
		} else {
			Stars(i);
		}
		}
		
		//星の文字列を生成するメソッド
		private static void Stars(){
			for (i = 0; i < 5; i++) {
		}
			
		}
		
}
