public class RegularMember extends GymMember
 {
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    public RegularMember(int id, String name, String location, String phone, String email,
                          String gender, String DOB, String membershipStartDate, String referralSource)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.plan = "Basic";
        this.price = 6500;
    }

    public int getAttendanceLimit()
    { 
        return attendanceLimit; 
    }

    public boolean getIsEligibleForUpgrade() 
    {
        return isEligibleForUpgrade; 
    }

    public String getRemovalReason()
    { 
        return removalReason; 
    }

    public String getReferralSource() 
    {
        return referralSource; 
    }

    public String getPlan()
    {
        return plan; 
    }

    public double getPrice()
    {
        return price; 
    }

    public int getAttendance() 
    {
        return this.attendance; 
    } 

    public void markAttendance() 
    {
        this.attendance += 1;
        this.loyaltyPoints += 5;
        if (this.attendance >= attendanceLimit) 
        {
            this.isEligibleForUpgrade = true;
        }
    }

    public double getPlanPrice(String plan)
    {
        if (plan == null) return -1; 
        switch (plan.toLowerCase())
        {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1;
        }
    }

    public String upgradePlan(String newPlan) 
    {
        if (!isEligibleForUpgrade) 
        {
            return "Upgrade not allowed. Attendance limit not reached.";
        }
        if (this.plan.equalsIgnoreCase(newPlan))
        {
            return "You are already subscribed to this plan.";
        }
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1)
        {
            return "Invalid plan selection.";
        }
        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded successfully to " + newPlan;
    }

    public void revertRegularMember(String removalReason) {
        this.resetMember(); 
        this.isEligibleForUpgrade = false;
        this.plan = "Basic";
        this.price = 6500;
        this.attendance = 0; 
        this.removalReason = (removalReason != null) ? removalReason : "";
    }

    public void display() {
        super.display();
        System.out.println("Plan: " + this.plan);
        System.out.println("Price: " + this.price);
        if (!this.removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + this.removalReason);
        }
    }
}