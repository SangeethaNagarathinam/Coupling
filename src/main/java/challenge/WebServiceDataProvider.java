package challenge;



public class WebServiceDataProvider implements UserDataProvider {
    private String name;
    private String place;

    public void setName(String name) {
        this.name = name;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    @Override
    public String getUserDetails() {
        return "Data from WS:\t"+name+"\t"+place ;
    }
}
