public class Billing {

    // Method to generate bill with consultation fee only
    public void generateBill(int consultationFee) {

        // Display the consultation fee as the total bill
        System.out.println("Total Bill: Rs." + consultationFee);
    }

    // Method to generate bill with consultation fee and medicine fee
    public void generateBill(int consultationFee, int medicineFee) {

        // Add both fees to calculate the total bill
        int total = consultationFee + medicineFee;

        // Display the total bill
        System.out.println("Total Bill: Rs." + total);
    }
}
