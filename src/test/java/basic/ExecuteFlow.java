package basic;

public class ExecuteFlow {
	 public static void main(String[] args) throws InterruptedException {

	        DeliveryAddress flow = new DeliveryAddress();

	        flow.start();            // open browser
	        flow.loginUser();        // login
	        flow.addProductToCart(); // add product
	      //  flow.fillBilling();     // billing
	        flow.fillDelivery();	
	        Thread.sleep(3000);
	        flow.driver.quit();
	    }
}
