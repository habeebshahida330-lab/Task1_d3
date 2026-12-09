import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();

        int[] arr = new int[N];
        
        

        System.out.println("Enter values:");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter number to count:");
        int num=sc.nextInt();
        int count=0;
        for(int i=0;i<N;i++){
            if(arr[i]==num){
                count++;
            }
            
            
        }
        System.out.println("Count:"+count);
    }
    
}
