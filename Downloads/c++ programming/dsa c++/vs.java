import java.util.*;
public class vs{ 
public static void main(String[] args){
      int arr[]={1,5,3,2,10};
      int max=arr[0];
      for(int i=0; i<arr.length; i++){
               if(max<arr[i]){
                max=arr[i];
               }
      }
      System.out.println(max);

    }
}


//        int arr[]={4,1,2,5,2};
//        for(int i=0; i<arr.length; i++){

//         for(int j=0; j<arr.length; j++){
//             if(arr[i]<arr[j]){
//                 int temp=arr[j];
//                 arr[j]=arr[i];
//                 arr[i]=temp;
//             }
//         }
//     }
//     for(int i=0; i<arr.length; i++){
//         System.out.print(arr[i]);
//     }

// }
// }
//     int arr[]={1,2,3,3,4};
//     for(int i=0; i<arr.length; i++){



//         for(int j=i+1; j<arr.length; j++){
//             if(arr[i]==arr[j]){
//                   arr[j]=-1;
//             }
//         }
//     }

//     for(int i=0; i<arr.length; i++){
//         if(arr[i]!=-1){
//             System.out.print(arr[i]);
//         }
//     }


//     // print the array 
    
// }
// }

        // HashMap<Integer, Integer> map=new HashMap<>();
        //   for(int num: arr)
        //     {
        //     if(map.containsKey(num)){
        //     map.put(num, map.get(num)+1);
        //     }
        //     else{
        //     map.put(num, 1);

        //     }
        // }

        // }


    //     for(int i=0; i<arr.length; i++){
    //         int complement=target-arr[i];

    //         if(map.containsKey(complement)){
    //             return new int[]{map.get(complement),i};
    //         }
    //         map.put(arr[i],i);
    //     }
    //     return new int[]{-1, -1};
    // }





//


//     int row=3;
//     for(int i=row;i>0; i--){
//     for(int j=0; j<i; j++){
//     System.out.print("*");
//     }
//     System.out.println("");
//     }
// }
// }
//       int row=4;
//     for(int i=0; i<row; i++){


//         for(int j=0; j<4; j++){
//             System.out.print("*");
//         }
//         System.out.println(" ");
//             
//     }
  
// }
