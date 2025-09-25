import java.io.File;                  // Import the File class

public class Driver {
    public static void main(String [] args) {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));

        // Ex1
        double [] c1 = {6,0,0,5};
        int[] e1 = {0,1,2,3};
        Polynomial p1 = new Polynomial(c1, e1);
        double [] c2 = {0,-2,0,0,-9};
        int[] e2 = {0, 1, 2, 3,4};
        Polynomial p2 = new Polynomial(c2, e2);
        Polynomial s = p1.add(p2);
        //Ex2
        double[] c3 = {0,6,5,0};
        int[] e3 = {1,0,3,2};
        Polynomial p3 = new Polynomial(c3, e3);
        double [] c4 = {-2,0,0,0,-9};
        int[] e4 = {1, 0, 2, 3,4};
        Polynomial p4 = new Polynomial(c4, e4);
        Polynomial s2 = p3.add(p4);
        Polynomial m1 = p1.multiply(p2);
        Polynomial m2 = p4.multiply(p3);
        //Ex3
        File myfile = new File("eq.txt");
        Polynomial p5 = new Polynomial(myfile);

        // Should be 5.8041
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        // Should be 5.8041
        System.out.println("s2(0.1) = " + s2.evaluate(0.1));

        m1.PrintPolynomail();
        System.out.println("----------\n-----------");
        m2.PrintPolynomail();
        System.out.println("----------5555\n5555-----------");
        p5.PrintPolynomail();

        p5.saveToFile("try.txt");

        if(s.hasRoot(1)) {
        System.out.println("1 is a root of s");
        } else {
            System.out.println("1 is not a root of s");
        }
    }
}