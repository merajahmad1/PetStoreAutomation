package api.payload;

public class Order {
	
	
	int id;
	int petID;
	int quantity;
	String shipDate = "2026-07-15T20:20:01.597Z";
	String status = "approved";
	boolean complete = true;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPetID() {
		return petID;
	}
	public void setPetID(int petID) {
		this.petID = petID;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getShipDate() {
		return shipDate;
	}
	public void setShipDate(String shipDate) {
		this.shipDate = shipDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isComplete() {
		return complete;
	}
	public void setComplete(boolean complete) {
		this.complete = complete;
	}
	@Override
	public String toString() {
		return "Order [id=" + id + ", petID=" + petID + ", quantity=" + quantity + ", shipDate=" + shipDate
				+ ", status=" + status + ", complete=" + complete + "]";
	}
	
	
	
	
	
}
