// class recrsion{
//     public static void printsnum(int n){
//         if(n==1){
//             System.out.println(1);
//             return;
//         }
//         printsnum(n-1);
//         System.out.println(n);
//     }
//     public static void main(String args[]){
//         int n=5;
//         printsnum();

//     }
// }
// import java.util.*;
// class Rishav {
//    public static void printnum(int n)
//    {
//     if (n==1){
//         System.out.println(1);
//         return;
//     }
//     printnum(n-1);
//     System.out.println(n);

//    }

//    public static void main(String [] args)
//    {
//       Scanner sc = new Scanner(System.in);
//       System.out.println("enter value");
//       int n = sc.nextInt();
//        printnum(n);

//    }
// }




// import java.util.*;
// class recrsion{
//     public static int printnums(int n) {
//         if(n<1){
//             return n;
//         }
//         System.out.println(n);
//         return printnums(n-1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n= sc.nextInt();
//         printnums(n);
//     }

// }

// sum of natural number by recrsion;
////////parameterised///////
// class recrsion{
//     public static void sumnums(int i,int sum) {
//         if(i<1){
//             System.out.println(sum);
//             return ;
//         }
//         sumnums(i-1,sum+i);
//     }

//     public static void main(String[] args) {
//         int n=5;
//         int sum =0;
//         sumnums(n,sum);
//     }
// }

/////////////functional///////////////
// class main{
//     public static int  printsum(int n,int sum) {
//         if(n==0){
            
//             return 0;
//         }
//         return n+sum(n-1);
//     }
//     public static void main(String[] args) {
//         int n=5;
//         printsum(n,1);
//     }
// }

/////factorial//////////
// public class recursion {
//     public static int foct(int n) {
//         if(n<=1){
//             return 1;
//         }
//         return n * foct(n-1);
        
//     }

//     public static void main(String[] args) {
//         int n=5;
//         System.out.println(foct(n));
//     }
// }


/////fibona series
class recursion{
    public static int  printsum(int n) {
        if(n<2){
            
            return n;
        }
        return printsum(n-1) + printsum(n-2);
    }
    public static void main(String[] args) {
        int n=7;
        System.out.println(printsum(n));
    }
}

////reverse a arr by using recusion////
// class recrsion{
//     public static void reverse(int n ,int arr[],int i) {
//         if (i>=n/2){
//             return ;

//         }
//         Swap(arr[i],arr[n-i-1]);

//         reverse(i+1,arr,n);
//     }
//     public static void main(String[] args) {
//         int arr[]={1,2,3,4,5,6,7};
//         reverse(0,arr,n);
//     }
// }

