package myProject;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Queue_App {
    public static void main(String[] args) {
    	// Create 2 Queues
    	Queue<String> line = new LinkedList<>();
    	Queue<String> line2 = new LinkedList<>();
    	
    	// Create a random generator
    	Random randomGenerator = new Random();
    	
    	// Create variables
    	char let = 'A';
    	int time = 0;
    	int rn;
    	String person = "" + let + let + let;
    	
    	// Add to the queues
    	line.add(person);
    	line2.add(person);
    	
    	// Create while loop that goes for 40 minutes
    	while (time < 40)
    	{	
    		int random = randomGenerator.nextInt(2);
    		
    		rn = (int)(Math.random() * 6);
    		
    		// randomize the queue
    		if (random == 0) {
    			System.out.println("Queue 1: ");
        		if ((rn == 1) || (rn == 2)) {let++; person = "" + let + let + let; line.add(person);}
        		if ((rn == 3) || (rn == 4) || (rn == 5)) {line.poll();}
        		System.out.println("Time " + time + " : "  + line);
        		time ++;
    		} else if (random == 1) {
    			System.out.println("Queue 2: ");
        		if ((rn == 1) || (rn == 2)) {let++; person = "" + let + let + let; line2.add(person);}
        		if ((rn == 3) || (rn == 4) || (rn == 5)) {line2.poll();}
        		System.out.println("Time " + time + " : "  + line2);
        		time ++;
    		}
    		
    	}

    }
}
