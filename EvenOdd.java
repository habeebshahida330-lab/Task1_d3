import java.util.Scanner;
public class EvenOdd{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int N=sc.nextInt();
        int[] arr=new int[N];
        
        int even=0;
        int odd=0;
        
        System.out.println("Enter values:");
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
            }
            for(int i=0;i<arr.length;i++){
                if(arr[i]%2==0){
                    even++;
                    
                }else{
                    odd++;
                }

            }
       
       
           System.out.println("even  elements:"+even);
           System.out.println("odd  elements"+odd);
        
       


    }
}