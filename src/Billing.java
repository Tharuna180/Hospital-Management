
public class Billing {

    public void generateBill(int consultationFee) {

        System.out.println("Total Bill: Rs." + consultationFee);
    }

    public void generateBill(int consultationFee, int medicineFee) {

        int total = consultationFee + medicineFee;

        System.out.println("Total Bill: Rs." + total);
    }
}
