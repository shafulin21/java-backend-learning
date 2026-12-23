package Catch;

public class TeamException extends RuntimeException {
    static final long serialVersionUID = 23423423435L;
    private final int idNumber;

    public TeamException(String message, int id) {
        super(message);
        this.idNumber = id;
    }
    public int getID(){
        return idNumber;
    }
    
}
