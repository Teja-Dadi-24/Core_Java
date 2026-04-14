package com;

public class Travel {
	Driver driver;
	public boolean isCarDriver(Driver d) {
		if(d.category.equalsIgnoreCase("Car")) {
			System.out.println("He is Car driver");
			return true;
		}
		return false;
	}
     
	public String retrievebyDriverId(Driver[] d,int id) {
		for(int i=0;i<d.length;i++) {
			if(d[i].getId()==id) {
		return "Driver name is "+d[i].getDriverName()+" belonging to the "+d[i].getCategory()+" travelled "+d[i].getTotalDistance()+" KM so far.";
		      }
		
		}
		return "Id is not matched";
	}
	public int retrieveCountOfDriver(Driver[] d,String category) {
		
		int count=0;
		for(int i=0;i<d.length;i++) {
			if(d[i].getCategory().equalsIgnoreCase(category)) {
				count++;
			}
		}
		return count;
	}
	
	public Driver[] retrieveDriver(Driver[] d,String category) {
		int count=0;
		for(int i=0;i<d.length;i++) {
			if(d[i].getCategory().equalsIgnoreCase(category)) {
				count++;
			}
		}
		int index=0;
		Driver result[]=new Driver[count];
		for(int i=0;i<d.length;i++) {
			if(d[i].getCategory().equalsIgnoreCase(category)) {
				result[index++]=d[i];
			}
			
		}
		return result;
		
	}
	public String retrieveMaximumDistanceTravelledDriver(Driver[] d) {
		int max=d[0].getTotalDistance();
		int index=0;
		for(int i=0;i<d.length;i++) {
			if(d[i].getTotalDistance()>max) {
				max=d[i].getTotalDistance();
				index=i;
			}
			
		}
		return "Driver with maximum distance travelled is "+d[index].getDriverName();
	}
	
	

}
