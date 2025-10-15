import java.util.Scanner;

public class FactorialTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a value for n: ");
        int n = in.nextInt();

        FacN t = new FacN(n);
        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
        }

        System.out.println("Fac(" + n + ") = "
                + t.getResult());
    }
}


class FacN extends Thread {
    private int n = 0;
    private long result = 0L;

    public FacN( int n ) {
        this.n = n;
    }

    public void run() {
        // fac(0) = 1
        long fac = 1;
        int k = 0;
        while( k < n ) {
            fac = fac * (k+1);
            k++;
        }
        result = fac;
    }

    public long getResult() {
        return result;
    }
}