// public class revision {


//     public static int partition(int arr[], int low, int high){

//        int povert = arr[high];
//        int i = low-1;

//        for(int j=low; j<high; j++){
//         if(arr[j] < povert){
//             i++;
//             //swap 
//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j] = temp;
//         }
        
//        } i++;
//        int temp = arr[i];
//        arr[i] = arr[high];
//        arr[high] = temp; 
//        return i; 

//     }
//     public static void quickSort(int arr[], int low , int high){

//         if(low < high){

//             int povertIdx = partition(arr,low,high); // main value mil gaya hai povert ka 

//             quickSort(arr,low,povertIdx - 1);
//             quickSort(arr, povertIdx+1, high);

//         }
//     }



//     public static void main(String args[]){

//         int arr[] = { 4,2,1,6,8,9,7,8};
//         int n = arr.length;

//         quickSort(arr, 0, n-1);
//         //print 

//         for(int i=0;  i<n; i++){
//             System.out.print(arr[i] + "");
//         }
//         System.out.println();

//     }
    
// }
import java.util.Scanner;

public class AreaOfTrangle{

    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
    //  Scanner input= new Scanner(String[]args);   
		System.out.println("Wellcome to area calculator");
		System.out.print("Enter the area of base: ");
		double base = input.nextDouble();
		System.out.print("Enter the perpendicular area of hight: ");
		double hight= input.nextDouble();
		double area= 0.5*base*hight;
		System.out.println("Area of trangle is:" + area + "cms");

    }
}