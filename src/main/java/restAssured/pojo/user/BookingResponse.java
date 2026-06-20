package restAssured.pojo.user;

public class BookingResponse {
       int bookingid;
       BookingUser booking;

       public BookingResponse(){}

    public BookingResponse(int bookingid, BookingUser booking) {
        this.bookingid = bookingid;
        this.booking = booking;
    }

    public int getBookingId() {
        return bookingid;
    }


    public void setBookingId(int bookingId) {
        this.bookingid = bookingId;
    }

    public BookingUser getBooking() {
        return booking;
    }

    public void setBookingUser(BookingUser booking) {
        this.booking = booking;
    }

    @Override
    public String toString() {
        return "BookingResponse{" +
                "bookingId=" + bookingid +
                ", bookingUser=" + booking +
                '}';
    }
}
