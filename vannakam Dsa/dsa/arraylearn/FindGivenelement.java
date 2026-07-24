package arraylearn;

public class FindGivenelement {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int target=3;
        targetsearch(arr,target);
        
    }


    //they are asking to find a index  of the target value in the array 
    //we have two methods to search linear search, binary search 
    //binary means we need sorted array suppose they given unsorted means we cannt suffule because they asking index 
    public static int targetsearch(int arr[],int target){

        //edgecase suppose if the array is empty means 
        if(arr.length==0){
            return -1;
        }
        
        for(int i=0;i<arr.length;i++){   // we cann't use enhanceed loop because  we want index 
            if(i==target){
                return i;
            }
        }
        return -1;


        
    }



}
