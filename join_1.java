//Q1: Join strings ["Java", "Python", "C++"] with commas.

public class  join_1{
    public static void main(String[] args) {
        String[] langs = {"Java", "Python", "C++"};
        String result = String.join(", ", langs);
        System.out.println("Languages: " + result);
    }
}
