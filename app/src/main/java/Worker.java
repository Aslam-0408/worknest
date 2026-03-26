

public class Worker {
    private String name;
    private String email;
    private String password;
    private String mobile;
    private String age;
    private String address;
    private String education;
    private String skills;
    private String experience;

    // ✅ No-argument constructor required by Firebase
    public Worker() {
    }

    // ✅ Full constructor (optional, for inserting data)
    public Worker(String name, String email, String password, String mobile, String age,
                  String address, String education, String skills, String experience) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
        this.age = age;
        this.address = address;
        this.education = education;
        this.skills = skills;
        this.experience = experience;
    }

    // ✅ Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
}
