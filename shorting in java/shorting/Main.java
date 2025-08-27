

// class bubble{
//     public static void printarr(int arr[]) {
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
//     public static void main(String[] args) {
//         int arr[]={11,22,2,1,88,4,5};

//         for(int i=0;i<arr.length-1;i++){
//             int smaller=i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[smaller]>arr[j]){
//                   int  temp = arr[smaller];
//                   arr[smaller] = arr[j];
//                   arr[j] = temp;

//                 }
//             }
//         }
//         printarr(arr);

//     }
// }




// class bubbleshorting {
// public static void printarr(int arr[]){
//     for (int i=0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//     }
//     System.out.println();
// }
// public static void main(String args []){
//     int arr[]={11,22,2,1,88,4,5};

//     ///TIME COMPLEXITY = 0(N^2)
//     ///BUBBLE SORT
//             for (int i=0;i<arr.length-1;i++){
//                 for (int j=0;j<arr.length-i-1;j++){
//                     if(arr[j]>arr[j+1]){
//                         ///SWAP
//                        int tem=arr[j];
//                         arr[j]=arr[j+1];
//                         arr[j+1]=tem;
//                     }
//                 }
//             }
//     printarr(arr);
// }
// }

///////   SELECTION SORT  ///////////
/// 
class asdc{
   public static void printarr(int arr[]){
       for (int i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
       }
       System.out.println();
   }
   public static void main (String args []){
       int arr[]={11,22,2,1,88,4,5};

       ///TIME COMPLEXITY = 0(N^2)
       ///BUBBLE SORT
       for (int i=0;i<arr.length-1;i++){
           int smallest = i;
           for (int j=i+1;j<arr.length;j++) {
               if (arr[smallest] > arr[j]) {
                   smallest = j;
               }
           }
                   int tem=arr[smallest];
                   arr[smallest] = arr[i];
                   arr[i] = tem;
                       }
       printarr(arr);
   }
}


///// insertion   SORT  ///////////

// class asdc{
//    public static void printarr(int arr[]){
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
//    }
//    public static void main (String args []){
//        int arr[]={11,22,2,1,88,4,5};

//        for (int i=1;i<arr.length;i++) {
//            int current = arr[i];
//            int j = i - 1;
//            while (j >= 0 && current < arr[j]) {
//                arr[j + 1] = arr[j];
//                j--;
//            }
//            arr[j + 1] = current;
//        }
//        printarr(arr);
//    }
// }
