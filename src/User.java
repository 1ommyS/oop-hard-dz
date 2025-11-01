public class User implements Identifiable, Validatable {
    private long id;
    private String email;
    private String fullName;
    private long createdAt;
    private int promoCode;


    public User(String fullName, String email, long createdAt, int promoCode) {
        this.id = IdGeneration.genId();
        this.fullName = fullName;
        this.email = email;
        this.createdAt = createdAt;
        this.promoCode = promoCode;
        validate();
    }

    public static User returnById(long id, User[] x) {
        for (User user : x) {
            if (id == user.getId())
                return user;
        }
        throw new IllegalArgumentException("Юзера с таким ID нет " + id);
    }


    public long getCreatedAt() {
        return createdAt;
    }

    public void setiD(long id) {
        if (id < 0) throw new UserValidatableException("ID не должен быть меньше 0");
        this.id = id;
    }

    public void setCreatedAt(long createdAt) {
//        long now = System.currentTimeMillis() / 1000;
//        if (createdAt > now) throw new UserValidatableException("Не верное время User");
        this.createdAt = createdAt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) throw new UserValidatableException("Email не коректный");
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.length() < 5) throw new UserValidatableException("ФИО должно быть больше 5");
        this.fullName = fullName;
    }


    public int getPromoCode() {
        return promoCode;
    }

    public void setPromoCode(int promoCode) {
        UtilValid.positive(promoCode);
        this.promoCode = promoCode;
    }

    @Override
    public String toString() {
        return "User{" +"\n"+
                "createdAt=" + createdAt +
                ", iD=" + id +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", promoCode=" + promoCode +
                '}';
    }

    @Override
    public long getId() {
        return id;
    }

    @Override // ставлю throws чтобы понимали что метод не обработал исключение и выдаст ошибку
    public boolean validate() {
        if (id < 0) throw new UserValidatableException("ID не должен быть миньше 0");
        if (fullName == null || fullName.length() < 5) throw new UserValidatableException("ФИО должно быть больше 5");
        int now = (int) (System.currentTimeMillis() / 1000);
//        if (createdAt > now) throw new UserValidatableException("Не верное время User");
        if (email == null || !email.contains("@")) throw new UserValidatableException("Email не коректный");
        return true;
    }
}
