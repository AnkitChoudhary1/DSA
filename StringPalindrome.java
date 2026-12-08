public class StringPalindrome {
    public static void main(String[] args) {
        //System.out.println("Try clicking the Run button.");
        String s = "MADAM";
        StringBuilder reversed = new StringBuilder();

        for(int i= s.length()-1;i>=0 ;i-- ){
            reversed = reversed.append(s.charAt(i));
        }

       if(s.equals(reversed.toString())){
           System.out.println("Palindrome");
       }
        else{
            System.out.println("Not palindrome");
        }
    }
    
}
