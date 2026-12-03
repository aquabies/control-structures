import java.util.Scanner;

public class JeepneyBoundaryTracker{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        double boundary = 1200;
        double earned = 0;
        double insufficient = 0;
        double totalEarnings = 0;
        int daysWithTrips = 0;
        int daysBoundaryReached = 0;
        for (int day = 1; day <= days; day++){
            double collection = input.nextDouble();
            if (collection == 0){
                earned = 0;
                System.out.println("Day " + day + ": No Trip");
            } else if (collection > 1200){
                earned = collection - boundary;
                System.out.printf("Day %d: P%.2f, earned P%.2f%n", day, collection, earned);
                daysWithTrips++;
                daysBoundaryReached++;
            } else if (collection == 1200){
                earned = 0;
                System.out.printf("Day %d: P%.2f, earned P%.2f%n", day, collection, earned);
                daysWithTrips++;
                daysBoundaryReached++;
            } else if (collection < 1200){
                earned = 0;
                insufficient = boundary - collection;
                System.out.printf("Day %d: P%.2f, short by P%.2f%n", day, collection, insufficient);
                daysWithTrips++;
            }
            totalEarnings += earned;
        }
        System.out.println("Days with Trips: " + daysWithTrips);
        System.out.println("Days Boundary Reached: " + daysBoundaryReached);
        System.out.printf("Driver Earnings: P%.2f%n", totalEarnings);
    }
}
