package Oops;

public abstract class Endowment {
	protected String endowmentId;
	protected String holderName;
	protected String endomentType;
	protected String registrationDate;
	
	public String getEndowmentId() {
		return endowmentId;
	}
	public void setEndowmentId(String endowmentId) {
		this.endowmentId = endowmentId;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public String getEndomentType() {
		return endomentType;
	}
	public void setEndomentType(String endomentType) {
		this.endomentType = endomentType;
	}
	public String getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}
	
	public Endowment(String endowmentId, String holderName, String endomentType, String registrationDate) {
		super();
		this.endowmentId = endowmentId;
		this.holderName = holderName;
		this.endomentType = endomentType;
		this.registrationDate = registrationDate;
	}
	public abstract double calculateEndowment() ;
}
	
	
