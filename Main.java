import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int N=sc.nextInt();
        int[] arr=new int[N];
        System.out.println("Enter values:");
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();


        }
        System.out.println("////array elements////");
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
       


    }
}

//time complexity=O(n)
//Space complexity=O(n)