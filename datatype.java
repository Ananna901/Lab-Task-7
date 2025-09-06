public class datatype {
public static void main(String[] args) {
    byte b = 1;
    char c = 'I';
    short s = 1024;
    int i = 1000000;
    float f = 5.67f;
    double d = 1.100023005;
    System.out.println("the result of b*f: " + (f*b));
    System.out.println("the result of i/c: " + (i/c));
    System.out.println("the result of d*s: " + (d*s));
    double result = ((f*b) + (i/c) - (d*s));
    System.out.println((f*b) + "+" + (i/c) + "-" + (d*s));
    System.out.println(" result = " + result);
}
}