import java.util.Scanner;

public class array_bianrySearch {
    public static void bianrySearch(int arr[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element you want to find:");
        int target=sc.nextInt();
        int end=(arr.length)-1;
        int start=0;
        sc.close();
        while(start<=end){
            int mid=(end+start)/2;
            if(arr[mid]==target){
                System.out.println("Element found at:"+mid);
                return;
            }
            else if(target>arr[mid]){
                start=arr[mid];
            }
            else{
                end=arr[mid];
            }
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter the array elements in increasing order:");
        for(int i=0;i<n-1;i++){
            arr[i]=sc.nextInt();
        }
        bianrySearch(arr);
        sc.close();
    }
}
