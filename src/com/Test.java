package com;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Driver [] driverArr=new Driver[5];
		
		Driver driver1=new Driver(1,"steve","Car",164);
		Driver driver2=new Driver(2,"smith","Auto",200);
		Driver driver3=new Driver(3,"Michael","Lorry",345);
		Driver driver4=new Driver(4,"Clarke","Car",145);
		Driver driver5=new Driver(5,"David","Auto",1644);
		
		driverArr[0]=driver1;
		driverArr[1]=driver2;
		driverArr[2]=driver3;
		driverArr[3]=driver4;
		driverArr[4]=driver5;


		
		
		Travel travel1=new Travel();
		System.out.println(travel1.isCarDriver(driver1));
		System.out.println(travel1.retrievebyDriverId(driverArr, 1));
		Driver autoDrivers[]=travel1.retrieveDriver(driverArr, "Auto");
		for(Driver d:autoDrivers) {
			System.out.println(d);
		}
		System.out.println(travel1.retrieveCountOfDriver(driverArr,"Car"));
	    System.out.println(travel1.retrieveMaximumDistanceTravelledDriver(driverArr));

	}

}
