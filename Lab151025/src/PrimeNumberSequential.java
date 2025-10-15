//public class PrimeNumberSequential {
//    static final int N = 10000000;
//    public static void main (String[] args) {
//        long startTime = System.currentTimeMillis();
//        int freq = 1;
//        for (int k =3; k < N; k = k + 2)
//            if(PTest.isPrime(k))
//                freq++;
//        long endTime = System.currentTimeMillis();
//        long runningTime = endTime-startTime;
//        System.out.print("Number of primes in range %d to %d = %d\n");
//        System.out.println(runningTime + "millisecs(" + (runningTime/1000.0) + ")secs");
//    }
//}