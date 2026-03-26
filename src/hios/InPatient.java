package hios;

public class InPatient extends Patient{
	private int days;
	private double rate;
	
	public InPatient(int pId, String pName, double consFee, int days, double rate, double medicine) {
		super(pId, pName, consFee, medicine);
		this.days= days;
		this.rate = rate;
	}
	
	public void setDays(int days) {
		this.days = days;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	
	public int getDays() {
		return days;
	}
	public double getRate() {
		return rate;
	}
	
	
	
	@Override
	public double payDetails() {
		return getConsFee() + (days * rate) + getMedicine();
	}
}
