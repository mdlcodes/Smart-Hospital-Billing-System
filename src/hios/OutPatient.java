package hios;

public class OutPatient extends Patient{
	private double labFee;
	private double medicine;
	
	public OutPatient(int pId, String pName, double consFee, double labFee, double medicine) {
		super(pId, pName, consFee, medicine);
	}
	public void setLabFee(double LabFee) {
		this.labFee = labFee;
	}
	public double getLabFee() {
		return labFee;
	}
	
	
	@Override
	public double payDetails() {
		return getConsFee() + labFee + getMedicine();
	}
}
