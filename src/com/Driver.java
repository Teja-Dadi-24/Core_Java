package com;

public class Driver {
	int id;
	String driverName;
	String category;
	int totalDistance;
	Driver(){
		
	}
	public Driver(int id, String driverName, String category, int totalDistance) {
		super();
		this.id = id;
		this.driverName = driverName;
		this.category = category;
		this.totalDistance = totalDistance;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getTotalDistance() {
		return totalDistance;
	}
	public void setTotalDistance(int totalDistance) {
		this.totalDistance = totalDistance;
	}
	@Override
	public String toString() {
		return "Driver [id=" + id + ", driverName=" + driverName + ", category=" + category + ", totalDistance="
				+ totalDistance + "]";
	}
	
	

}
