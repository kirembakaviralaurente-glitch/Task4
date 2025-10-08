package school;

public class university {
    String name;
    String address;
    String email;
    int phone;
    public university(String name, String address, String email, int phone) {
        if (!email.contains("@")) {
            System.out.println("Invalid email!");
        }
        if (phone < 100000) {
            System.out.println("Phone too short!");
        }

        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;

    }
    public void ShowuniversityInformation() {
        System.out.println("University Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);

    }
}
