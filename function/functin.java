// class main {
//     public static double funprint(int n,int m) {
//         int sum = n+m;

//         return sum ;
//     }
//     public static void main(String[] args) {
//         int n=443;
//         int m=390;
//         funprint(n,m);
//         System.out.println(funprint(n,m));
//     }

// }

class main {
    public static void countprint(int n) {
        int c=0;
        while (n>0){
            n=n/10;
            c++;
           
        } 
        System.out.println(c);
        }
    
        public static void main(String[] args) {
            int n=24124892;
            countprint(n);
            // System.out.println( countprint(n));
        }
    
}

// import java.util.*;
// class Main {
//    public static void factorial(int n)
//    {
//       int factorial=1;
//       for(int i=n; i>=1;i--){
//          factorial= factorial*i;
//       }
//       System.out.println(factorial);
//    }

//    public static void main(String [] args)
//    {
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();

//       factorial(n);

//    }
// }