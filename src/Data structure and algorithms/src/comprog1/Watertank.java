package comprog1;

public class Watertank {

	
	
	
	double currwatertanklevel;
	double capacity;
	double itisempty;
	double itisfull;
	double addwater;
	double removewater;
	double draiwater;
	double terminatetheprogram;
	double drawtank;
	 
	
	
	

	public void Watertank(double capacity) {
		this.capacity = capacity;
	}
	
	public double getcurrwatertanklevel() {
		return currwatertanklevel;	
	}
	
	public double getcapacity() {
		return capacity;
		
	}
	
	public String toString() {
		return "a water tank with capacity of" +  1000  + "gallons was created.";

		
	}
	
	
	public boolean itisEmpty(int b) {
		if(this.getcurrwatertanklevel()== 0.0 - 100) {
			   
		   
			return true;
		}else return false;
		
		
	}
	public boolean itisfull(int a) {
		if(this.getcapacity() == 0.0 + 100) {
			if(YesorNo(a)) {
				
			} 
			return false;
		}else return true;
		
		
		
		
		
	}public boolean YesorNo(int a) {
		 
		return false;
		
	}

	public double  addwater() {
		if(this.addwater() > + 0.0){
			
		}
		return capacity +  1000;
		
	
		
		
		
		
		
		
		
		
		
		
	}

	private void drawtank() {
		 
		
	}
	
	
}
