package application;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AlgorithmsController extends Main implements Initializable {

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		setSelection();
		Quantum.setVisible(false);
	}

@FXML
Button Begin;
@FXML
ComboBox<String> selection;
@FXML
Button Exit;
@FXML
TableView<Process> display;
@FXML
TableColumn<Process, Integer> ID;
@FXML
TableColumn<Process, Integer> delay;
@FXML
TableColumn<Process, String> arrival;
@FXML
TableColumn<Process, String> start;
@FXML
TableColumn<Process, Integer> endtime;
@FXML
TableColumn<Process, Integer> turntime;
@FXML
TableColumn<Process, String> waiting;
@FXML
TextField utilization;
@FXML
TextField wait;
@FXML
TextField throughput;
@FXML
Label notification;
@FXML
TextField Quantum;
public static int time = 0;
static ArrayList<Process> waitingQueue = new ArrayList<Process>();
static ArrayList<Process> terminated = new ArrayList<Process>();
static 	ArrayList<Process> temp = new ArrayList<Process>();
static int cpuTime = 0;
static int WaitTime = 0;

public void schedule()
{
	for(Process p : readyQueue)
	{
		p.CurrentBurstIndex = 0;
		p.endTime = 0;
		p.remainingTime = p.bursts[0];
		p.started = false;
		p.startTime = 0;
		p.status = 1;
		p.turnAroundTime = 0;
		p.waitingTime = 0;
	}
	
	terminated.clear();
	temp.clear();

	time = 0;
	cpuTime = 0;
	WaitTime = 0;
	
	   if(selection.getValue().toString().equals("SRTF")) {
		   
		   utilization.setEditable(true);
		   wait.setEditable(true);
		   throughput.setEditable(true);
		   display.getItems().clear();
		   SRTF();		   
	   }
	   
	   else if(selection.getValue().toString().equals("RR")) {
		   int quantity;
		   utilization.setEditable(true);
		   wait.setEditable(true);
		   throughput.setEditable(true);
		   display.getItems().clear();
		   Collections.sort(readyQueue ,new myroll());
		   
		   if( (Quantum.getText().isEmpty()) || Quantum.getText().contentEquals(Quantum.getPromptText()))
		   {
			   notification.setText("Please enter a time quantum first");
			   return;
		   }
		   if(! Quantum.getText().matches("[0-9]+"))
		   {
			   notification.setText("Time quantum must be a numeric value!");
			   return;
		   }
		   quantity = Integer.parseInt(Quantum.getText());
		   RR(quantity);
	   }
	   Quantum.clear();
	   Quantum.setPromptText("Time Quantum");
}

