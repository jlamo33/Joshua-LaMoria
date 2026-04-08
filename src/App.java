
public class App {
    public static void main(String[] args) throws Exception {

        System.out.println(" Product || " + peasentMulti(2092, 822));
        System.out.println(" Product || " + peasentMulti(123, 568));
        System.out.println(" Product || " + peasentMulti(34, 2));
    }

    // Peasent Multiplication Algorithm
    public static int peasentMulti(int x, int y) {

        int product = 0;

        while (x > 0) {

            if (x % 2 != 0) {
                product += y;
            }

            x = (int) Math.floor(x / 2);
            y = y * 2;

        }

        return product;
    }

}
