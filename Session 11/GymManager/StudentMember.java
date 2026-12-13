package GymManager;

public class StudentMember extends Member {
	private String collegeName;

    // baseFee is reduced by 20% before being passed to the parent
    public StudentMember(int memberId, String name, String city, double baseFee, String collegeName) {
        super(memberId, name, city, baseFee * 0.80);
        this.collegeName = collegeName;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void showCollege() {
        System.out.println("  College: " + collegeName);
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("  [Student] Code: " + membershipCode()
                + " | College: " + collegeName + " (20% student discount)");
    }
}
