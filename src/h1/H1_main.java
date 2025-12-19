package h1;

import java.util.ArrayList;

public class H1_main {
	public static void main(String[] args) {
	
	}

}

class Patient {
	private String name;
	int prio;
	
	public Patient(String name, int prio) {
		this.name = name;
		this.prio = prio;
	}
}

class PrioListe {
	private ArrayList<Patient> myList = new ArrayList<>();
	private int index;
	
	public void addPatient(Patient p) {
		for (int i = 0; myList.get(i).prio < p.prio; i++) {
			index = i;
		}
		
		myList.add(index, p);
	}
	
	public Patient getNextPatient() {
		Patient p = myList.get(0);
		
		myList.remove(0);
		
		return p;
	}
	
	public int getPosition(Patient p) {
		int i = 0;
		
		while(i < myList.size()) {	
			if (p == myList.get(i)) {
				return i;
			}
			i++;
		}
		
		return -1;
	}
}



