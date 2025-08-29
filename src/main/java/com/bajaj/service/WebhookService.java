package com.bajaj.service;

import com.bajaj.dto.SolutionRequest;
import com.bajaj.dto.WebhookRequest;
import com.bajaj.dto.WebhookResponse;
import com.bajaj.entity.Employee;
import com.bajaj.entity.Order;
import com.bajaj.repository.EmployeeRepository;
import com.bajaj.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
public class WebhookService {

    @Autowired
    private RestTemplate a;

    @Autowired
    private EmployeeRepository b;

    @Autowired
    private OrderRepository c;

    private static final String WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String SOLUTION_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

    public void execute() {
        try {
            WebhookResponse d = generateWebhook();
            String e = solveProblem(d);
            submitSolution(e, d.getAccessToken());
        } catch (Exception f) {
            System.err.println("Error: " + f.getMessage());
        }
    }

    private WebhookResponse generateWebhook() {
        WebhookRequest g = new WebhookRequest("John Doe", "REG12347", "john@example.com");
        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<WebhookRequest> i = new HttpEntity<>(g, h);
        
        ResponseEntity<WebhookResponse> j = a.postForEntity(WEBHOOK_URL, i, WebhookResponse.class);
        return j.getBody();
    }

    private String solveProblem(WebhookResponse d) {
        String k = "REG12347";
        int l = Integer.parseInt(k.substring(k.length() - 2));
        
        if (l % 2 == 1) {
            return solveQuestion1();
        } else {
            return solveQuestion2();
        }
    }

    private String solveQuestion1() {
        loadEmployeeData();
        List<Object[]> m = b.findDepartmentsWithAboveAverageSalary();
        return "SELECT department, AVG(salary) as avg_salary FROM employees GROUP BY department HAVING AVG(salary) > (SELECT AVG(salary) FROM employees)";
    }

    private String solveQuestion2() {
        loadOrderData();
        LocalDate n = LocalDate.of(2023, 1, 1);
        LocalDate o = LocalDate.of(2023, 12, 31);
        List<Object[]> p = c.findCustomerTotalsByDateRange(n, o);
        return "SELECT customer_name, SUM(quantity * price) as total_amount FROM orders WHERE order_date BETWEEN '2023-01-01' AND '2023-12-31' GROUP BY customer_name ORDER BY total_amount DESC";
    }

    private void loadEmployeeData() {
        if (b.count() == 0) {
            List<Employee> q = Arrays.asList(
                new Employee("Alice", "IT", 75000.0, "Mumbai"),
                new Employee("Bob", "HR", 60000.0, "Delhi"),
                new Employee("Charlie", "IT", 80000.0, "Bangalore"),
                new Employee("Diana", "Finance", 70000.0, "Mumbai"),
                new Employee("Eve", "HR", 55000.0, "Chennai"),
                new Employee("Frank", "IT", 90000.0, "Delhi"),
                new Employee("Grace", "Finance", 65000.0, "Bangalore")
            );
            b.saveAll(q);
        }
    }

    private void loadOrderData() {
        if (c.count() == 0) {
            List<Order> r = Arrays.asList(
                new Order("John", "Laptop", 2, 50000.0, LocalDate.of(2023, 3, 15)),
                new Order("Jane", "Phone", 1, 25000.0, LocalDate.of(2023, 6, 20)),
                new Order("John", "Tablet", 1, 15000.0, LocalDate.of(2023, 9, 10)),
                new Order("Mike", "Laptop", 1, 50000.0, LocalDate.of(2023, 12, 5)),
                new Order("Sarah", "Phone", 2, 25000.0, LocalDate.of(2023, 2, 28)),
                new Order("John", "Headphones", 3, 5000.0, LocalDate.of(2023, 8, 15))
            );
            c.saveAll(r);
        }
    }

    private void submitSolution(String e, String s) {
        SolutionRequest t = new SolutionRequest(e);
        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_JSON);
        h.set("Authorization", s);
        HttpEntity<SolutionRequest> i = new HttpEntity<>(t, h);
        
        ResponseEntity<String> u = a.postForEntity(SOLUTION_URL, i, String.class);
        System.out.println("Solution submitted: " + u.getBody());
    }
}
