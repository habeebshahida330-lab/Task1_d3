import java.util.Scanner;
public class Sum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int N=sc.nextInt();
        int[] arr=new int[N];
        int sum=0;
        System.out.println("Enter values:");
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
             sum=sum+arr[i];


        }
       
       
           System.out.println("Sum of elements:"+sum);
        
       


    }
}
//time complexity=O(n)
//space complexity=O(n)