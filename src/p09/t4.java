package p09;

public class t4 {
    public static void main(String[] args) {
        isHuiwen("天连水尾水连天");
        isHuiwen("海上升明月");
        isTel("13922222222");
        isTel("1380013111111111111110");
       //判断形参是不是11位数的手机号
        public  static void isTel(String tel) {
            if (tel.length() == 11) {
                System.out.println(tel + " 是11位数的手机号");
            } else {
                System.out.println(tel + " 不是11位数的手机号");
            }
        }
        //判断是不是回文数
        public static void isHuiwen(int num) {
            for(int i = 0; i < num.length() / 2; i++){
                char b = num.charAt(i);
                char a = num.charAt(num.length() - 1 - i);
                if (b != a) {
                    System.out.println(num + " 不是回文数");
                }
            }
        }
    }
}
