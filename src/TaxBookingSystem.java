import java.util.*;

public class TaxBookingSystem {

    static List<Taxi> taxis = new ArrayList<Taxi>();
    static Scanner sc = new Scanner(System.in);
    static int customerCount = 1;

     public static void main(String[] agrs){

         System.out.print("Enter Number of Taxi: ");
         int numTaxis = sc.nextInt();
         startTaxi(numTaxis);

         while(true){
             System.out.println("\n 1. Book a Taxi \n 2. Display all Taxis \n 3. Exit");
             System.out.println("Enter your choice: ");
             int choice = sc.nextInt();

             switch(choice){
                 case 1: {
                     bookTaxi();
                     break;
                 }
                 case 2: {
                     displayTaxiDetails();
                     break;
                 }
                 case 3: {
                     System.out.println("Exit....");
                     return ;
                 }
                 default: System.out.println("Invalid choice, please Choose Between 1 - 3");
             }
         }
     }

     public static void startTaxi(int n){
             for(int i = 1; i <= n; i++){
                 taxis.add(new Taxi(i));
        }
    }

    public static void bookTaxi(){

        int customerID = customerCount++;
        System.out.print("\n Enter the Pickup Point(A - F): ");
        char from = sc.next().toUpperCase().charAt(0);
        System.out.print("\n Enter the Drop Point(A - F): ");
        char to = sc.next().toUpperCase().charAt(0);
        System.out.print("\n Enter the Pickup Time: ");
        int pickupTime = sc.nextInt();

        // Create a obj of Taxi class
        Taxi selectedTaxi = null;
        int miniDistance = Integer.MAX_VALUE;

        for(Taxi taxi : taxis){
            if(taxi.isAvailable(pickupTime)){

                int distance = Math.abs(taxi.currentPoint - from); // to find distance from booking.
                // it will check if distance is <, it will allocate that taxi orElse check with below conditions.
                if(selectedTaxi == null ||
                        distance < miniDistance ||
                        (distance == miniDistance &&
                                taxi.totalEarnings < selectedTaxi.totalEarnings)){
                    selectedTaxi = taxi;
                    miniDistance = distance;
                }
            }
        }
        if(selectedTaxi == null){
            System.out.println("No taxi available, Rejected");
            return;
        }

        int dropTime = pickupTime + Math.abs(to -  from);
        int amount = selectedTaxi.calculateTotalEarnings(from,to);
        int bookingID = selectedTaxi.bookings.size()+1;

        Booking booking = new Booking(bookingID, customerID, from, to, pickupTime, dropTime, amount);
        selectedTaxi.addBooking(booking);
        System.out.println("Taxi : " + selectedTaxi.id + " allocated...");
    }

    public static void displayTaxiDetails(){
         for(Taxi taxi : taxis) {
             System.out.println("Taxi : " + taxi.id + " Total Earning : " + taxi.totalEarnings);

             System.out.printf("%-9s %-10s %-4s %-2s %-10s %-8s %-6s\n",
                     "bookingID",
                     "customerID",
                     "from",
                     "to",
                     "pickupTime",
                     "dropTime",
                     "amount");



             for(Booking booking : taxi.bookings){
                 System.out.printf("%-9d %-10d %-4c %-2c %-10d %-8d %-6d\n",
                         booking.bookingID,
                         booking.customerID,
                         booking.from,
                         booking.to,
                         booking.pickupTime,
                         booking.dropTime,
                         booking.amount);
             }
         }

    }

}
