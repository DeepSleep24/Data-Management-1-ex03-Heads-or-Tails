/* データマネジメント概論1
 * 課題3
 * VCS Version Control System
 * HeadsOrTails.java
 * Victory message added
 * 2026年06月28日
 * User name added
 * 境田邦夫
 * s1330230
*/

import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails {
    public void main(String[] args) {
		int headsCount = 0;
		int tailsCount = 0;
		Random rand = new Random();

		Scanner scanner = new Scanner(System.in);
		String userName = scanner.nextLine();
		System.out.println("Hello, " + userName + "!");

		System.out.println("Tossing a coin...");

		for (int i = 1; i <= 3; i ++) {
			if (rand.nextBoolean()) {
			System.out.println("Round " + i +": Heads");
			headsCount ++;
			} else {
			System.out.println("Round " + i +": Tails");
			tailsCount ++;
			}
		}

		System.out.println("Heads: " + headsCount + ", Tails: " + tailsCount);
		if (headsCount >= 2) {
			System.out.println(userName + " won!");
		} else {
			System.out.println(userName + " lost!");
		}
    }
}
