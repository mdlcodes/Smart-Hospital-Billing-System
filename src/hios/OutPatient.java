package hios;

public class OutPatient extends Patient{
	private double labFee;
	private double medicine;
	
	public OutPatient(int pId, String pName, double consFee, double labFee, double medicine) {
		super(pId, pName, consFee);
	}
	
	public double getLabFee() {
		return labFee;
	}
	public double getMedicine() {
		return medicine;
	}
	
	@Override
	public double payDetails() {
		return getConsFee() + labFee + medicine;
	}
}
