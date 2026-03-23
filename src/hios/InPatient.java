package hios;

public class InPatient extends Patient{
	private int days;
	private double rate;
	private double medicine;
	
	public InPatient(int pId, String pName, double consFee, int days, double rate, double medicine) {
		super(pId, pName, consFee);
		
		this.days= days;
		this.rate = rate;
		this.medicine = medicine;
	}
	
	public int getDays() {
		return days;
	}
	public double getRate() {
		return rate;
	}
	public double getMedicine() {
		return medicine;
	}
	
	@Override
	public double payDetails() {
		return getConsFee() + (days * rate) + medicine;
	}
}
