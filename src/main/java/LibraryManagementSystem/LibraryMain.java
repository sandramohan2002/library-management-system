package LibraryManagementSystem;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class LibraryMain {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		boolean exit=false;
		while(!exit) {
			System.out.println("\n=========================");
			System.out.println("  LIBRARY MANAGEMENT SYSTEM     ");
			System.out.println("\n=========================");
			System.out.println("1. ADD NEW BOOK");
			System.out.println("2. FIND BOOK BY ITS ID");
			System.out.println("3. UPDATE BOOK DETAILS");
			System.out.println("4. DELETE BOOK DETAILS");
			System.out.println("5. BORROW DATE OF BOOK");
			System.out.println("6. RETURN DATE OF BOOK");
			System.out.println("7. EXIT");
			System.out.println("\n=========================");
			System.out.println("Enter Your Choice (1-7): ");
			
			int choice=sc.nextInt();
			switch(choice) {
			
			//CASE 1: ADDING NEW BOOK
			case 1: System.out.println("/n===== ADD NEW BOOK =====");
			
					BookDetails b=new BookDetails();
					
					System.out.println("Enter Book ID: ");
					b.setBookid(sc.nextInt());
					sc.nextLine();
					
					System.out.println("Enter Book Name: ");
					b.setBookname(sc.nextLine());
					
					System.out.println("Enter Author Name: ");
					b.setAuthorname(sc.nextLine());
					
					System.out.println("Enter Price: ");
					b.setPrice(sc.nextDouble());
					sc.nextLine();
					
					System.out.println("Enter Quantity: ");
					b.setQuantity(sc.nextInt());	
					sc.nextLine();
					
					System.out.println("Enter Borrow Date (DD-MM-YYYY):");
					b.setBorrow_date(sc.nextLine());
					
					System.out.println("Enter Return Date (DD-MM-YYYY):");
					b.setReturn_date(sc.nextLine());
					
					et.begin();
					em.persist(b);
					et.commit();
					
					
			
			
	
			}
			




		}
		// Close resources
        em.close();
        emf.close();
        sc.close();
		

	}

}
