
public class UserModel {

    private String name;
    private String email;
    private String password;
    private String mobile;
    private String address;

    // ✅ Empty constructor is required for Firebase
    public UserModel() {
    }

    // ✅ Constructor with all fields
    public UserModel(String name, String email, String password, String mobile, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
        this.address = address;
    }

    // ==================== Getters ====================

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAddress() {
        return address;
    }

    // ==================== Setters ====================

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