//--------------------------------------------------------------------------------------------------//
public void SRTF()
{
	
	Process currentlyRunning = null;
	while(!(readyQueue.isEmpty() && waitingQueue.isEmpty())) {
		
	while(!readyQueue.isEmpty())
	{
		currentlyRunning = getMinRemainingTimeProcess(readyQueue);
		
		if(currentlyRunning != null && currentlyRunning.started==false)
		{
			currentlyRunning.startTime = time;
			currentlyRunning.started = true;
		}
		if(currentlyRunning!= null) {
		currentlyRunning.remainingTime --;
		
		if(currentlyRunning.remainingTime == 0)
		{
			int index = getIndex(readyQueue , currentlyRunning);
			currentlyRunning.status = 0;
			currentlyRunning.CurrentBurstIndex++;
			if(currentlyRunning.CurrentBurstIndex > currentlyRunning.bursts.length-1) 
			{
				currentlyRunning.endTime = time+1;
				readyQueue.remove(index);
                currentlyRunning.status = 2;
                currentlyRunning.turnAroundTime = currentlyRunning.endTime - currentlyRunning.ArrivalTime;
                currentlyRunning.waitingTime = currentlyRunning.turnAroundTime - currentlyRunning.BurstTime;
                terminated.add(currentlyRunning);
    			System.out.println("Process " +currentlyRunning.PID+" terminated");
			}
			else 
			{
			currentlyRunning.remainingTime = currentlyRunning.bursts[currentlyRunning.CurrentBurstIndex];
			readyQueue.remove(index);
			waitingQueue.add(currentlyRunning);
			System.out.println("Process " +currentlyRunning.PID+" Moved to waitingQueue");
			}
		}
		}
		time++;
		cpuTime++;
	}
	while( readyQueue.isEmpty() && ! (waitingQueue.isEmpty()))
	{
       currentlyRunning = getMinRemainingTimeProcess(waitingQueue);
		
		
		if(currentlyRunning != null) {
		currentlyRunning.remainingTime --;
		
		if(currentlyRunning.remainingTime == 0)
		{
			int index = getIndex(waitingQueue , currentlyRunning);
			currentlyRunning.status = 1;
			currentlyRunning.CurrentBurstIndex++;
			
			if(currentlyRunning.CurrentBurstIndex > currentlyRunning.bursts.length-1) 
			{
				currentlyRunning.endTime = time+1;
				waitingQueue.remove(index);
                currentlyRunning.status = 2;
                currentlyRunning.turnAroundTime = currentlyRunning.endTime - currentlyRunning.ArrivalTime;
                currentlyRunning.waitingTime = currentlyRunning.turnAroundTime - currentlyRunning.BurstTime;
                terminated.add(currentlyRunning);
    			System.out.println("Process " +currentlyRunning.PID+" terminated");

                
			}
			
			else 
			{
			currentlyRunning.remainingTime = currentlyRunning.bursts[currentlyRunning.CurrentBurstIndex];
			waitingQueue.remove(index);
			temp.add(currentlyRunning);
			System.out.println("Process " +currentlyRunning.PID+" Moved to tempQueue");
			}
		}
		}
	
		if(waitingQueue.isEmpty())
		{
			for(Process p : temp)
			{
				currentlyRunning = p;
	            readyQueue.add(currentlyRunning);
			}
		}
		time++;
		WaitTime++;
	}
	temp.clear();
}
	
	int avgWaitingTime = 0;
	int avgTurnAroundTime = 0;
	for(Process p : terminated)
	{
        p.turnAroundTime = p.endTime - p.ArrivalTime;
        avgTurnAroundTime += p.turnAroundTime;
        p.waitingTime = p.turnAroundTime - p.BurstTime;
        avgWaitingTime += p.waitingTime;
	}
	
	avgTurnAroundTime = avgTurnAroundTime/numberOfprocesses;
	avgWaitingTime = avgWaitingTime/numberOfprocesses;
	ObservableList<Process> NodeData = FXCollections.observableArrayList();

	for(Process p : terminated)
	{
		NodeData.add(p);
	}
	ID.setCellValueFactory(new PropertyValueFactory<>("PID"));
	delay.setCellValueFactory(new PropertyValueFactory<>("Delay"));
	arrival.setCellValueFactory(new PropertyValueFactory<>("ArrivalTime"));
	start.setCellValueFactory(new PropertyValueFactory<>("startTime"));
	endtime.setCellValueFactory(new PropertyValueFactory<>("endTime"));
	turntime.setCellValueFactory(new PropertyValueFactory<>("turnAroundTime"));
	waiting.setCellValueFactory(new PropertyValueFactory<>("waitingTime"));

	display.setItems(NodeData);
	display.refresh();
	
	
	int idle = cpuTime + WaitTime;
	System.out.println(idle);
	double u = (double)cpuTime/idle;
	int ut = (int)(u * 100);
	utilization.setText(String.valueOf(ut)+"%");
	utilization.setEditable(false);
	wait.setText(String.valueOf(avgWaitingTime));
	wait.setEditable(false);
	throughput.setText(String.valueOf(avgTurnAroundTime));
	throughput.setEditable(false);
	
	readyQueue.clear();
	waitingQueue.clear();
	
	for(Process p : terminated)
	{
		Process cc = p;
		readyQueue.add(cc);
	}
	
} 
//--------------------------------------------------------------------------------------------------//

