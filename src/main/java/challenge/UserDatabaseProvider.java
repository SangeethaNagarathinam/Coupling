package challenge;



public class UserDatabaseProvider implements UserDataProvider {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    private String place;


    @Override
    public String getUserDetails() {
        return "User Details from Database:\t"+name+"\t"+place;
    }
}
