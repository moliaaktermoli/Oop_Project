package model;

public class Donor extends Person {
    private String donorId, profession;
    private double monthlyIncome, contributionPercentage, donationAmount;
    public Donor(String donorId, String name, String mobileNumber, String email,
                 String profession, double monthlyIncome, double contributionPercentage,
                 double donationAmount) {
        super(name, mobileNumber, email);
        this.donorId = donorId; this.profession = profession;
        this.monthlyIncome = monthlyIncome; this.contributionPercentage = contributionPercentage;
        this.donationAmount = donationAmount;
    }
    public String getDonorId() { return donorId; }
    public void setDonorId(String donorId) { this.donorId = donorId; }
    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(double monthlyIncome) { this.monthlyIncome = monthlyIncome; }
    public double getContributionPercentage() { return contributionPercentage; }
    public void setContributionPercentage(double value) { this.contributionPercentage = value; }
    public double getDonationAmount() { return donationAmount; }
    public void setDonationAmount(double donationAmount) { this.donationAmount = donationAmount; }
    @Override
    public String displayDetails() {
        return "Donor ID: " + donorId + ", Name: " + getName()
                + ", Mobile: " + getMobileNumber();
    }
}
