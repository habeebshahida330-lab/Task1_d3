import java.util.Scanner;

public class Common{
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
        System.out.println("arrays  common elements:");
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                if(arr1[i]==arr2[j]){
            
            System.out.println(arr1[i]+"");
            break;
              }

        }
        

        }
    }
}