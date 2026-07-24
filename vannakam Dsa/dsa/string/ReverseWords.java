package string;
public class ReverseWords {
// 151. Reverse Words in a String

// Given an input string s, reverse the order of the words.

// A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.

// Return a string of the words in reverse order concatenated by a single space.

// Note that s may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

 

// Example 1:

// Input: s = " the sky is blue"
// Output: "blue is sky the"

    public static void main(String[] args) {

        String str="the sky is blue";
        System.out.println(reversewords(str));


    }







        public static String reversewords(String str){

        StringBuilder sb=new StringBuilder();

        int n=str.length();

        int i=0;

        while(i<n){
            if(str.charAt(i)==' ') i++;
            //if(i>n)break;
            int j=i+1;
            while(j<n && str.charAt(j)!=' ')j++;  
                String sub=str.substring(i, j);
                if(sb.length()==0){
                    sb.append(sub);
                }else{
                    sb.insert(0,sub+" ");
                }
                i=j+1;
            }
           
        
    
        return sb.toString();

        
    }

}
