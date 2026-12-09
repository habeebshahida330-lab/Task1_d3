import java.util.Scanner;
import java.util.Arrays;
public class Largest{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int N=sc.nextInt();
        int[] arr=new int[N];
        Arrays.sort(arr);
        int Largest=0;
        System.out.println("Enter values:");
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>Largest){
                Largest=arr[i];
            }
           
        }
        
        System.out.println("Largest element:"+Largest);

       
       
          
       


    }
}