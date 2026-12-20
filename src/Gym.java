public class Gym {

    private GymMember[] members;
    private int memberCount;


    // Constructor
    public Gym(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        members = new GymMember[capacity];
        memberCount = 0;
    }


    // Add member
    public boolean addMember(GymMember member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        if (memberCount == members.length) {
            return false;
        }

        members[memberCount] = member;
        memberCount++;

        return true;
    }


    // Search member by ID
    public GymMember searchMember(int id) {

        for (int i = 0; i < memberCount; i++) {

            if (members[i].getId() == id) {
                return members[i];
            }
        }

        return null;
    }


    // Remove member by ID
    public boolean removeMember(int id) {

        for (int i = 0; i < memberCount; i++) {

            if (members[i].getId() == id) {

                // Move remaining elements one position left
                for (int j = i; j < memberCount - 1; j++) {
                    members[j] = members[j + 1];
                }

                members[memberCount - 1] = null;
                memberCount--;

                return true;
            }
        }

        return false;
    }


    // Display all members
    public void printAllMembers() {

        if (memberCount == 0) {
            System.out.println("The gym has no members.");
            return;
        }

        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i]);
        }
    }


    // Statistics 1: Average age
    public double calculateAverageAge() {

        if (memberCount == 0) {
            return 0;
        }

        int totalAge = 0;

        for (int i = 0; i < memberCount; i++) {
            totalAge += members[i].getAge();
        }

        return (double) totalAge / memberCount;
    }


    // Statistics 2: Count active memberships
    public int countActiveMembers() {

        int count = 0;

        for (int i = 0; i < memberCount; i++) {

            if (members[i].isActive()) {
                count++;
            }
        }

        return count;
    }


    // Filter: Display active members
    public void printActiveMembers() {

        System.out.println("Active gym members:");

        for (int i = 0; i < memberCount; i++) {

            if (members[i].isActive()) {
                System.out.println(members[i]);
            }
        }
    }


    // Get current number of members
    public int getMemberCount() {
        return memberCount;
    }


    // Get maximum capacity
    public int getCapacity() {
        return members.length;
    }
}