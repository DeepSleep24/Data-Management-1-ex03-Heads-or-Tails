/* データマネジメント概論1
 * 課題3
 * VCS Version Control System
 * HeadsOrTails.java
 * Victory message added
 * 2026年06月28日
 * 境田邦夫
 * s1330230
*/

import java.util.Random;

public class HeadsOrTails {
    public void main(String[] args) {
		int headsCount = 0;
		int tailsCount = 0;
		Random rand = new Random();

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
			System.out.println("You won");
		} else {
			System.out.println("You lost");
		}
    }
}
