public class PalindromeStringWithLowerCase {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
        String s = "Madam";
        s= s.toLowerCase();

        int length = s.length()-1;
        for(int i=0; i<=(length/2); i++){
            
            if(s.charAt(i)!=s.charAt(length-i)){
                System.out.println("Not palindrome");
                return;
            }
        }
        System.out.println("Palindrome");
    }
    
}
