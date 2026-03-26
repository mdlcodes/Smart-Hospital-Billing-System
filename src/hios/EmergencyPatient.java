package hios;

public class EmergencyPatient extends Patient{
	private double emergencyFee;
	
	public EmergencyPatient(int pId, String name, double consFee, double emergencyFee, double medicine) {
		super(pId, name, consFee, medicine);
		this.emergencyFee = emergencyFee;
	}
	public void setEmergencyFee(double emergencyFee) {
		this.emergencyFee = emergencyFee;
	}
	public double getEmergencyFee() {
		return emergencyFee;
	}
	
	@Override
	public double payDetails() {
		return getConsFee() + emergencyFee + getMedicine();
	}
}
