public class swapping {
    static int temp ;
    public static void using_third_variable(int number_1 , int number_2){
        temp = number_1;
        number_1 = number_2;
        number_2= temp;
        System.out.println("using third variable");
        System.out.println("number 1 : "+number_1 + " and number 2 : "+ number_2);
    }

    public static void without_third_variable(int number_1 , int number_2){
        number_1 = number_2;
        number_2 = number_1;
        System.out.println("without third variable");
        System.out.println("number 1 : "+number_1 + " and number 2 : "+ number_2);
    }

    public static void usingmathstrick(int number_1 , int number_2){
        number_1 = number_1 + number_2;
        number_2 = number_1 - number_2;
        number_1= number_1-number_2;
        System.out.println("using mathstrick");
        System.out.println("number 1 : "+number_1 + " and number 2 : "+ number_2);
     }
     public static void usingmultiplication(int number_1 , int number_2){
        number_1 = (number_1 * number_2)/number_1;
        number_2 = (number_1* number_2)/number_2;
        System.out.println("using multiplication");
        System.out.println("number 1 : "+number_1 + " and number 2 : "+ number_2);
     }
    public static void main(String[] args) {
        int number_1= 50;
        int number_2 = 70;
        System.out.println("before swaipping ");
        System.out.println("number 1 : "+number_1 + " and number 2 : "+ number_2);

        using_third_variable(number_1 , number_2);
        without_third_variable(number_1 , number_2);
        usingmathstrick(number_1 , number_2);
        usingmultiplication(number_1,number_2);

    }
}
