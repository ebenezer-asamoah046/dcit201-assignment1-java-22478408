// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 4

public abstract class Notification {
    private final String recipient;
    private final String message;


    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }


    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        if (!isValidRecipient()){
            return "Invalid Recipient";
        }

        String preview = getMessage();

        if (getMessage().length() > 30){
            preview = getMessage().substring(0, 30) + "...";
        }

        return String.format("%s | Recipient: %s | Message: %s | Cost: GHS %.2f", getChannel(), getRecipient(), preview, getCost());
    }

}
