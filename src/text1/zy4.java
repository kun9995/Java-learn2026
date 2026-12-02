package text1;

public class zy4 {

        public static void printDepartment(String[] departments) {
            System.out.println("科室信息如下：");
            for (int i = 0; i < departments.length; i++) {
                System.out.println(i + " : " + departments[i]);
            }
        }

        public static void registration(String[] menu, int index) {
            System.out.println();
            System.out.println("您挂号的科室是  " + menu[index]);
            System.out.println("温馨提示：请到指定楼层就诊");
        }

        public static void main(String[] args) {
            String[] departments = {
                    "耳鼻喉科", "皮肤科", "创伤外科",
                    "心脏外科", "神经内科", "中医科"
            };

            printDepartment(departments);
            registration(departments, 2);
        }
    }
