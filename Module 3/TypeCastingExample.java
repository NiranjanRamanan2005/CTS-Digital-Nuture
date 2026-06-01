public class TypeCastingExample {
    public static void main(String[] args) {
        double num1 = 45.67;
        int intValue = (int) num1;
        int num2 = 25;
        double doubleValue = (double) num2;
        System.out.println("Original Double Value: " + num1);
        System.out.println("Double to Int: " + intValue);

        System.out.println("Original Int Value: " + num2);
        System.out.println("Int to Double: " + doubleValue);

    }
}