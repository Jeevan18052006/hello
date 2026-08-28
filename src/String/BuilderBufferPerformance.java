package String;

public class BuilderBufferPerformance {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("SNPSU");
        for (int i = 0; i < 1000000; i++) {
            sbf.append("institution");
        }
        System.out.println("Time Taken by StringBuffer: "+(System.currentTimeMillis()-startTime)+" ms");


        startTime = System.currentTimeMillis();
        StringBuilder sbl = new StringBuilder("SNPSU");
        for (int i = 0; i < 1000000; i++) {
            sbl.append("institution");
        }
        System.out.println("Time Taken by StringBuilder: "+(System.currentTimeMillis()-startTime)+" ms");
    }
}
