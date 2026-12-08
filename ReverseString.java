public class ReverseString {
    public static void main(String[] args) {
        //System.out.println("Try clicking the Run button.");
        String s = "HowAreYou";
        String reversed = "";

        for(int i= s.length()-1;i>=0 ;i-- ){
            //System.out.print(s.charAt(i));
            reversed = reversed + s.charAt(i);
        }

        System.out.println(reversed);
    }
    
}
