class BoardingPass{
    private String seatNumber;
    private String gate;
    public BoardingPass(String s, String g){
        this.seatNumber=s;
        this.gate=g;
    }
    public String toString(){
        return "seat-number:" + seatNumber + ", " + "gate:" + gate;
    }
}
class Flight{
    private String flightID;
    private String destination;
    BoardingPass board;

    public Flight(String f, String d, String seat, String gate){
        this.flightID=f;
        this.destination=d;
        board=new BoardingPass(seat, gate);

    }

    public BoardingPass getBoard() {
        return board;
    }

    public void setBoard(BoardingPass board) {
        this.board = board;
    }

    public String toString(){
        return "flightID:" + flightID + ", " + "destination:" + destination+", ";
    }
}

public class p1 {
    public static void main(String[] args){
        Flight plane=new Flight("7777", "Tashkent", "A", "Main-gate");
        System.out.print(plane);
        System.out.print(plane.getBoard());
    }
}
