package DessertShop;

import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;
import DessertShop.Payable.PayType;


public class DessertShop {
	
	public static void main(String[] args) {

		Order order = new Order();
		Scanner in = new Scanner(System.in);
		String choice;
		DessertItem orderItem;
		
		
	
		boolean closed = false;
		while (!closed) {
			order = new Order();
			boolean done = false;
			while (!done) {
				System.out.println("\n1: Candy");
				System.out.println("2: Cookie");
				System.out.println("3: Ice Cream");
				System.out.println("4: Sunday");
				System.out.println("5: Admin Module");

				System.out.print("\nWhat would you like to add to the order? (1-5, Enter for done): ");
				choice = in.nextLine();

				if (choice.equals("")) {
					done = true;
				} else {
					switch (choice) {
					case "1":
						orderItem = userPromptCandy();
						order.addItem(orderItem);
						System.out.printf("%n%s has been added to your order.%n", orderItem.getName());
						break;
					case "2":
						orderItem = userPromptCookie();
						order.addItem(orderItem);
						System.out.printf("%n%s has been added to your order.%n", orderItem.getName());
						break;
					case "3":
						orderItem = userPromptIceCream();
						order.addItem(orderItem);
						System.out.printf("%n%s has been added to your order.%n", orderItem.getName());
						break;
					case "4":
						orderItem = userPromptSundae();
						order.addItem(orderItem);
						System.out.printf("%n%s has been added to your order.%n", orderItem.getName());
						break;
					case "5":
						orderItem = userPromptAdminmodule();

						break;
					
					
					default:
						System.out.println("Invalid response:  Please enter a choice from the menu (1-4)");
						break;

					}// end of switch (choice)

				} // end of if (choice.equals(""))

			} // end of while (!done)

			System.out.println("\n");
			
			
			Candy candy1 = new Candy("Candy Corn", 1.5, .25);
			Candy candy2 = new Candy("Gummy Bears", .25, .35);
			order.addItem(candy1);
			order.addItem(candy2);

			Cookie cookie1 = new Cookie("Chocolate Chip", 6, 3.99);
			order.addItem(cookie1);

			IceCream iceCream1 = new IceCream("Pistachio Ice Cream", 2, .79);
			order.addItem(iceCream1);

			Sundae sundae1 = new Sundae("Vanilla Sundae", 3, .69, "Hot Fudge", 1.29);
			order.addItem(sundae1);

			Cookie cookie2 = new Cookie("Oatmeal Raisin", 2, 3.45);
			order.addItem(cookie2);
			
			
			
						
			System.out.print("Enter the customer name: ");
			Scanner cn = new Scanner(System.in);
			String Customerinput = cn.nextLine();
			
			if (customerDB.containsKey(Customerinput)) {
				customerDB.get(Customerinput).addToHistory(order);
				
			}
			else {
				Customer customer1 = new Customer(Customerinput);
				customerDB.put(Customerinput, customer1);
				customerDB.get(Customerinput).addToHistory(order);
				
			}

			
			
			
			
			
			
			
			
			
						
			
			boolean valid = false;
			while (!valid) {
				System.out.print("What form of payment will be used? (CASH, CARD, PHONE): ");
				String paymentMethond = in.nextLine();
				for (PayType s : PayType.values()) {
					if (paymentMethond.equalsIgnoreCase(s.name())) {
						valid = true;
						order.setPayType(s);

					}
				}

				if (!valid) {
					System.out.println("That's not a valid form of payment.");
				}
			}
			

			Collections.sort(order.getOrderList());
			System.out.println(order.toString());
			
			
			
			System.out.println("\n----------------------------------------------------------------------------");
			System.out.print("Customer Name: " + customerDB.get(Customerinput).getCustName() + "            ");
			System.out.print("Customer ID: " + customerDB.get(Customerinput).getCustID() + "               ");
			System.out.print("Total Orders: " + customerDB.get(Customerinput).getOrderHistroty().size());
			System.out.println("\nHit enter to start new order");
			
			
			
			
			
			
			
			
			
			
		}
//		for(DessertItem d : order.getOrderList()) {
//			System.out.println(d);
//		}

//		for(DessertItem d : order.getOrderList()) {
//			System.out.printf("%-15s:      $%-8.2f[Tax: $%.2f]\n", d.getName(), d.calculateCost(),d.calculateTax());
//			
//		}

//		System.out.println("--------------------------------------------------");
//		System.out.println("-");

//		System.out.println("Total number of items in order: " + order.orderSize());
//		System.out.printf("Order Subtotals: $%.2f [Tax: $%.2f]\n\n" , order.orderCost(),order.orderTax());
//		System.out.printf("Order Total: $%.2f\n" , (order.orderCost()+ order.orderTax()));

//		System.out.println("--------------------------------------------------");
//		System.out.println("-");
		
		
		
		
		
		
		
		

	}
	
	
	
	private static HashMap<String, Customer> customerDB = new HashMap<String, Customer>();
	

	private static DessertItem userPromptIceCream() {
		Scanner in = new Scanner(System.in);

		System.out.print("Enter the type of Ice Cream used ");
		String IceCreamUsed = in.nextLine();

		System.out.print("Enter the number of scoops: ");
		int scoopCount = 0;

		while (true) {
			String scoopCountStr = in.nextLine();
			try {
				scoopCount = Integer.parseInt(scoopCountStr);
				break;
			} catch (NumberFormatException sc) {
				System.out.println("Enter the number of scoops: ");
			}
		}

		System.out.print("Enter the price per scoop: ");
		double pricePerScoop = 0;

		while (true) {
			String pricePerScoopStr = in.nextLine();
			try {
				pricePerScoop = Double.parseDouble(pricePerScoopStr);
				break;
			} catch (NumberFormatException pps) {
				System.out.print("Enter the price per scoop: ");
			}
		}

		return new IceCream(IceCreamUsed, scoopCount, pricePerScoop);

	}

