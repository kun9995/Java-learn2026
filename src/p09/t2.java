package p09;

public class t2 {
        public static void main(String[] args) {
            // 古诗原文
            String str01 = "床前明月光";
            String str02 = "，疑是地上霜";
            String str = str01 + str02;//+代表连接

            int length = str.length();//获取字符串string长度
            System.out.println("这句诗一共 " + length + " 个字（含标点）");

            char ch = str.charAt(3);
            System.out.println("第4个字是：" + ch);

            String strsub = str.substring(1);
            System.out.println("从第2个字开始读：" + strsub);

            String strsub02 = strsub.substring(1, 2);
            System.out.println("再截一个字：" + strsub02);

            int position = str.indexOf("霜");
            System.out.println("“霜”字出现在第 " + position + " 个位置");

            // 替换演示：把"明月光"换成"加班忙"
            String newstr = str.replace("明月光", "加班忙");
            System.out.println("改三个字，诗风突变：" + newstr);

            // trim 演示：去掉前后空格
            String mystring = "   举头望明月   ";
            System.out.println("带空格的原文：[" + mystring + "]");
            String mystring02 = mystring.trim();
            System.out.println("去掉前后空格：[" + mystring02 + "]");

            // split 演示：把整首《静夜思》按逗号拆成四句
            String string = "床前明月光，疑是地上霜，举头望明月，低头思故乡";
            String[] strs = string.split("，");
            System.out.println("《静夜思》共 " + strs.length + " 句：");
            for (int i = 0; i < strs.length; i++) {
                System.out.println("  第" + (i + 1) + "句：" + strs[i]);
            }

            // 再来两个搞笑替换版本
            String worker = string.replace("故乡", "加班");
            System.out.println("\n打工人版：" + worker);

            String student = string.replace("故乡", "期末");
            System.out.println("学生版：" + student);
        }
    }