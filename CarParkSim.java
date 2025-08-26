import java.util.Scanner;

public class CarParkSim {
    
    public static void main(final String[] args) {
        final Scanner keyboard = new Scanner(System.in);
        
        // Create Clock and Register objects
        Clock clock = new Clock(new Time("00:00:00"));
        Register register = new Register();
        
        System.out.println("Car Park Simulator");
        System.out.println("The current time is " + clock.examine().toString() + ".");
        System.out.println("Commands: advance {minutes}, arrive, depart, quit.");
        System.out.print(">");
        
        String input = keyboard.next().toLowerCase();
        while (!input.equals("quit")) {
            if (input.equals("advance")) {
                int minutes = keyboard.nextInt();
                clock.advance(new Duration("minute", minutes));
                System.out.println("The current time is " + clock.examine().toString() + ".");
            }
            else if (input.equals("arrive")) {
                String uid = UIDGenerator.makeUID();
                Ticket ticket = new Ticket(clock.examine(), uid);
                register.add(ticket);
                System.out.println("Ticket issued: " + ticket.toString() + ".");
            }
            else if (input.equals("depart")) {
                String ticketID = keyboard.next();
                if (register.contains(ticketID)) {
                    Ticket ticket = register.retrieve(ticketID);
                    Duration stayDuration = ticket.age(clock.examine());
                    
                    System.out.println("Ticket details: " + ticket.toString() + ".");
                    System.out.println("Current time: " + clock.examine().toString() + ".");
                    
                    long hours = stayDuration.intValue("hour");
                    long minutes = stayDuration.remainder(new Duration("hour", 1)).intValue("minute");
                    System.out.println("Duration of stay: " + hours + " hours " + minutes + " minutes.");
                } else {
                    System.out.println("Invalid ticket ID.");
                }
            }
            else {
                System.out.println("That command is not recognised.");
                System.out.println("Commands: advance <minutes>, arrive, depart, quit.");
            }            
            System.out.print(">");
            input = keyboard.next().toLowerCase();
        }            
        System.out.println("Goodbye.");
    }
}