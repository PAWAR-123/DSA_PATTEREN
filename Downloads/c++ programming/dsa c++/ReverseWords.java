public class ReverseWords {
public static String reverseWords(String s){
    char arr[]=s.toCharArray();
    int n=arr.length;
     reverse(arr, 0, n-1);

     int start=0;
     for(int end=0; end<n; end++){
        if(arr[end]==' '){
            reverse(arr,start,end-1);
            start=end+1;

        }else if(end==n-1){
            reverse(arr, start,end);

        }

     }
     return new String(arr);



}
private static void reverse(char arr[], int i, int j){
while( i<j ){
   char temp=arr[i];
   arr[i++]=arr[j];
   arr[j--]=temp;
}
}
   
}
