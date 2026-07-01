/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package remedialuaspbo2_103042400047.customer.biz;

import java.util.ArrayList;
import java.util.HashMap;
import remedialuaspbo2_103042400047.customer.Customer;

/**
 *
 * @author Ryan
 */
public class CustomerBiz implements ICustomerBiz {

    private ArrayList<Customer> customers;

    public CustomerBiz() {
        customers = new ArrayList<>();
    }

    public void initializeCustomer() {
        HashMap<String, String> phone1 = new HashMap<>();
        phone1.put("HP", "010-5678-1234");

        customers.add(new Customer("Lee", 28, phone1));

        HashMap<String, String> phone2 = new HashMap<>();
        phone2.put("HP", "010-4567-9876");

        customers.add(new Customer("Park", 31, phone2));

        HashMap<String, String> phone3 = new HashMap<>();
        phone3.put("OFFICE", "010-1111-2222");

        customers.add(new Customer("Choi", 25, phone3));
    }

    @Override
    public void printAllCustomer() {

        System.out.println("informasi pelanggan");

        for (int i = 0; i < customers.size(); i++) {

            Customer customer = customers.get(i);

            System.out.print(
                    (i + 1)
                    + ". nama : "
                    + customer.getName()
                    + "    usia : "
                    + customer.getAge()
                    + "    No telepon : "
            );

            HashMap<String, String> phone = customer.getPhone();

            for (String key : phone.keySet()) {
                System.out.print(
                        "[" + key + "] "
                        + phone.get(key)
                        + " "
                );
            }

            System.out.println();
        }

        System.out.println("---");
    }

    @Override
    public void insertCustomer(String name, int age, HashMap<String, String> phone) {
        Customer customer = new Customer(name, age, phone);
        customers.add(customer);
    }

    @Override
    public void changeAge(int number, int age) {
        customers.get(number - 1).setAge(age);
    }

    @Override
    public void changePhone(int number, HashMap<String, String> phone) {
        customers.get(number - 1).setPhone(phone);
    }

    @Override
    public void deleteCustomer(int number) {
        customers.remove(number - 1);
    }

    @Override
    public int getCustomerNumber() {
        return customers.size();
    }
}
