package Awesomecucumber.domainObjects;

public class BillingDetails {
    private String billingFirstName;
    private String billingLastName;

    public BillingDetails(String billingFirstName, String billingLastName,
                          String billiAddressOne, String billingCity,
                          String billingStateName, String billingZip, String billingEmail) {
        this.billingFirstName = billingFirstName;
        this.billingLastName = billingLastName;
        this.billiAddressOne = billiAddressOne;
        this.billingCity = billingCity;
        this.billingStateName = billingStateName;
        this.billingZip = billingZip;
        this.billingEmail = billingEmail;
    }

    private String billiAddressOne;
    private String billingCity;
    private String billingStateName;
    private String billingZip;

    public String getBillingFirstName() {
        return billingFirstName;
    }

    public void setBillingFirstName(String billingFirstName) {
        this.billingFirstName = billingFirstName;
    }

    public String getBillingLastName() {
        return billingLastName;
    }

    public void setBillingLastName(String billingLastName) {
        this.billingLastName = billingLastName;
    }

    public String getBilliAddressOne() {
        return billiAddressOne;
    }

    public void setBilliAddressOne(String billiAddressOne) {
        this.billiAddressOne = billiAddressOne;
    }

    public String getBillingCity() {
        return billingCity;
    }

    public void setBillingCity(String billingCity) {
        this.billingCity = billingCity;
    }

    public String getBillingStateName() {
        return billingStateName;
    }

    public void setBillingStateName(String billingStateName) {
        this.billingStateName = billingStateName;
    }

    public String getBillingZip() {
        return billingZip;
    }

    public void setBillingZip(String billingZip) {
        this.billingZip = billingZip;
    }

    public String getBillingEmail() {
        return billingEmail;
    }

    public void setBillingEmail(String billingEmail) {
        this.billingEmail = billingEmail;
    }

    private String billingEmail;
}
