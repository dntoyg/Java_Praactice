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

    public GymMember(String name, int age, String membershipType, double monthlyFee, int memvershipMonths) {
        this.id = nextId++;
        setName(name);
        setAge(age);
        setMembershipType(membershipType);
        srtMonthlyFee(monthlyFee);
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
    }



}