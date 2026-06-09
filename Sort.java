import java.util.Arrays;
class Sort{
    public static void main(String[]args){
        int [] arr = {9,8,7,1};
        System.out.println("before :" + Arrays.toString(arr));

        for ( int i=0; i<arr.length-1; i++){
            for (int j=0; j < arr.length-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]= temp;
                }
            }
        }
        System.out.println("after :" + Arrays.toString(arr));
    }
}