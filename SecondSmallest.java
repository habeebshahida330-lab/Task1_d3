import java.util.Scanner;

public class SecondSmallest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();

        int[] arr = new int[N];
        
        

        System.out.println("Enter values:");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for(int i=0;i<N;i++){
            if(arr[i]<first){
                second=first;
                first=arr[i];
            }else if(arr[i]<second && arr[i]!=first){
                second=arr[i];
            }

        }
        if(second==Integer.MAX_VALUE){
            System.out.println("no  second Smallest element ");
        }else{
            System.out.println("second Smallest:"+second);
        }

    }
}