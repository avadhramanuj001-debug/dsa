    //Check if two strings are rotations of each other.

    import java.util.Scanner;

    public class cat2q8 {

        public static void main(String args[]) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            String str2 = sc.nextLine();
            boolean bool1 = false;
            String str3 = str;

            if (str.length() == str2.length()) {
                if (str.equals(str2)) {
                    System.out.println("yes");
                } else {
                    for (int i = 0; i < str.length(); i++) {
                        str3 = rotations(str3);
                        if (str3.equals(str2)) {
                            bool1 = true;
                            break;
                        }
                    }
                    if (bool1) {
                        System.out.println("yes");
                    } else {
                        System.out.println("No");
                    }
                }

            } else {
                System.out.println("NO");
            }

        }

        public static String rotations(String str) {
            char ch[] = str.toCharArray();
            char temp = 0;
            for (int idx = 0; idx < ch.length; idx++) {
                if (idx == 0) {
                    temp = ch[idx];
                } else {
                    ch[idx - 1] = ch[idx];
                }
            }
            ch[ch.length - 1] = temp;

            String stri = new String(ch);
            return stri;
        }
    }
    /*
    explanation
    first we take two string 
    then one bool and and new string str3 and str 
    then if both string length are the same then we go further if not then we will directly say no 
    and if length are the same then we see if both string are equal then we print yes 
    and else  then run loop for str.lenght()-1 times and then we call str3 = rotation(str3) each rotation each character move to left the first one go to last 
    and then we compare the rotations string to str2 if both equal then we make the bool = true and break the loop 
    and if not then we run again till the length()-1 time if each time it not equal 
    then after the loop we check the bool if true then yes and else no 
    */