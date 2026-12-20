public class GymMemberTest{
    public static void main(String[] args){
        System.out.println("======= GYM MEMBER TESTS =======");

        GymMember member1 = new GymMember("Dastan", 18);
        check("Member created successfully", member1.getName().equals("Dastan"));
        check("Age saved correctly", member1.getAge()==18);
        GymMember member2 = new GymMember("Alex", 20);
        check("Every member has a unique ID", member1.getId()!=member2.getId());
        GymMember member3= new GymMember("John", 16);
        check("Minimum valid age accepted", member3.getAge()==16);
        boolean invalidAgeRejected = false;
        try{
            new GymMember("peter", 12);
        }catch(IllegalArgumentException e){
            invalidAgeRejected = true;
        }
        check("Invalid age rejected", invalidAgeRejected);
        boolean invalidNameRejected = false;
        try{
            new GymMember("",20);
        }catch(IllegalArgumentException e){
            invalidNameRejected = true;
        }
        check("Empty name rejected", invalidNameRejected);

        boolean invalidFeeRejected = false;

        try{
            new GymMember("David", 25, "premium", -10, 12);
        }catch(IllegalArgumentException e){
            invalidFeeRejected = true;
        }
        check("Negative monthly fee rejected", invalidFeeRejected);

        member1.deactivateMembership();
        check("Membership activated", !member1.isActive());
        member1.activateMembership();
        check("Membership deactivated", member1.isActive());

        member1.renewMembership(5);
        check("Membership renewed", member1.getMembershipMonths()==6);

        member1.applyDiscount(20);
        check("Discount applied correctly", Math.abs(member1.getMonthlyFee()-24)<0.001);

        Gym gym = new Gym(2);
        gym.addMember(member1);
        gym.addMember(member2);
        check("member added to gym", gym.getMemberCount()==2);

        boolean added = gym.addMember(member3);
        check("Full gym reject  additional members", !added);

        check("Member search works", gym.searchMember(member1.getId()) == member1);

        boolean removed = gym.removeMember(member1.getId());
        check("Member removed successfully", removed && gym.getMemberCount() == 1);

        System.out.println("================================");
        System.out.println("TESTING FINISHED");

    }
    public static void check(String testName, boolean condition){
        if(condition){
            System.out.println("Pass " + testName);
        }
        else{
            System.out.println("Fail " + testName);
        }
    }
}