public class GenericEmployee {
    protected String name;
    protected String position;
    protected String email;
    protected String phoneNumber;

    public GenericEmployee() {
        name = "N/A";
        position = "N/A";
        email = "@";
        phoneNumber="";
    }

    public GenericEmployee(String name, String position, String email, String phoneNumber) {
        this.name = name;
        this.position = position;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void printPaySlip() {
        System.out.println("Generic Employee version of print pay slip");
    }
}

