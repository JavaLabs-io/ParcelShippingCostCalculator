import java.util.Scanner;

public class ParcelShippingCostCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("--- Parcel Shipping Cost Calculator ---");

        System.out.print("Enter package weight (kg): ");
        double weight = input.nextDouble();

        System.out.print("Enter shipping distance (km): ");
        int distance = input.nextInt();

        int baseCharge = 50;
        int weightCharge;
        int distanceCharge;

        if (weight <= 5) {
            weightCharge = 20;
        } else if (weight <= 10) {
            weightCharge = 50;
        } else {
            weightCharge = 100;
        }

        if (distance <= 100) {
            distanceCharge = 30;
        } else if (distance <= 500) {
            distanceCharge = 80;
        } else {
            distanceCharge = 150;
        }

        int estimatedDays;

        if (distance <= 100) {
            estimatedDays = 1;
        } else if (distance <= 500) {
            estimatedDays = 3;
        } else {
            estimatedDays = 5;
        }

        int totalCost = baseCharge + weightCharge + distanceCharge;

        System.out.println("\n--- Shipping Summary ---");
        System.out.println("Weight             : " + weight + " kg");
        System.out.println("Distance           : " + distance + " km");
        System.out.println("Shipping Cost      : ₹" + totalCost);
        System.out.println("Estimated Delivery : " + estimatedDays + " day(s)");

        input.close();
    }
}
