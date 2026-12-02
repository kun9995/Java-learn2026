package p09;

public class t3 {
        public static void main(String[] args) {

            String string1="abcd";
            String string2=new String("abcd");
            System.out.println("两个字符串内容相等吗？："+(string1==string2));
            System.out.println("两个字符串内容相等吗？："+(string1.equals(string2)));

            String string3="abcd";
            String string4=new String("abcd");
            System.out.println("string1==string3？："+(string1==string3));
            System.out.println("string2==string4?"+(string2==string4));
        }
    }

