import java.util.Scanner;

//class ItemCosts

//   main()
//      num itemPrice = 0
//      num SHIPPING_RATE = .02
//      num totalItemPrice = 0
//      num totalCombinedCost = 0
//      num shippingCost = 0
//         output “Enter price of item.”
//         input itemPrice
//         if totalItemPrice <= 100 then
//            shippingCost = totalItemPrice * SHIPPING_RATE
//            output “Shipping costs are “ + shippingCost
//         endif
//      totalCombinedCost = totalItemPrice + shippingCost
//      output “The total cost including shipping is “ + totalCombinedCost
//   return
//end class
void main() {
    int itemPrice = 0;
    double SHIPPING_RATE = .02;
    double totalItemPrice = 0;
    double shippingCost = 0;
    Scanner in = new Scanner(System.in);
    System.out.print("Enter the item price: ");
    itemPrice = in.nextInt();
    in.nextLine();
    if (itemPrice < 100) {
        shippingCost = (itemPrice * SHIPPING_RATE);
        totalItemPrice = itemPrice + shippingCost;
        System.out.println("The cost of shipping is " + shippingCost);
        System.out.println("and the total cost is " + totalItemPrice);
        in.nextLine();
    } else {
        System.out.println("Shipping is free, therefore the total price is " + itemPrice);
    }
}