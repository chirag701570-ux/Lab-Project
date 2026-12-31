public class User {
    private int userId;
    private String name;
    private boolean isPrimeMember;

    public User(int userId, String name, boolean isPrimeMember) {
        this.userId = userId;
        this.name = name;
        this.isPrimeMember = isPrimeMember;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public boolean isPrimeMember() {
        return isPrimeMember;
    }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", name='" + name + "', isPrimeMember=" + isPrimeMember + "}";
    }
}
