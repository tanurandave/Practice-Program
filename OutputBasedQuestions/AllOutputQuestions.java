class AllOutputQuestions {
	public static void main(String[] args) {

		System.out.println("OUTPUT BASED QUESTIONS");

		// 1
		int x1 = 10;
		double y1 = x1;
		System.out.println("1) " + y1);

		// 2
		double x2 = 10.7;
		int y2 = (int) x2;
		System.out.println("2) " + y2);

		// 3
		int x3 = 130;
		byte b3 = (byte) x3;
		System.out.println("3) " + b3);

		// 4
		char ch4 = 'A';
		int x4 = ch4;
		System.out.println("4) " + x4);

		// 5
		double d5 = 9.8;
		int i5 = (int) d5;
		System.out.println("5) " + i5);

		// 6
		float f6 = 5.5f;
		int i6 = (int) f6;
		System.out.println("6) " + i6);

		// 7
		int a7 = 257;
		byte b7 = (byte) a7;
		System.out.println("7) " + b7);

		// 8
		byte b8 = 10;
		int i8 = b8;
		System.out.println("8) " + i8);

		// 9
		char ch9 = 65;
		System.out.println("9) " + ch9);

		// 10
		int x10 = (int) 10.9;
		System.out.println("10) " + x10);

		// 11
		byte b11 = 50;
		b11 = (byte)(b11 * 2);
		System.out.println("11) " + b11);

		// 12
		int x12 = 10;
		int y12 = 3;
		double z12 = x12 / y12;
		System.out.println("12) " + z12);

		// 13
		int x13 = 129;
		byte b13 = (byte)x13;
		System.out.println("13) " + b13);

		// 14 (Fixed version)
		char ch14 = 'A';
		ch14 = (char)(ch14 + 1);
		System.out.println("14) " + ch14);

		// 15
		int x15 = (int)(10.9 + 5);
		System.out.println("15) " + x15);

		// 16
		int x16 = -130;
		byte b16 = (byte)x16;
		System.out.println("16) " + b16);


		System.out.println("\n===== COMPOUND ASSIGNMENT =====");

		// 1
		int c1 = 10;
		c1 += 5;
		System.out.println("1) " + c1);

		// 2
		int c2 = 10;
		c2 *= 2;
		System.out.println("2) " + c2);

		// 3 (Skipped: causes error)

		// 4
		byte c4 = 10;
		c4 += 5;
		System.out.println("4) " + c4);

		// 5
		byte c5 = 10;
		c5 += 5;
		System.out.println("5) " + c5);

		// 6
		int c6 = 20;
		c6 -= 10;
		System.out.println("6) " + c6);

		// 7
		int c7 = 5;
		c7 *= 3;
		System.out.println("7) " + c7);

		// 8
		int c8 = 10;
		c8 /= 2;
		System.out.println("8) " + c8);

		// 9
		int c9 = 10;
		c9 %= 3;
		System.out.println("9) " + c9);

		// 10
		byte c10 = 100;
		c10 += 30;
		System.out.println("10) " + c10);

		// 11
		int c11 = 5;
		c11 += c11 + 5;
		System.out.println("11) " + c11);

		// 12
		int c12 = 10;
		c12 -= c12 - 3;
		System.out.println("12) " + c12);

		// 13
		int c13 = 5;
		c13 *= c13 + 2;
		System.out.println("13) " + c13);

		// 14
		int c14 = 20;
		c14 /= c14 / 2;
		System.out.println("14) " + c14);

		// 15
		int c15 = 10;
		c15 += 5 * 2;
		System.out.println("15) " + c15);

		// 16
		int c16 = 10;
		c16 *= 5 + 2;
		System.out.println("16) " + c16);

		// 17
		int c17 = 8;
		c17 *= 3 + 2;
		System.out.println("17) " + c17);

		// 18
		int c18 = 6;
		c18 += 4 * 3;
		System.out.println("18) " + c18);

		// 19
		int c19 = 20;
		c19 -= 5 + 5;
		System.out.println("19) " + c19);

		// 20
		int c20 = 15;
		c20 /= 3 + 2;
		System.out.println("20) " + c20);

		// 21
		int c21 = 25;
		c21 %= 4 + 3;
		System.out.println("21) " + c21);
	}
}