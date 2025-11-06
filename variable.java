public class variable {
    public static void main(String[] args) {

        int age = 23;
        int year = 2025;
        int quantity = 1;

        double price = 10000.00;
        double gpa = 2.41;
        double temperature = 9;

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        boolean isStudent = true;
        boolean forSale = false;
        boolean isOnline = true;

        String name = "John Smith";
        String food = "kebab";
        String email = "dummy123@text.com";
        String car = "BMW";
        String color = "Blue";

        System.out.println("Your choice is a " + color + " " + car +  " " + year + " "  );
        System.out.println("The price is: " + currency + price);

        if(forSale){
            System.out.println("There is a " + car + " for sale");    
        }
        else{
            System.out.println("The " + car + " is not for sale");
        }
    }
}
