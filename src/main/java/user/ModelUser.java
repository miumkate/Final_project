package user;

public class ModelUser {

    private final String email;
    private final String password;


    public ModelUser(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
