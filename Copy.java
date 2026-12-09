import java.util.Scanner;

public class Copy{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();
        

        int[] arr1 = new int[N];
        
        int[] arr2 = new int[N];
        
        

      
        System.out.println("Enter elements for arr1:");

        for (int i = 0; i < N; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter elements for arr2:");
        for (int i = 0; i < N; i++) {
            arr2[i] = sc.nextInt();
        }
        System.out.println("arrays elements copy:");
        for(int i=0;i<N;i++){
            System.out.println(arr1[i]+"");

        }
        for(int i=0;i<N;i++){
            System.out.println(arr2[i]+"");

        }
    }
}