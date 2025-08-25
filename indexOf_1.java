//Q1: Find the index of the first vowel.

//Q1: Find the index of the first vowel.

import java.util.Scanner;

public class indexOf_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();
        char[]vowels=new char[]{'a', 'e', 'i', 'o', 'u'};
        int index = -1;
        for (char ch : vowels) {
            int i = str.indexOf(ch);
            if (i != -1 && (index == -1 || i < index)) {
                index = i;
            }
        }

        System.out.println("First vowel index: " + index);
        sc.close();
    }
}
