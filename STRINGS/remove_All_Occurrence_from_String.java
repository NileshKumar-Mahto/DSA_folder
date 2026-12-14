package STRINGS;

public class remove_All_Occurrence_from_String {
    public static void main(String[] args) {
        String s = "daabcbaabcbc", part = "abc";
        int partSum = 0;
        for(int i = 0; i < part.length(); i++){
            partSum +=  part.charAt(i) - 'a';
        }
        
        String s1 = "jdfkdsf";
        System.out.println("what is the answer"+partSum);
        // System.out.println(s1.substring(7));
        StringBuilder add = "";
        for(int i = 0; i < s.length(); i++){
            for(int j = i; j < s.length(); j++){
                for(int k = i; k <= j; k++){
                    add += s.charAt(k);
                    
                }
                System.out.println(add);
                if(add.equals(part)){
                    s = s.substring(0 , i) + s.substring(j+1);
                    add = "";
                }
            }
        }

        System.out.println(s);
    }
}
