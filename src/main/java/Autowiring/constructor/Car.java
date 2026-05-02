package Autowiring.constructor;

public class Car {
    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void displayDeatils(){
        System.out.println("Car Deatils:"+specification.toString());
    }
}
