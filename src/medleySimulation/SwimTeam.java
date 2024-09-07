//M. M. Kuttel 2024 mkuttel@gmail.com
//Class to represent a swim team - which has four swimmers
package medleySimulation;

import medleySimulation.Swimmer.SwimStroke;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;

public class SwimTeam extends Thread {
	
	public static StadiumGrid stadium; //shared
	public static final SwimStroke [] strok={SwimStroke.Backstroke, SwimStroke.Breaststroke, SwimStroke.Butterfly, SwimStroke.Freestyle};
	public static AtomicInteger currentStroke= new AtomicInteger(0);
	public static CyclicBarrier[] barriers={new CyclicBarrier(10), new CyclicBarrier(10),new CyclicBarrier(10), new CyclicBarrier(10)};//testing
	public static CountDownLatch[] latches= {new CountDownLatch(10), new CountDownLatch(10),new CountDownLatch(10),new CountDownLatch(10)};
	public static CountDownLatch latch= new CountDownLatch(4);

	private Swimmer [] swimmers;
	private int teamNo; //team number 

	
	public static final int sizeOfTeam=4;
	
	SwimTeam( int ID, FinishCounter finish,PeopleLocation [] locArr ) {
		this.teamNo=ID;
		
		swimmers= new Swimmer[sizeOfTeam];
	    SwimStroke[] strokes = SwimStroke.values();  // Get all enum constants
		stadium.returnStartingBlock(ID);

		for(int i=teamNo*sizeOfTeam,s=0;i<((teamNo+1)*sizeOfTeam); i++,s++) { //initialise swimmers in team
			locArr[i]= new PeopleLocation(i,strokes[s].getColour());
	      	int speed=(int)(Math.random() * (3)+30); //range of speeds 
			swimmers[s] = new Swimmer(i,teamNo,locArr[i],finish,speed,strokes[s]); //hardcoded speed for now
		}
	}

	public void incStroke(){
		currentStroke.incrementAndGet();
	}
	
	
	public void run() {
        for (int i = 0; i < 4; i++) { // Iterate over each stroke
			for (int s = 0; s < sizeOfTeam; s++) { // Iterate over all swimmers

				if (swimmers[s].getSwimStroke() == strok[currentStroke.get()]) { // Match swimmer to current stroke
					// All swimmers of this stroke type wait at the barrier before starting
					try {
						barriers[currentStroke.get()].await();
						swimmers[s].start();
					} catch (Exception e) {
						e.printStackTrace();
					}

				}
			}
			incStroke();
		}
    }
}
	

