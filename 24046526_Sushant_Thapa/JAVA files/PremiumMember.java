public class PremiumMember extends GymMember
 {
    private final double premiumCharge = 50000.0;
    private String personalTrainer;
    private boolean FullPayment;
    private double paidAmount;
    private double discountAmount;

    public PremiumMember(String id, String name, String location, String phone, String email, 
                          String gender, String DOB, String membershipStartDate, String personalTrainer) 
    {
        super(Integer.parseInt(id), name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.FullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }

    public String getPersonalTrainer() 
    {
        return personalTrainer;
    }

    public boolean getFullPayment()
    {
        return FullPayment;
    }

    public double getPaidAmount() 
    {
        return paidAmount;
    }
     public double getDiscountAmount() 
    {
         return discountAmount;
    }

    public double getPremiumCharge()
    {
        return premiumCharge;
    }

    public void markAttendance()
    {
        this.attendance += 1;
        this.loyaltyPoints += 10;
    }

    public String payDueAmount(double amount) 
    {
        if (FullPayment) 
        {
            return "Full payment already made. No due amount is left.";
        }

        if ((paidAmount + amount) > premiumCharge)
        {
            return "Total paid amount exceeds the premium charge.";
        }

        this.paidAmount += amount;
        double remainingAmount = premiumCharge - this.paidAmount;

        if (this.paidAmount == premiumCharge)
        {
            this.FullPayment = true;
        }
        return "Payment successful and the Remaining amount is: " + remainingAmount;
    }

    public double calculateDiscount()
    {
        if (this.FullPayment == true)
        {
            this.discountAmount = premiumCharge * 0.10;
            System.out.println("Discount calculated successfully: " + discountAmount);
        } else
        {
            System.out.println("No discount applicable as full payment is not made.");
        }
        return discountAmount;
    }

    public void revertPremiumMember() 
    {
        super.resetMember();
        this.personalTrainer = "";
        this.FullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }

    public void display()
    {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment is Done: " + FullPayment);
        double remainingAmount = premiumCharge - paidAmount;
        System.out.println("Remaining Amount: " + remainingAmount);
        if (FullPayment)
        {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
