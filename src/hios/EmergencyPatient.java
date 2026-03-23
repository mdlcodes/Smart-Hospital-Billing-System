package hios;

public class EmergencyPatient extends Patient{
	private double emergencyFee;
	private double medicine;
	
	public EmergencyPatient(int pId, String name, double consFee, double emergencyFee, double medicine) {
		super(pId, name, consFee);
		this.emergencyFee = emergencyFee;
		this.medicine = medicine;
	}
	
	public double getEmergencyFee() {
		return emergencyFee;
	}
	public double getMedicine() {
		return medicine;
	}
	
	@Override
	public double payDetails() {
		return getConsFee() + emergencyFee + medicine;
	}
}
