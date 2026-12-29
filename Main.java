import java.time.LocalDate;
import java.util.Arrays;

class Ticket{
    private String title;
    private int priority;
    private boolean open;
    Ticket(String title , int priority , boolean open){
        this.title = title;
        this.priority = priority;
        this.open = open;
    }

    String getLabel(){
        String data = switch (this.priority){
            case 1 -> "High";
            case 2 -> "Medium";
            case 3 -> "Low";
            default -> "Unknown";
        };
        return data;
    }

    String isUrgent(){
        String value = getLabel();
        if (value.equals("High") && this.open){
            return "URGENT";
        }
        else{
            return "Normal";
        }
    }

    String  getTitle(){
        return this.title;
    }

    void close(){
        if (this.open) this.open = false;
    }


}

public class Main{
    
    public static void main(String[] args){
        System.out.println(LocalDate.now());
        System.out.println("=== Helpdesk Ticket System ===");
        String[] titles = {"Printer not working" , "VPN down", "Password Reset"};
        int[] priorities = {2 , 1, 3};
        boolean[] open = {false , true , true};
        int length = titles.length;
        Ticket[] arr = new Ticket[length];

        for (int i = 0; i < titles.length ; i++){
            arr[i] = new Ticket(titles[i] , priorities[i], open[i]);
        }
        
        int urgentCount = 0;
        for (Ticket t : arr){
            if(t.isUrgent().equals("URGENT")) urgentCount += 1;
            System.out.println(t.getTitle() + " - " + t.getLabel() +  " - " +  t.isUrgent());
        }

        System.out.println("Urgent Count: " + urgentCount);
    }
}