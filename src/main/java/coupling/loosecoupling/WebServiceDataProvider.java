package coupling.loosecoupling;

public class WebServiceDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Data from WS";
    }
}
