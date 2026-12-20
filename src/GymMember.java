public class GymMember {
    private static int nextId = 1;
    private final int id;
    private String name;
    private int age;
    private String membershipType;
    private double monthlyFee;
    private boolean active;
    private int membershipMonths;

    public GymMember(String name, int age) {
        this(name, age, "Standard", 30.0, 1);
    }

    public GymMember(String name, int age, String membershipType, double monthlyFee, int membershipMonths) {
        this.id = nextId++;
        setName(name);
        setAge(age);
        setMembershipType(membershipType);
        setMonthlyFee(monthlyFee);
        setMembershipMonths(membershipMonths);
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getMembershipType(){
        return membershipType;
    }
    public double getMonthlyFee(){
        return monthlyFee;
    }
    public boolean isActive(){
        return active;
    }
    public int getMembershipMonths(){
        return membershipMonths;
    }
    public void setName(String name){
        if(name == null||name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }
    public void setAge(int age){
        if(age<16 || age>100){
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
        this.age = age;
    }
    public void setMembershipType(String membershipType) {
        if (membershipType == null || membershipType.trim().isEmpty()) {
            throw new IllegalArgumentException("Membership type cannot be empty");
        }
        this.membershipType = membershipType;
    }
    public void setMonthlyFee(double monthlyFee){
        if(monthlyFee<=0 || Double.isNaN(monthlyFee) || Double.isInfinite(monthlyFee)){
            throw new IllegalArgumentException("Monthly fee must be positive");
        }
        this.monthlyFee = monthlyFee;
    }
    public void setMembershipMonths(int membershipMonths ){
        if(membershipMonths<=0){
            throw new IllegalArgumentException("Membership duration must be positive");
        }
        this.membershipMonths = membershipMonths;
    }

    public void activateMembership(){
        active = true;
    }

    public void deactivateMembership(){
        active = false;
    }

    public void renewMembership(int additionalMonths){
        if(additionalMonths <=0){
            throw new IllegalArgumentException("Additional months must be positive");
            }
        membershipMonths += additionalMonths;
        active = true;
    }

    public void applyDiscount(double percentage){
        if (percentage <0 || percentage>100 || Double.isNaN(percentage) || Double.isInfinite(percentage) ){
            throw new IllegalArgumentException("Discount must between 0 and 100");
        }
        monthlyFee = monthlyFee - (monthlyFee * percentage/100);
    }


    @Override public String toString() { return "GymMember {ID=" + id + ", Name='" + name + "', Age=" + age + ", Membership='" + membershipType + "', Monthly Fee=" + monthlyFee + ", Active=" + active + ", Duration=" + membershipMonths + " months}"; }


}
