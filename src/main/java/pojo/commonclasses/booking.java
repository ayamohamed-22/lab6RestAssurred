package pojo.commonclasses;

public class booking {
    private String firstname;
    private String lastname;
    private int totalprice;
    private boolean depositpaid;
    private bookingdates bookingdates;
    private String additionalneeds;

    public String getfirstname() {
        return firstname;
    }

    public void setfirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getlastname() {
        return lastname;
    }

    public void setlastname(String lastname) {
        this.lastname = lastname;
    }

    public int gettotalprice() {
        return totalprice;
    }

    public void settotalprice(int totalprice) {
        this.totalprice = totalprice;
    }

    public boolean isdepositpaid() {
        return depositpaid;
    }

    public void setdepositpaid(boolean depositpaid) {
        this.depositpaid = depositpaid;
    }

    public pojo.commonclasses.bookingdates getBookingdates() {
        return bookingdates;
    }

    public void setBookingdates(pojo.commonclasses.bookingdates bookingdates) {
        this.bookingdates = bookingdates;
    }

    public String getAdditionalneeds() {
        return additionalneeds;
    }

    public void setAdditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }
}
