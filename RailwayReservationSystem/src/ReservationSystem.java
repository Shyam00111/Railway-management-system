import java.util.*;

public class ReservationSystem {

    private final int MAX_SEATS;
    private final Map<Integer, Passenger> confirmed;
    private final Queue<Passenger> waitingList;
    private final Set<String> bookedContacts;

    public ReservationSystem(int capacity) {
        this.MAX_SEATS = capacity;
        this.confirmed = new HashMap<>();
        this.waitingList = new LinkedList<>();
        this.bookedContacts = new HashSet<>();
    }

    public Ticket bookSeat(Passenger p) {

        if (bookedContacts.contains(p.getContact())) {
            return new Ticket(-1, "Duplicate", p);
        }

        if (confirmed.size() < MAX_SEATS) {
            int seat = nextAvailableSeat();
            confirmed.put(seat, p);
            bookedContacts.add(p.getContact());
            return new Ticket(seat, "Confirmed", p);
        } else {
            waitingList.offer(p);
            bookedContacts.add(p.getContact());
            return new Ticket(-1, "Waiting", p);
        }
    }

    private int nextAvailableSeat() {
        for (int i = 1; i <= MAX_SEATS; i++) {
            if (!confirmed.containsKey(i)) {
                return i;
            }
        }
        return -1;
    }

    public boolean cancelBySeat(int seat) {
        Passenger removed = confirmed.remove(seat);
        if (removed == null) return false;

        bookedContacts.remove(removed.getContact());
        promoteFromWaiting(seat);
        return true;
    }

    public boolean cancelByContact(String contact) {

        Integer seatToRemove = null;

        for (Map.Entry<Integer, Passenger> entry : confirmed.entrySet()) {
            if (entry.getValue().getContact().equals(contact)) {
                seatToRemove = entry.getKey();
                break;
            }
        }

        if (seatToRemove == null) return false;

        Passenger removed = confirmed.remove(seatToRemove);
        bookedContacts.remove(removed.getContact());
        promoteFromWaiting(seatToRemove);
        return true;
    }

    private void promoteFromWaiting(int freedSeat) {
        Passenger next = waitingList.poll();
        if (next != null) {
            confirmed.put(freedSeat, next);
        }
    }

    public void showConfirmed() {
        System.out.println("\n--- Confirmed Passengers ---");
        for (int i = 1; i <= MAX_SEATS; i++) {
            Passenger p = confirmed.get(i);
            if (p != null) {
                System.out.println("Seat " + i + " -> " + p);
            }
        }
    }

    public void showWaiting() {
        System.out.println("\n--- Waiting List ---");
        int pos = 1;
        for (Passenger p : waitingList) {
            System.out.println("Position " + pos++ + " -> " + p);
        }
    }

    public int getAvailableSeats() {
        return MAX_SEATS - confirmed.size();
    }
}