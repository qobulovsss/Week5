class BoardingPass{
private String seatNumber;
private String gate;
public BoardingPass(String seatNumber, String gate){
this.seatNumber = seatNumber;
this.gate = gate;
}
public String toString(){
return "BoardingPass [Seat: " + seatNumber +", Gate: " + gate + "]";
}
}
class Flight{
private String flightID;
private String destination;
private BoardingPass boardingPass;
public Flight(String flightID, String destination, String seatnumber, String gate) {
this.flightID = flightID;
this.destination = destination;
this.boardingPass = new BoardingPass(seatnumber, gate);
}
public void displayFlightInfo(){
    System.out.println("Flight ID: " + flightID);
    System.out.println("Destination: " + destination);
    System.out.println("Boarding Pass: " + boardingPass);
}
}
public class Problem1{
public static void main(String[] args){
System.out.println("Flight 1");
Flight flight1 = new Flight("AI202", "New YorK", "12A", "B3");
flight1.displayFlightInfo();
    System.out.println("Flight 2");
    Flight flight2 = new Flight("BA456", "London", "8C", "A2");
    flight2.displayFlightInfo();
}
}