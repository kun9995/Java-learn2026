package p09;

public class t1 {
    public static void main(String[] args) {
        String[] ids = {"210211200801010123", "210211200801011237"};
        for (int i = 0; i < ids.length; i++) {
            char gender = ids[i].charAt(16);
            int n = (int) gender;
            if (n % 2 == 0)
                System.out.println(ids[i] + " 男");
            else
                System.out.println(ids[i] + " 女");
        }
    }
}