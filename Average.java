import java.util.Scanner;
public class Average{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int N=sc.nextInt();
        int[] arr=new int[N];
        int sum=0;
        double Average=0;
        System.out.println("Enter values:");
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
             sum=sum+arr[i];
              Average=(double)sum/N;


        }
       
       
           System.out.println("Sum of elements:"+sum);
           System.out.println("Average of elements:"+Average);
        
       


    }
}
//time complexity=O(n)
//space complexity=O(n)