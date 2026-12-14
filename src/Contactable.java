public interface Contactable {
    public String getPhoneNumber();
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress();
    public void setHomeAddress(String newAddress);
    public void makeCall(Contactable receiver, String issue);
    public void receiveCall(Call call);
}
