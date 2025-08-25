import java.util.Scanner;



public class exp_3_5 {

public static void main(String[] args) {

Scanner sc= new Scanner(System.in);

System.out.println("URK24CS1044 - SHAIK YASMIN ");

System.out.print("Enter the line: ");

String sentence = sc.nextLine(); // example sentence



// Convert to lowerCase

String lowerCaseSentence = sentence.toLowerCase();



// Extract last character

char lastChar = sentence.charAt(sentence.length() - 1);



// Display results

System.out.println("Lowercase Sentence: " + lowerCaseSentence);

System.out.println("Last Character: " + lastChar);

sc.close();

}

}