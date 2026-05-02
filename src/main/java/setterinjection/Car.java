package setterinjection;


public class Car {
    private Specification specification;

    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    public void displayDeatils(){
        System.out.println("Car Deatils:"+specification.toString());
    }
}
