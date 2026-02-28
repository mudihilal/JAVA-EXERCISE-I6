import java.util.Scanner;

public class Exercise10_ArrayOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        for(int i=0;i<5;i++){
            System.out.print("Enter number "+(i+1)+": ");
            numbers[i] = sc.nextInt();
        }

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        for(int n : numbers){
            sum += n;
            if(n > max) max = n;
            if(n < min) min = n;
        }

        double avg = (double)sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        sc.close();
    }
}