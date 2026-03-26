package hios;

public class Patient {
	private int pId;
	private String pName;
	private double consFee;
	private double medicine;
	
	public Patient(int pId, String pName, double consFee, double medicine) {
		this.pId = pId;
		this.pName = pName;
		this.consFee = consFee;
		this.medicine = medicine;
	}
	
	public void setName(String pName) {
		this.pName = pName;
	}
	
	public void setConsF(double consFee) {
		this.consFee = consFee;
	}
	
	public void setId(int id) {
		this.pId = pId;
	}
	
	public void setMedicine(double medicine) {
		this.medicine = medicine;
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
	public double getMedicine() {
		return medicine;
	}
	
	public double payDetails() {
		return consFee;
	}
}
