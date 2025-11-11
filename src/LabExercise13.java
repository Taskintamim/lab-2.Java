class MobilePhone {
    String brand;
    String model;
    double price;
    MobilePhone(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }
    void makeCall(String number) {
        System.out.println("Calling " + number + " using " + brand + " " + model);
    }
    void showDetails() {
        System.out.println("Phone: " + brand + " " + model + " | Price: " + price);
    }
}
public class LabExercise13 {
    public static void main(String[] args) {
        MobilePhone phone = new MobilePhone("Samsung", "Galaxy A16", 34500);
        phone.showDetails();
        phone.makeCall("01314471151");
    }
}