	private static DessertItem userPromptSundae() {
		Scanner in = new Scanner(System.in);

		System.out.print("Enter the type of Ice Cream: ");
		String IceCream = in.nextLine();

		System.out.print("Enter the number of scoops: ");
		int scoopCount = 0;

		while (true) {
			String scoopCountStr = in.nextLine();
			try {
				scoopCount = Integer.parseInt(scoopCountStr);
				break;
			} catch (NumberFormatException sc) {
				System.out.print("Enter the number of scoops: ");
			}
		}

		System.out.print("Enter the price per scoop: ");
		double pricePerScoop = 0;

		while (true) {
			String pricePerScoopStr = in.nextLine();
			try {
				pricePerScoop = Double.parseDouble(pricePerScoopStr);
				break;
			} catch (NumberFormatException pps) {
				System.out.print("Enter the price per scoop: ");
			}
		}

		System.out.print("Enter the kind of topping used: ");
		String toppingName = in.nextLine();

		System.out.print("Enter the price for the topping: ");
		double pricePerTopping = 0;

		while (true) {
			String pricePerToppingStr = in.nextLine();
			try {
				pricePerTopping = Double.parseDouble(pricePerToppingStr);
				break;
			} catch (NumberFormatException ppt) {
				System.out.print("Enter the price for the topping: ");
			}
		}
		return new Sundae(IceCream, scoopCount, pricePerScoop, toppingName, pricePerTopping);
	}

	private static DessertItem userPromptCandy() {
		Scanner in = new Scanner(System.in);

		System.out.print("Enter the type of Candy: ");
		String Candy = in.nextLine();

		System.out.print("Enter the candy weight: ");
		double candyWeight = 0;

		while (true) {
			String candyWeightStr = in.nextLine();
			try {
				candyWeight = Double.parseDouble(candyWeightStr);
				break;
			} catch (NumberFormatException cw) {
				System.out.print("Enter the candy weight: ");
			}
		}

		System.out.print("Enter the price per pound: ");
		double pricePerPound = 0;

		while (true) {
			String pricePerPoundStr = in.nextLine();
			try {
				pricePerPound = Double.parseDouble(pricePerPoundStr);
				break;
			} catch (NumberFormatException pps) {
				System.out.print("Enter the price per scoop: ");
			}
		}

		return new Candy(Candy, candyWeight, pricePerPound);
	}

	private static DessertItem userPromptCookie() {
		Scanner in = new Scanner(System.in);

		System.out.print("Enter the type of cookie: ");
		String Cookie = in.nextLine();

		System.out.print("Enter the quantity purchased: ");
		int cookieQty = 0;

		while (true) {
			String cookieQtyStr = in.nextLine();
			try {
				cookieQty = Integer.parseInt(cookieQtyStr);
				break;
			} catch (NumberFormatException s) {
				System.out.print("Enter the quantity purchased: ");
			}
		}

		System.out.print("Enter the price per dozen: ");
		double pricePerDozen = 0;

		while (true) {
			String pricePerDozenStr = in.nextLine();
			try {
				pricePerDozen = Double.parseDouble(pricePerDozenStr);
				break;
			} catch (NumberFormatException pps) {
				System.out.print("Enter the price per dozen: ");
			}
		}

		return new Cookie(Cookie, cookieQty, pricePerDozen);
	}
	
	
	
	private static DessertItem userPromptAdminmodule() {
		
		String choice2;
		Scanner inn = new Scanner(System.in);
		boolean donen = false;
			while (!donen) {
				System.out.println("\n1: Shop Customer List");
				System.out.println("2: Customer Order History");
				System.out.println("3: Best Customer");
				System.out.println("4: Exit Admin Module");
				System.out.print("\nWhat would you like to do? (1-4, Enter for done): ");
				choice2 = inn.nextLine();
				
				
				

				if (choice2.equals("")) {
					donen = true;
				} else {
					switch (choice2) {
					case "1":
						for(String CustName : customerDB.keySet()) {					        
							System.out.println(CustName + "\t\tID:" + customerDB.get(CustName).getCustID());
					
						}
						break;
						
					case "2":
						Scanner in = new Scanner(System.in);
						System.out.print("Enter customer name: ");
						String CustName1 = in.nextLine();
						
						if (customerDB.containsKey(CustName1)) {
				            Customer customer = customerDB.get(CustName1);
				            System.out.print("\nCustomer Name: "+ CustName1 + "            ");
				            System.out.println("Customer ID: "+ customerDB.get(CustName1).getCustID());
				            System.out.println("-----------------------------------------");
				            for (Order order : customer.getOrderHistroty()) {
				            	System.out.println();
				            	System.out.println("Order" + (customer.getOrderHistroty().indexOf(order)+1));
				            	
				                System.out.println(order);
				                
				            }
				          
				        } else {
				            System.out.println("Customer not found.");
				        }
						break;
						
					case "3":
						String bestCustomer = "";
				        int maxOrders = 0;

				        for (String CustName : customerDB.keySet()) {
				            int numOrders = customerDB.get(CustName).getOrderHistroty().size();
				            if (numOrders > maxOrders) {
				                maxOrders = numOrders;
				                bestCustomer = CustName;
				            }
				        }
				        System.out.println("---------------------");
				        System.out.println("The Dessert Shop's most valued customer is: " + bestCustomer);
				        System.out.println("---------------------");
						break;
					case "4":
						donen = true;
						break;
					
					
					default:
						System.out.println("Invalid response:  Please enter a choice from the menu (1-4)");
						break;

					}
					
					
					

				} // end of if (choice.equals(""))

			}
			return null;	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}


