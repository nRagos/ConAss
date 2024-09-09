//M. M. Kuttel 2024 mkuttel@gmail.com
//Class to represent a swim team - which has four swimmers
package medleySimulation;

import medleySimulation.Swimmer.SwimStroke;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class SwimTeam extends Thread {
	
	public static StadiumGrid stadium; //shared
	public static final SwimStroke [] strok={SwimStroke.Backstroke, SwimStroke.Breaststroke, SwimStroke.Butterfly, SwimStroke.Freestyle};
	public static AtomicInteger currentStroke= new AtomicInteger(0);
	public static CyclicBarrier[] barriers={new CyclicBarrier(10), new CyclicBarrier(10),new CyclicBarrier(10), new CyclicBarrier(10)};//testing
	 CountDownLatch[] latches;
	CyclicBarrier barr;
	public static CountDownLatch latch= new CountDownLatch(4);
	public static CyclicBarrier bar= new CyclicBarrier(10);

	private Swimmer [] swimmers;
	private int teamNo; //team number 

	
	public static final int sizeOfTeam=4;
	
	SwimTeam( int ID, FinishCounter finish,PeopleLocation [] locArr, CountDownLatch [] lat) {
		this.teamNo=ID;
		this.barr=barr;
		latches=lat;
		swimmers= new Swimmer[sizeOfTeam];
	    SwimStroke[] strokes = SwimStroke.values();  // Get all enum constants
		stadium.returnStartingBlock(ID);

		for(int i=teamNo*sizeOfTeam,s=0;i<((teamNo+1)*sizeOfTeam); i++,s++) { //initialise swimmers in team
			locArr[i]= new PeopleLocation(i,strokes[s].getColour());
	      	int speed=(int)(Math.random() * (3)+30); //range of speeds 
			swimmers[s] = new Swimmer(i,teamNo,locArr[i],finish,speed,strokes[s],this); //hardcoded speed for now
		}
	}

	public void incStroke(){ //testing new
		currentStroke.incrementAndGet();
	}
	public Swimmer[] getSwimmers(){
		return swimmers;
	}

	public void speedUp(){
		IntStream.range(0,4).parallel().forEach(i ->{
			swimmers[i].speedUp();
		});
	}

	public void run() {
		try {
			for(int s=0;s<sizeOfTeam; s++) { //start swimmer threads
//			switch (swimmers[s].getSwimStroke()){
//				case Backstroke:
//					latches[0].countDown();
//					break;
//				case Breaststroke:
//					latches[1].countDown();
//					break;
//				case Butterfly:
//					latches[2].countDown();
//					break;
//				case Freestyle:
//					latches[3].countDown();
//					break;
//			}
				swimmers[s].start();

			}

			for(int s=0;s<sizeOfTeam; s++) swimmers[s].join();			//don't really need to do this;

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
	

