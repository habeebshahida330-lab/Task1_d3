import java.util.Scanner;

public class Positive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();

        int[] arr = new int[N];
        boolean found=false;
        

        System.out.println("Enter values:");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
       
        
       
        for (int i=0;i<N;i++){
            if(arr[i]>0){
                int positive=arr[i];
                System.out.println("Positive:"+positive);
            }else if(arr[i]<0){
                int negative=arr[i];
                System.out.println("Negative:"+negative);
            }
            else{
                
              int zeros=arr[i];
                System.out.println("Zeros:"+zeros);
            }

        }
        
    }
}