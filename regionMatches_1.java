//Q1: Check if characters 2–5 of a string match a given sequence.
public class regionMatches_1 {
    public static void main(String[] args) {
        String mainStr = "ComputerScience";
        String subStr = "mpu";

        // Compare characters from index 2 to 4 of mainStr with subStr
        if (mainStr.regionMatches(2, subStr, 0, 3))
            System.out.println("Region matches.");
        else
            System.out.println("Region does not match.");
    }
}
