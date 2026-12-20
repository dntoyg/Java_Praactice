public class Main{
    public static void main(String[] args){
        System.out.println("=================================");
        System.out.println("       GYM MANAGEMENT SYSTEM");
        System.out.println("=================================");

        Gym gym = new Gym(5);

        GymMember member1 = new GymMember("Dastan",19, "Premium",50.0,12 );
        GymMember member2 = new GymMember("Adil", 19,"Standard", 30.0, 6 );
        GymMember member3 = new GymMember("Nurdaulet",18,"VIP",80.0,12);
        GymMember member4 = new GymMember("Kuanishber", 18);

        gym.addMember(member1);
        gym.addMember(member2);
        gym.addMember(member3);
        gym.addMember(member4);

        System.out.println("\n--- ALL MEMBERS ---");
        gym.printAllMembers();


        member2.deactivateMembership();
        member2.activateMembership();
        member3.deactivateMembership();

        member1.renewMembership(3);
        member1.applyDiscount(10);

        System.out.println("\n--- ACTIVE MEMBERS ---");
        gym.printActiveMembers();

        System.out.println("\n--- SEARCH MEMBER ---");
        GymMember found = gym.searchMember(member1.getId());
        if(found != null){
            System.out.println("Member found:");
            System.out.print(found);
        }
        else{
            System.out.println("Member not found");
        }

        System.out.println("\\n--- GYM STATISTICS ---");
        System.out.println("Total member: " + gym.getMemberCount());
        System.out.println("Gym capacity: " + gym.getCapacity());
        System.out.println("Average age: " + gym.calculateAverageAge());
        System.out.println("Active members: " + gym.countActiveMembers());

        System.out.println("\n--- REMOVE MEMBER ---");
        boolean removed = gym.removeMember(member2.getId());
        System.out.println("Member removed: " + removed);
        gym.printAllMembers();

        System.out.println("\n--- VALIDATION TEST ---");
        try {
            GymMember invalidMember = new GymMember("Invalid", 12);
            gym.addMember(invalidMember);
        } catch(IllegalArgumentException e){
            System.out.println("invalid member rejected: " + e.getMessage());
        }

        System.out.println("\n--- CAPACITY TEST ---");
        Gym smallGym = new Gym(1);
        smallGym.addMember(new GymMember("Batyr", 18));
        boolean added=smallGym.addMember(new GymMember("Alikhan", 18));
        System.out.println("Second member added: "+ added);

        System.out.print("\n--- EMPTY GYM TEST ---");
        Gym emptyGym = new Gym(3);
        emptyGym.printAllMembers();
        System.out.println("Average age: " + emptyGym.calculateAverageAge());
        System.out.println("\n=================================");
        System.out.println("       PROGRAM FINISHED");
        System.out.println("=================================");

    }
}