public class MobileTracker {
    public static void main(String[] args) {
        Mobile mobile1 = new Mobile("Samsung Galaxy M32");
        Mobile mobile2 = new Mobile("Redmi Note 12");

        System.out.println("Mobile1 model: " + mobile1.getModel());
        System.out.println("Mobile2 model: " + mobile2.getModel());

        Mobile.showTotalMobiles();
    }
}
class Mobile {
    private String model;
    private static int totalMobiles = 0;

    public Mobile(String model) {
        this.model = model;
        totalMobiles++;
    }

    public String getModel() {
        return model;
    }

    public static void showTotalMobiles() {
        System.out.println("Total mobiles in stock: " + totalMobiles);
    }
}
