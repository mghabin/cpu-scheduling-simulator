package application;

public class Process {
	
    int PID;
    int Delay;
    int ArrivalTime = 0;
    int startTime = 0;
    int endTime = 0;
    int turnAroundTime = 0;
    int waitingTime = 0;
	int remainingTime = 0;
    int status = 1;
	int [] bursts  = new int [20];
    int CurrentBurstIndex = 0;
    int BurstTime;
    boolean started = false;
    int totalTime = 0;
	int startWaitTime = 0;
    
	
	
	public int getStartWaitTime() {
		return startWaitTime;
	}

	public void setStartWaitTime(int startWaitTime) {
		this.startWaitTime = startWaitTime;
	}

	public int getBurstTime() {
		return BurstTime;
	}

	public void setBurstTime(int BurstTime) {
		this.BurstTime = BurstTime;
	}

	public boolean isStarted() {
		return started;
	}

	public void setStarted(boolean started) {
		this.started = started;
	}

	public int getTotalTime() {
		return totalTime;
	}

	public void setTotalTime(int totalTime) {
		this.totalTime = totalTime;
	}

	public int getCurrentBurstIndex() {
		return CurrentBurstIndex;
	}

	public void setCurrentBurstIndex(int currentBurstIndex) {
		CurrentBurstIndex = currentBurstIndex;
	}

	public int getArrivalTime() {
		return ArrivalTime;
	}

	public void setArrivalTime(int arrivalTime) {
		ArrivalTime = arrivalTime;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Process(int pID, int delay, int[] bursts) {
		super();
		PID = pID;
		Delay = delay;
		this.bursts = bursts;
	}
	
	public int getPID() {
		return PID;
	}
	
	public void setPID(int pID) {
		PID = pID;
	}
	
	public int getDelay() {
		return Delay;
	}
	
	public void setDelay(int delay) {
		Delay = delay;
	}
	
	public int[] getBursts() {
		return bursts;
	}
	
	public void setBursts(int[] bursts) {
		this.bursts = bursts;
	}
	
	public int getRemainingTime() {
		return remainingTime;
	}
	
	public void setRemainingTime(int remainingTime) {
		this.remainingTime = remainingTime;
	}
	
	public int getStartTime() {
		return startTime;
	}
	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}
	
	public int getEndTime() {
		return endTime;
	}
	
	public void setEndTime(int endTime) {
		this.endTime = endTime;
	}
	
	public int getWaitingTime() {
		return waitingTime;
	}
	
	public void setWaitingTime(int waitingTime) {
		this.waitingTime = waitingTime;
	}
	
	public int getTurnAroundTime() {
		return turnAroundTime;
	}
	
	public void setTurnAroundTime(int turnAroundTime) {
		this.turnAroundTime = turnAroundTime;
	}
    
    
}
