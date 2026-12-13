class SeatManager {
    private PriorityQueue<Integer> availableSeats;
    private int marker;

    public SeatManager(int n) {
        availableSeats = new PriorityQueue<>();
        marker = 1;
    }
    
    public int reserve() {
        if (!availableSeats.isEmpty()) {
            return availableSeats.poll();
        }
        return marker++;
    }
    
    public void unreserve(int seatNumber) {
        availableSeats.offer(seatNumber);
    }
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager obj = new SeatManager(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */