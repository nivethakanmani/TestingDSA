package string;
public class Capatalizeyourtitle {


//     2129. Capitalize the Title

// You are given a string title consisting of one or more words separated by a single space, where each word consists of English letters. Capitalize the string by changing the capitalization of each word such that:

//     If the length of the word is 1 or 2 letters, change all letters to lowercase.
//     Otherwise, change the first letter to uppercase and the remaining letters to lowercase.

// Return the capitalized title.

 

// Example 1:

// Input: title = "capiTalIze tHe titLe"
// Output: "Capitalize The Title"
// Explanation:
// Since all the words have a length of at least 3, the first letter of each word is uppercase, and the remaining letters are lowercase.

public static void main(String[] args) {
    System.out.println(capitalizeTitle("capiTalIze tHe titLe"));
    
}


public static  String capitalizeTitle(String title){
    char[] ch=title.toCharArray();//[c,a,p,i,T,a,l,I,z,e, ,t,H,e, ,t,i,t,L,e]
        int n=ch.length;
    //traverse 
    for(int i=0;i<n;i++){
        int firstindex=i;
        while(i<n && ch[i]!=' '){
            ch[i]=Character.toLowerCase(ch[i]);
            i++;
        }
        if(i-firstindex > 2){
            ch[firstindex]=Character.toUpperCase(ch[firstindex]);
        }
    

    }

    return String.valueOf(ch);
}



}
