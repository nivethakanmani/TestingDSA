package string;
public class Reverse {
     public static void main(String[] args) {
        String str="Nivetha";
        
        //
        StringBuilder sb=new StringBuilder();

        for(int i=str.length()-1;i>0;i--){
            sb.append(str.charAt(i));
        }

        System.out.println(sb);

     }

}
//inbuiltmethod 
      // StringBuilder s=new StringBuilder(str).reverse();

      // System.out.println(s.toString());
      // withoutinbuild
      //  for(int i=str.length()-1;i>=0;i--){
      //      System.out.print(str.charAt(i));
      //  }

      //best way always create new object this one is better 
    //       StringBuilder s=new StringBuilder();
    //       for(int i=str.length()-1;i>=0;i--){
    //          s.append(str.charAt(i));
    //    }
    //    System.out.println(s.toString());

