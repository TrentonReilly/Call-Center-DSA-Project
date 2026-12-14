public interface Contactable {
    public String getPhoneNumber();
    public void setPhoneNumber(String newNumber);
    public String getHomeAddress();
    public void setHomeAddress(String newAddress);
    public void makeCall(Contactable receiver);
    public void receiveCall(Contactable caller);
}
