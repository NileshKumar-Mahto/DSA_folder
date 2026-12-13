package STRINGS;

public class Reverse_words {
    public static void main(String[] args) {
        String s = " the sky is blue 323 ";

        String reverse = "" , curr = "";

        for(int i = 0; i < s.length();  i++){
            char ch = s.charAt(i);

            if(ch == ' ' && !curr.equals("")){
                reverse = curr + " " + reverse;
                curr = "";
            }
            else if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
                curr += ch;
            }
            else{
                continue;
            }
        }

        if(!curr.equals("")){
            reverse = curr + " " + reverse;
        }

        System.out.println(reverse.trim());
    }
}
