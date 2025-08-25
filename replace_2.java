//Q2: Replace all 'T' with 'U' in a DNA string.(e.g. ATCG)

import java.util.Scanner;

public class replace_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter DNA sequence: ");
        String dna = sc.nextLine().toUpperCase();

        String rna = dna.replace('T', 'U');
        System.out.println("RNA sequence: " + rna);
        
        sc.close();
    }
}
