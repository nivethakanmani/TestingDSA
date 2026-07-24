package string;
public class Compare1 {
    public static void main(String[] args) {
        String str1="Nivetha";
        String str2="Nivetha";
//inbuilt
    // if(str1.equals(str2)){
    //     System.out.println("true");
    // }

        if(str1.length()!=str2.length()){
            System.out.println("false");
            return;
        }


        for(int i=0;i<str1.length();i++){
           if(str1.charAt(i)!=str2.charAt(i)){
               System.out.println("false");
           }
        }
        
        System.out.println("true");
        
    }

}
