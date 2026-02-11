package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Customer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Customer customer = context.getBean(Customer.class);

        System.out.println(customer);
        System.out.println(customer.getCustomerId());
        System.out.println(customer.getCustomerName());

        context.close();
        System.out.println("Close the container");
    }
}