public void RR(int quantum)
{
	Process currentlyRunning = null;
	int index = 0;
	int timeRemains = 0;
	while(! (readyQueue.isEmpty() && waitingQueue.isEmpty()))
	{
		while(!readyQueue.isEmpty())
		{
			currentlyRunning = readyQueue.get(index);
			
			if(currentlyRunning.ArrivalTime > time) {
				index = 0;
				break;
			}
			
			if(currentlyRunning.started == false)
			{
				currentlyRunning.started = true;
				currentlyRunning.startTime = time;
			}
			if(currentlyRunning.remainingTime < quantum)
			{
				timeRemains = currentlyRunning.remainingTime;
				currentlyRunning.remainingTime = 0;
			}
			else {
			currentlyRunning.remainingTime -= quantum;
			timeRemains = quantum;
			}
			
			if(currentlyRunning.remainingTime == 0)
			{
				currentlyRunning.CurrentBurstIndex ++;
				
				if(currentlyRunning.CurrentBurstIndex > currentlyRunning.bursts.length -1)
				{
					currentlyRunning.endTime = time + quantum;
					readyQueue.remove(index);
	                currentlyRunning.status = 2;
	                currentlyRunning.turnAroundTime = currentlyRunning.endTime - currentlyRunning.ArrivalTime;
	                currentlyRunning.waitingTime = currentlyRunning.turnAroundTime - currentlyRunning.BurstTime;
	                terminated.add(currentlyRunning);
	    			System.out.println("Process " +currentlyRunning.PID+" terminated");
	    			index--;
				}
				else 
				{
				currentlyRunning.remainingTime = currentlyRunning.bursts[currentlyRunning.CurrentBurstIndex];
				readyQueue.remove(index);
				waitingQueue.add(currentlyRunning);
				System.out.println("Process " +currentlyRunning.PID+" Moved to waitingQueue");
				index--;
				}
				}
			index ++;
			if(index == readyQueue.size())
				index = 0;
			time+=timeRemains;
			cpuTime +=quantum;
			}
		
		while( readyQueue.isEmpty() && ! (waitingQueue.isEmpty()))
		{
            currentlyRunning = waitingQueue.get(index);
			
			if(currentlyRunning.ArrivalTime > time) {
				index = 0;
				break;
			}
			
			
			if(currentlyRunning.remainingTime < quantum)
			{
				timeRemains = currentlyRunning.remainingTime;
				currentlyRunning.remainingTime = 0;
			}
			else {
			currentlyRunning.remainingTime -= quantum;
			timeRemains = quantum;
			}
			
			if(currentlyRunning.remainingTime == 0)
			{
				currentlyRunning.CurrentBurstIndex ++;
				
				if(currentlyRunning.CurrentBurstIndex > currentlyRunning.bursts.length -1)
				{
					currentlyRunning.endTime = time + quantum;
					waitingQueue.remove(index);
	                currentlyRunning.status = 2;
	                currentlyRunning.turnAroundTime = currentlyRunning.endTime - currentlyRunning.ArrivalTime;
	                currentlyRunning.waitingTime = currentlyRunning.turnAroundTime - currentlyRunning.BurstTime;
	                terminated.add(currentlyRunning);
	    			System.out.println("Process " +currentlyRunning.PID+" terminated");
	    			index--;
				}
				else 
				{
				currentlyRunning.remainingTime = currentlyRunning.bursts[currentlyRunning.CurrentBurstIndex];
				waitingQueue.remove(index);
				temp.add(currentlyRunning);
				System.out.println("Process " +currentlyRunning.PID+" Moved to waitingQueue");
				index--;
				}
				}
			index ++;
			if(index == waitingQueue.size())
				index = 0;
			time+=timeRemains;
			WaitTime+=quantum;
			
			
			if(waitingQueue.isEmpty())
			{
				for(Process p : temp)
				{
					currentlyRunning = p;
		            readyQueue.add(currentlyRunning);
				}
			}
			time++;
			WaitTime++;
		}
		temp.clear();
	    index = 0;
	}
	int avgWaitingTime = 0;
	int avgTurnAroundTime = 0;
	for(Process p : terminated)
	{
        p.turnAroundTime = p.endTime - p.ArrivalTime;
        avgTurnAroundTime += p.turnAroundTime;
        p.waitingTime = p.turnAroundTime - p.BurstTime;
        avgWaitingTime += p.waitingTime;
	}
	avgTurnAroundTime = avgTurnAroundTime/numberOfprocesses;
	avgWaitingTime = avgWaitingTime/numberOfprocesses;
	ObservableList<Process> NodeData = FXCollections.observableArrayList();

	for(Process p : terminated)
	{
		NodeData.add(p);
	}
	ID.setCellValueFactory(new PropertyValueFactory<>("PID"));
	delay.setCellValueFactory(new PropertyValueFactory<>("Delay"));
	arrival.setCellValueFactory(new PropertyValueFactory<>("ArrivalTime"));
	start.setCellValueFactory(new PropertyValueFactory<>("startTime"));
	endtime.setCellValueFactory(new PropertyValueFactory<>("endTime"));
	turntime.setCellValueFactory(new PropertyValueFactory<>("turnAroundTime"));
	waiting.setCellValueFactory(new PropertyValueFactory<>("waitingTime"));

	display.setItems(NodeData);
	display.refresh();
	
	
	int idle = cpuTime + WaitTime;
	System.out.println(idle);
	double u = (double)cpuTime/idle;
	int ut = (int)(u * 100);
	utilization.setText(String.valueOf(ut)+"%");
	utilization.setEditable(false);
	wait.setText(String.valueOf(avgWaitingTime));
	wait.setEditable(false);
	throughput.setText(String.valueOf(avgTurnAroundTime));
	throughput.setEditable(false);
	
	
	for(Process p : terminated)
	{
		Process cc = p;
		readyQueue.add(cc);
	}
	
}
//--------------------------------------------------------------------------------------------------//

