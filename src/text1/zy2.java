package text1;

public class zy2 {

        public static void printSalary(double hours) {
            double total;
            if (hours <= 40) {
                total = hours * 20;
            } else {
                total = 40 * 20 + (hours - 40) * 20 * 1.5;
            }
            System.out.println("工作时长为  " + hours + "  总收入为 " + total);
        }

        public static void main(String[] args) {
            printSalary(56);
            printSalary(30);
        }
    }

