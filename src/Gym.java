public class Gym{
    private final GymMember[] members;
    private int memberCount;

    public Gym(int capacity){
        if (capacity<=0){
            throw new IllegalArgumentException("capacity must be positive");
        }
        members = new GymMember[capacity];
        memberCount = 0;
    }


    public boolean addMember(GymMember member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        if(memberCount ==members.length){
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public GymMember searchMember(int id){
        for(int i = 0; i<memberCount; i++){
            if(members[i].getId() == id){
                return members[i];
            }
        }
        return null;
    }

    public boolean removeMember(int id){
        for(int i =0; i<memberCount; i++){
            if(members[i].getId() == id) {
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

    public void printAllMembers(){
        if(memberCount == 0){
            System.out.println("The gym has no members.");
            return;
        }
        for(int i=0; i<memberCount;i++){
            System.out.println(members[i]);
        }
    }

    public double calculateAverageAge(){
        if(memberCount==0){
            return 0;
        }
        int totalAge = 0;
        for(int i=0;i<memberCount;i++){
            totalAge += members[i].getAge();
        }
        return (double) totalAge/memberCount;
    }

    public int countActiveMembers(){
        int count = 0;
        for(int i=0; i<memberCount; i++){
            if(members[i].isActive()){
                count++;
            }
        }
        return count;
    }

    public void printActiveMembers(){
        System.out.println("Active gym members");
        for (int i=0;i<memberCount;i++){
            if(members[i].isActive()){
                System.out.println(members[i]);
            }
        }
    }

    public int getMemberCount(){
        return memberCount;
    }

    public int getCapacity(){
        return members.length;
    }
}