public int getIndex(ArrayList<Process> queue , Process p)
{
	int index = 0;
	for(Process pr : queue )
	{
		if(p.PID == pr.PID)
		{
			index = queue.indexOf(pr);
		}
	}
	return index;
}


public Process getMinRemainingTimeProcess(ArrayList<Process> queue)
{
	int min = 121;
	Process leastRemainingTime = null;
	
	for( int i = 0 ; i < queue.size() ; i ++)
	{
		Process p = queue.get(i);
		
		if(p.ArrivalTime <= time && p.remainingTime < min)
		{
			leastRemainingTime = p;
			min = p.remainingTime;
		}
		
	}
	return leastRemainingTime;
}	



public boolean notReady()
{
	for(int i = 0 ; i < readyQueue.size() ; i ++)
	{
		if (readyQueue.get(i).status != 2)
			return true;
	}
	return false;
}


public void setSelection()
{
	ArrayList<String> algorithms = new ArrayList<String>();
    algorithms.add("RR");
    algorithms.add("SRTF");
    
	selection.setItems(FXCollections.observableArrayList(algorithms));
    selection.getSelectionModel().select(1);
}

public void getSelected()
{
	if(selection.getValue().toString().equals("SRTF"))
	{
		Quantum.setVisible(false);
	}
	else if(selection.getValue().toString().equals("RR"))
		Quantum.setVisible(true);
}

public void ends()
{
	Platform.exit();
}
}
class myroll implements Comparator<Process> 
{

	public int compare(Process o1, Process o2) {
		// TODO Auto-generated method stub
		return o1.PID - o2.PID;
	}




}