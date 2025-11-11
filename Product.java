

/**
 * @author Hp
 * @version 1.0
 * @created 11-Nov-2025 10:45:36 AM
 */
public class Product {

	protected string productid;
	protected string productname;
	public User m_User;
	public Order m_Order;
	public ShoppingCart m_ShoppingCart;
	public Payment m_Payment;

	public Product(){

	}

	public void finalize() throws Throwable {

	}

	public string getproductid(){
		return "";
	}

	public string getproductname(){
		return "";
	}

	/**
	 * 
	 * @param b
	 */
	public void setproductid(string b){

	}

	/**
	 * 
	 * @param b
	 */
	public void setproductname(string b){

	}

}