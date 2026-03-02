public class Ticket {

    private int seatNumber;   
    private String status;    
    private Passenger passenger;

    public Ticket(int seatNumber, String status, Passenger passenger) {
        this.seatNumber = seatNumber;
        this.status = status;
        this.passenger = passenger;
    }

    public int getSeatNumber() { 
        return seatNumber; 
    }

    public String getStatus() { 
        return status; 
    }

    public Passenger getPassenger() { 
        return passenger; 
    }

    public void setSeatNumber(int seatNumber) { 
        this.seatNumber = seatNumber; 
    }

    public void setStatus(String status) { 
        this.status = status; 
    }
}