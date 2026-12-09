import java.util.Scanner;

public class Search {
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
        System.out.println("Enter elements to search:");
        int Search=sc.nextInt();
        for (int i=0;i<N;i++){
            if(arr[i]==Search){
                found=true;
            }else{
                found=false;
            }

        }
        System.out.println("Searh element:"+found);
    }
}