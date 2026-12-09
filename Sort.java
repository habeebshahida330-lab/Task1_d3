import java.util.Scanner;

public class Sort {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean sort=true;
        for(int i=1;i<n;i++){
            if(arr[i]<arr[i-1]){
                sort=false;
                break;


            }
        }
        if(sort){
            System.out.println("Array is sorted");
        }else{
            System.out.println("Array is not sorted");
        }
    }
    
}
