package CrmSystem;

import java.util.List;

public class Crm {

	private String crmId;
	private String organization;
	private List<Contact> contacts;
    private List<Opportunities> opportunities;
	 
	public Crm() {
		// TODO Auto-generated constructor stub
	}

	public String getCrmId() {
		return crmId;
	}

	public String getOrganization() {
		return organization;
	}

	public void setCrmId(String crmId) {
		this.crmId = crmId;
	}

	public void setOrganization(String organization) {
		this.organization = organization;
	}

	public List<Contact> getContacts() {
		return contacts;
	}

	public void setContacts(List<Contact> contacts) {
		this.contacts = contacts;
	}

	public List<Opportunities> getOpportunities() {
		return opportunities;
	}

	public void setOpportunities(List<Opportunities> opportunities) {
		this.opportunities = opportunities;
	}
	
	

}
