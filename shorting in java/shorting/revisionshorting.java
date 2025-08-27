// class revision{
//     public static void printshorting(int arr[]) {
//         for(int i=0;i<=arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr[]={22,4,55,3,6,1,77,24};
//         int temp;

//         for(int i=0;i<arr.length-1;i++){
//             int smallest=i;
//             for (int j=0;j<arr.length-i-1;j++){
//                 if (arr[smallest] > arr[j]){
//                     temp=arr[smallest];
//                     arr[smallest]=arr[j];
//                     arr[j]=temp;
//                 }
//             }
//         }
//         printshorting(arr);
//     }
// }


//REVISION 

// class tyagi{
//     public static void precrsion(int i,int sum){
//         if(i<1){
//             System.out.println(sum);
//             return;
//         }
//         precrsion(i-1,sum+i);
//     }
//     public static void main(Strig args[]){
//         int n=6;
//         int sum=0;
//         precrsion(n,sum);
//     }
// }


class don{
    public static void fact(int i) {
        if(i<1){
            return ;
        }
        return ;
    }
    public static void main(String[] args) {
        int n=6;
        System.out.println(fact(n));
    }
}