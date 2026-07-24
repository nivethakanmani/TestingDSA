package string;
public class ValidPalandrome {
//     125. Valid Palindrome

// A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

// Given a string s, return true if it is a palindrome, or false otherwise.

 

// Example 1:

// Input: s = "A man, a plan, a canal: Panama"
// Output: true
// Explanation: "amanaplanacanalpanama" is a palindrome.

public static void main(String []args){
         System.out.println(plaindrome("A man, a plan, a canal: Panama"));


}

public static boolean plaindrome(String str){
    StringBuilder sb=new StringBuilder();
//char[] ch=str.toCharArray();

    for(char c:str.toCharArray()){
        if(Character.isLetter(c)||Character.isDigit(c)){
            sb.append(Character.toLowerCase(c));
        }
    }
    
    String temp=sb.toString();//"amanaplanacanalpanama"
    int left=0;
    int right=temp.length()-1;

    while(left<=right){
        if(temp.charAt(left)!=temp.charAt(right)){
                return false;
        }
        left++;
        right--;


    }

    return true;
}

}
