package text1;

public class zy3 {

        public static void printMenu(String[] menu) {
            System.out.println("欢迎光临");
            System.out.println("请点餐");
            for (int i = 0; i < menu.length; i++) {
                System.out.println(i + " : " + menu[i]);
            }
        }

        public static void order(String[] menu, int[] index) {
            System.out.println();
            System.out.println("你共点了 " + index.length + " 个菜，菜单如下：");
            System.out.println();
            for (int i = 0; i < index.length; i++) {
                System.out.println(menu[index[i]]);
            }
        }

        public static void main(String[] args) {
            String[] menu = {"五彩扇贝", "铁板鱿鱼", "咸鱼饼子", "海鲜焖子", "酒香大虾"};
            int[] index = {0, 1};

            printMenu(menu);
            order(menu, index);
        }
    }

