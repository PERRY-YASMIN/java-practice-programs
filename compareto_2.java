//Q2: Sort an array of strings using compareTo() (without using built-in sort).
public class compareto_2 {
    public static void main(String[] args) {
        String[] arr = {"Banana", "Apple", "Mango", "Grape"};

        // Bubble sort using compareTo
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].compareTo(arr[j]) > 0) {
                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Sorted strings:");
        for (String s : arr) {
            System.out.println(s);
        }
    }
}
