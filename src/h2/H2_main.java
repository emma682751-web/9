package h2;

import java.util.ArrayList;

public class H2_main {
	public static void main(String[] args) {
		
	}

}

class Passenger {
	String name;
	int planned, visited;
	boolean ticket;
	
	Passenger(String name, int planned, boolean ticket) {
		this.name = name;
		this.planned = planned;
		this.ticket = ticket;
		this.visited = 0;
	}
}

class Bus {
	private ArrayList<Passenger> passengers;
	
	Bus() {
		this.passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(passengers.size(), p);
	}
	
	private void exitBus() {
		int i = 0;
		
		while (i < passengers.size()) {
			if (passengers.get(i).visited == passengers.get(i).planned) {
				passengers.remove(i);
			} else {
				i++;
			}
		}
		
	}
	
	public void nextStop(Passenger[] boarding) {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).visited++;
		}
		
		exitBus();
		
		for (int i = 0; i < boarding.length; i++) {
		    passengers.add(boarding[i]);
		}
	}
	
	public void nextStop() {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).visited++;
		}
		
		exitBus();
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> removed = new ArrayList<>();
	    int i = 0;

	    while (i < passengers.size()) {
	        if (!passengers.get(i).ticket) {
	            removed.add(passengers.get(i));
	            passengers.remove(i);
	        } else {
	            i++;
	        }
	    }

	    return removed;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		int i = 0;

	    while (i < passengers.size()) {
	        boolean umsteigen = false;

	        for (int j = 0; j < passengerNames.length; j++) {
	            if (passengers.get(i).name.equals(passengerNames[j])) {
	                umsteigen = true;
	            }
	        }
	        
	        if (umsteigen) {
	            Passenger p = passengers.remove(i);
	            otherBus.enterBus(p);
	        } else {
	            i++;
	        }
	    }
	}

}
		

