//import java.util.concurrent.Callable;
//
//public class PTest implements Callable<Boolean> {
//    private final int k;
//
//    public PTest(int k) {
//        this.k = k;
//    }
//
//    @Override
//    public Boolean call() {
//        if (k <= 1) return false;
//        for (int i = 2; i <= Math.sqrt(k); i++) {
//            if (k % i == 0) return false;
//        }
//        return true;
//    }
//
////    public static boolean isPrime(int k) {
////
////    }
//}
