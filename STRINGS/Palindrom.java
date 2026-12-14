package STRINGS;

public class Palindrom {

    static boolean check(char ch){
        if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        int st=0;
        int end=s.length()-1;

        while(st < end){
            if(!check(s.charAt(st))){
                st++;
                continue;
            }
            else if(!check(s.charAt(end))){
                end--;
                continue;
            }
            else if(Character.toLowerCase(s.charAt(st)) != Character.toLowerCase(s.charAt(end)) ){
                System.out.println("The string is not an palindrom");
                return;
            }
            else{
                st++;
                end--;
            }
        }

        System.out.println("The string is an palindrom");;
    }

}
