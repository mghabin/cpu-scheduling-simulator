package application;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

public class IntroController extends Main implements Initializable {

@FXML
Button submit;
@FXML
TextField FileName;
@FXML
Label notify;
@FXML
AnchorPane rootPane;
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub

	}
	public void GenerateInputFile() throws IOException
	{
		if(FileName.getText().isEmpty()) {
			notify.setText("Please write the file name first!");
		    return;	
		}
		boolean exist = false;
	        String fileName= FileName.getText();
	        fileName = fileName + ".txt";
	        File file = new File(fileName);
	        

		
	        try {
	        	file.createNewFile();
	        }
	        catch (IOException ex)
	        {
	        	System.out.println(ex);
	        }
	    
		Random random = new Random();
		
		int processes = random.nextInt((100 - 20) +1 ) + 20;
		numberOfprocesses = processes;
		
		FileWriter out = new FileWriter(file);
		for(int i = 1; i < processes+1; i++)
		{
			int Delay;
			if ( i == 1)
				Delay = 0;
			else
			{
				Delay = random.nextInt((4 - 0) +1 ) + 0;
			}
			
			
			out.write(Delay +" "+i+" ");
			
			int bursts = random.nextInt((20 - 5) + 1 ) + 5;
			
			int [] B = new int [bursts];
			
			for(int j = 0 ; j < bursts ; j ++)
			{
				B[j] = random.nextInt((120 - 2) + 1) + 2;
				out.write(B[j]+" ");
			}
			out.write("\n");
			Process p = new Process(i , Delay , B);
			
			for(int k = 0 ; k < p.bursts.length ; k++)
			{
				p.BurstTime+= p.bursts[k];
			}
			if(i==1)
				p.setArrivalTime(0);
			else
				p.setArrivalTime(readyQueue.get(readyQueue.size()-1).getArrivalTime()+p.getDelay());
			
			p.remainingTime = p.bursts[0];
			readyQueue.add(p);
			
		}
		out.close();
	    
		LoadScene();
	}
	public void LoadScene() {
    	Stage primaryStage=new Stage();
    			try {
    				AnchorPane root = (AnchorPane)FXMLLoader.load(getClass().getResource("Algorithms.fxml"));
    				Scene scene = new Scene(root,896,595);
    				scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
    				primaryStage.setResizable(false);
    				primaryStage.setScene(scene);
    				primaryStage.show();
    			} catch (IOException e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    		}
	
}
