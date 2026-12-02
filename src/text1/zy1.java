package text1;

public class zy1 {

        public static double calcCommission(double saleQuantity) {
            double rate;
            if (saleQuantity <= 5000) {
                rate = 0.08;
            } else if (saleQuantity <= 10000) {
                rate = 0.10;
            } else {
                rate = 0.12;
            }
            return saleQuantity * rate;
        }

        public static void main(String[] args) {
            int saleQuantity = 4000;
            double commission = calcCommission(saleQuantity);
            System.out.println("销售额为" + saleQuantity + "元，提成为 " + commission);
        }
    }
