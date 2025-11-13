public class User implements Identifiable {
    private long id;
    private String email;
    private String fullName;
    private long createdAt;

    public User(long id, String email, String fullName, long createdAt) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.createdAt = createdAt;
    }

    @Override
    public long getId() {
        return id;
    }

    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public long getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}