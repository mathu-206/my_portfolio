package Array;

public class third_maximum_number {

    public static void main(String[] args) {

        int arr[] = {10, 50, 20, 80, 30};

        int max = 0;
        int second = 0;
        int third = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > max) {
                third = second;
                second = max;
                max = arr[i];
            }
            else if (arr[i] > second) {
                third = second;
                second = arr[i];
            }
            else if (arr[i] > third) {
                third = arr[i];
            }
        }

        System.out.println("Third Maximum: " + third);
    }
}