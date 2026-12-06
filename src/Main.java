import java.util.Scanner;
void main() {

    // psuedo code
    // num price = 0
    // num shipping rate = 0.02
    // num shipping cost = 0
    // num final price = 0
    //
    // output "Enter price of item"
    // input price
    // if price >= 100 then
    //      output "Price is 100 or greater, shipping is free
    // else if price < 100 then
    //  shippingCost = price * shippingRate
    //  finalCost = price + shippingCost
    // output "a " + price + " item gets a shipping cost of " + shippingCost + " at a 2% rate. the fianl price is " + finalPrice
    // else
    // output "an incorrect value has been inputted"

    // these are declarations, end with ;
    double initialCost = 0;
    String garbage;
    double shippingRate = 0.02;
    double shippingCost = 0;
    double finalCost = 0;

    //this is scanner input, scanner ___ is the name, here it is called scanner in
    Scanner in = new Scanner(System.in);
    System.out.println("Input the cost of your item: ");

    //if the inputted value is a double, proceed with this code
    if (in.hasNextDouble()) {
        initialCost = in.nextDouble();
        in.nextLine(); //this gets rid of \n character caused by pressing enter to send command

       if (initialCost >= 100) { //if price is equal to or more tha 100, do this
            shippingCost = 0;
            System.out.println("Your cost is $100 or more, shipping is free. Final cost equals $" + initialCost);

       } else { //if the item is less than 100, compute and output
           shippingCost = initialCost * shippingRate;
           finalCost = initialCost + shippingCost;
           System.out.println("A $" + initialCost + " item against a 2% shipping rate gives a shipping cost of $" + shippingCost + ", leaving a final cost of $" + finalCost);
        }

    } else { //if the inputted value is not a double, proceed with this code
        garbage = in.nextLine(); //this is a line as it is an inputted text (line) not a number (double)
       System.out.println("You have entered " + garbage + ", an incorrect value, closing program");
    }


}