package javaclass.demos;

    public class Whileloop {
        public static void main(String[] args) {

            //1 to 100
            int i = 1;
            while (i <= 100) {
                System.out.println(i);
                i++;
            }

            //12345=15
            int number = 12345;
            int sum = 0;
            while (number != 0) {
                int digit = number % 10;
                sum += digit;
                number /= 10;
            }
            System.out.println("sum=" + sum);

            // nested loop
            int x = 1;
            while (x <= 4) {
                int j = 1;
                while (j <= x) {
                    System.out.print(x);
                    j++;
                }
                System.out.println();
                x++;
            }

        }
    }
