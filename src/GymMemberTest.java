public class GymMemberTest {

    public static void main(String[] args) {

        System.out.println("======= GYM MEMBER TESTS =======");


        // Test 1: Normal member creation
        GymMember member1 = new GymMember("Dastan", 18);

        check("Member created successfully",
                member1.getName().equals("Dastan"));


        // Test 2: Age saved correctly
        check("Age saved correctly",
                member1.getAge() == 18);


        // Test 3: Unique IDs
        GymMember member2 = new GymMember("Alex", 20);

        check("Every member has a unique ID",
                member1.getId() != member2.getId());


        // Test 4: Boundary case - minimum age
        GymMember member3 = new GymMember("John", 16);

        check("Minimum valid age accepted",
                member3.getAge() == 16);


        // Test 5: Invalid age
        boolean invalidAgeRejected = false;

        try {
            new GymMember("Peter", 12);
        } catch (IllegalArgumentException e) {
            invalidAgeRejected = true;
        }

        check("Invalid age rejected", invalidAgeRejected);


        // Test 6: Invalid name
        boolean invalidNameRejected = false;

        try {
            new GymMember("", 20);
        } catch (IllegalArgumentException e) {
            invalidNameRejected = true;
        }

        check("Empty name rejected", invalidNameRejected);


        // Test 7: Invalid monthly fee
        boolean invalidFeeRejected = false;

        try {
            new GymMember("David", 25, "Premium", -10, 12);
        } catch (IllegalArgumentException e) {
            invalidFeeRejected = true;
        }

        check("Negative monthly fee rejected", invalidFeeRejected);


        // Test 8: Membership deactivation
        member1.deactivateMembership();

        check("Membership deactivated",
                !member1.isActive());


        // Test 9: Membership activation
        member1.activateMembership();

        check("Membership activated",
                member1.isActive());


        // Test 10: Membership renewal
        member1.renewMembership(5);

        check("Membership renewed",
                member1.getMembershipMonths() == 6);


        // Test 11: Discount
        member1.applyDiscount(20);

        check("Discount applied correctly",
                Math.abs(member1.getMonthlyFee() - 24.0) < 0.001);


        // Test 12: Gym container
        Gym gym = new Gym(2);

        gym.addMember(member1);
        gym.addMember(member2);

        check("Members added to gym",
                gym.getMemberCount() == 2);


        // Test 13: Full gym
        boolean added = gym.addMember(member3);

        check("Full gym rejects additional members",
                !added);


        // Test 14: Search
        check("Member search works",
                gym.searchMember(member1.getId()) == member1);


        // Test 15: Remove member
        boolean removed = gym.removeMember(member1.getId());

        check("Member removed successfully",
                removed && gym.getMemberCount() == 1);


        // Test 16: Average age
        check("Average age calculated correctly",
                Math.abs(gym.calculateAverageAge() - 20.0) < 0.001);


        System.out.println("================================");
        System.out.println("TESTING FINISHED");
    }


    // Helper method
    public static void check(String testName, boolean condition) {

        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }
}