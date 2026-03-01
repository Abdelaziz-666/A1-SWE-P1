public class Message {
    
    private int id; 
    private int clientId; 
    private String content; 
    private String reply; 

    public Message(int id, int clientId, String content) {
        this.id = id;
        this.clientId = clientId;
        this.content = content;
        this.reply = "No reply yet "; 
    }

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public String getContent() {
        return content;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public void displayMessage() {
        System.out.println("Message ID: [" + id + "] | From Client ID: [" + clientId + "]");
        System.out.println("Message: " + content);
        System.out.println("Reply:   " + reply);
        System.out.println("--------------------------------------------------");
    }
}