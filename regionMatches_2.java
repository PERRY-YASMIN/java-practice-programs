//Q2: Compare prefixes of two strings (case-insensitive) using regionMatches(true, ...).
public class regionMatches_2 {
    public static void main(String[] args) {
        String s1 = "JavaProgramming";
        String s2 = "javaDeveloper";

        if (s1.regionMatches(true, 0, s2, 0, 4))
            System.out.println("Prefixes match (case-insensitive).");
        else
            System.out.println("Prefixes do not match.");
    }
}
