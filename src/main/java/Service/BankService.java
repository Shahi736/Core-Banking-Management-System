package Service;
import DAO.CustomerDAO;
import Entity.Customer;

import java.util.List;
public class  BankService {
    private CustomerDAO customerDAO = new CustomerDAO();

    //Create Customer
    public void createCustomer(String name, String email, String phone, String address) {
        if (customerDAO.existsByEmail(email)) {
            System.out.println("Customer already have email");
            return;
        }
        Customer customer = new Customer(name, email, phone, address);
        customerDAO.save(customer);
        System.out.println("Customer Registered Successfully");
    }

    //Read customer by ID
    public Customer getCustomer(Long id) {
        Customer customer = customerDAO.findById(id);
        if (customer == null) {
            System.out.println("Customer not found");
            return null;
        }
        return customer;
    }


    //View all Cutomer
    public void viewAllCustomers()
    {
        List<Customer>customers=customerDAO.findAll(0,10000000);
        if(customers.isEmpty())
        {
            System.out.println("NO customer found");
            return;
        }
        for(Customer customer:customers)
        {
            System.out.println(customer);
        }
    }
    public void updateEmail(Long id, String email) {

    if (!customerDAO.existsById(id)) {
        System.out.println("Customer Not Found.");
        return;
    }

    if (customerDAO.existsByEmail(email)) {
        System.out.println("Email Already Exists.");
        return;
    }

    customerDAO.updateEmail(id, email);

    System.out.println("Email Updated Successfully.");
}

    // UPDATE CUSTOMER PHONE

    public void updatePhone(Long id, String phone) {

    if (!customerDAO.existsById(id)) {
        System.out.println("Customer Not Found.");
        return;
    }

    customerDAO.updatePhone(id, phone);

    System.out.println("Phone Updated Successfully.");
}


    // DELETE CUSTOMER

    public void deleteCustomer(Long id) {

    if (!customerDAO.existsById(id)) {
        System.out.println("Customer Not Found.");
        return;
    }

    customerDAO.delete(id);

    System.out.println("Customer Deleted Successfully.");
}

    // ==========================================
    // SEARCH CUSTOMER BY EMAIL
    // ==========================================
    public void searchCustomerByEmail(String email) {

    Customer customer = customerDAO.findByEmail(email);

    if (customer == null) {
        System.out.println("Customer Not Found.");
    } else {
        System.out.println(customer);
    }
}


    // SEARCH CUSTOMER BY PHONE

    public void searchCustomerByPhone(String phone) {

    Customer customer = customerDAO.findByPhone(phone);

    if (customer == null) {
        System.out.println("Customer Not Found.");
    } else {
        System.out.println(customer);
    }
}

    public void totalCustomers() {

    Long total = customerDAO.count();

    System.out.println("Total Customers : " + total);
}

}

