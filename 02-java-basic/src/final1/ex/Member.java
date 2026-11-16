package final1.ex;

public class Member {
    private final String ID;
    private String name;

    public Member(String id, String name) {
        this.ID = id;
        this.name = name;
    }

    public void changeData(String name) {
        this.name = name;
    }

    public void print() {
        System.out.println("id:" + ID + "  name:" + name);
    }
}
