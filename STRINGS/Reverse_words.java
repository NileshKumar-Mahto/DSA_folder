package STRINGS;

public class Reverse_words {
    public static void main(String[] args) {
        String s = " the sky is blue 323 ";

        // String reverse = "" , curr = "";

        // for(int i = 0; i < s.length();  i++){
        //     char ch = s.charAt(i);

        //     if(ch == ' ' && !curr.equals("")){
        //         reverse = curr + " " + reverse;
        //         curr = "";
        //     }
        //     else if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
        //         curr += ch;
        //     }
        //     else{
        //         continue;
        //     }
        // }

        // if(!curr.equals("")){
        //     reverse = curr + " " + reverse;
        // }

        // System.out.println(reverse.trim());

         int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        StringBuilder ans = new StringBuilder();
        sb.reverse();

        for(int i = 0; i < n; i++){
            StringBuilder word = new StringBuilder();
            while( i < n && sb.charAt(i) != ' '){
                word.append(sb.charAt(i));
                i++;
            }
             word.reverse();
            if(word.length() > 0){
                if(ans.length() > 0){
                    ans.append(' ');
                }
                ans.append(word);
            }
        }
        System.out.println(ans);

        System.out.println(ans.toString());
    }
}
