
package matrix;
public class FirstMa {
        public static void main(String[] args) {
        int[][] arr={{1,2,3},
                        {4,5,6},
                        {7,8,9}};
                        int n=arr.length;


        //Direct matrix given we print                 
        // for(int row=0;row<n;row++){
        //        for(int col=0;col<n;col++){
        //         System.out.print(arr[row][col]+" ");
        //        }
        //        System.out.println();

        // }     
        
        //this print coloumn first 
        //  for(int row=0;row<n;row++){
        //        for(int col=0;col<n;col++){
        //         System.out.print(arr[col][row]+" ");
        //        }
        //        System.out.println();

        // }    

        //leading diagonal
        // for(int row=0;row<n;row++){
        //        for(int col=0;col<n;col++){
        //         if(row==col){
        //         System.out.print("0"+" ");
        //         //
        //          // System.out.print(arr[row][col]+" "); shows 
                
        //        }
        //        else{
        //       System.out.print(arr[row][col]+" ");
        //        }
        //     }
        //        System.out.println();
        // }    

        // for(int row=0;row<n;row++){
        //        for(int col=0;col<n;col++){
        //         if(row+col==n-1){
        //       //  System.out.print("0"+" ");
        //         //
        //          System.out.print(arr[row][col]+" "); 
                
        //        }
        //     }
                          
        //        System.out.println();
        // }    
        
      //dont use double loop  Leading diagonal 
    //   for(int i=0;i<n;i++){
    //     System.out.println(arr[i][i]);
    //   }
      //secondary diagonal without loop
    //     for(int i=0;i<n;i++){
    //     System.out.println(arr[i][n-1-i]);
    //   }

        

    }

}
