import domain.Employee;
import domain.Manager;
import domain.Salesman;

public class Main {
    public static void main(String[] args) {
        printEmployee(new Manager());
        printEmployee(new Salesman());
    }

    public static void printEmployee(Employee employee) {
        System.out.printf("=======%s=======\n", employee.getClass().getCanonicalName());

        switch (employee){
            case  Manager manager -> {
                employee.setCode("123");
                employee.setName("Vitor");
                employee.setSalary(5000);
                manager.setLogin("admin");
                manager.setPassword("123");
                manager.setCommission(1200);

                System.out.println(employee.getCode());
                System.out.println(manager.getName());
                System.out.println(manager.getSalary());
                System.out.println(manager.getLogin());
                System.out.println(manager.getPassword());
                System.out.println(manager.getComission());
                System.out.println(manager.getFullSalary());
                break;
            }
            case Salesman salesman -> {
                salesman.setCode("123456");
                salesman.setName("Vitor");
                salesman.setSalary(5000);
                salesman.setPercentPerSold(10);
                salesman.setSoldAmount(1000);

                System.out.println(salesman.getCode());
                System.out.println(salesman.getName());
                System.out.println(salesman.getSalary());
                System.out.println(salesman.getPercentPerSold());
                System.out.println(salesman.getFullSalary());
                break;
            }
        }

        System.out.printf("======================\n\n");
    }
}