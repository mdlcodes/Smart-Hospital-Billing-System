package hios;

public class Patient {
	private int pId;
	private String pName;
	private double consFee;
	
	public Patient(int pId, String pName, double consFee) {
		this.pId = pId;
		this.pName = pName;
		this.consFee = consFee;
	}
	
	public int getId() {
		return pId;
	}
	
	public String getName() {
		return pName;
	}
	
	public double getConsFee() {
		return consFee;
	}
	
	public double payDetails() {
		return consFee;
	}
}
