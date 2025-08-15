package domain;

public sealed abstract class Employee permits Manager, Salesman {
    protected String code;
    protected String name;
    protected String andress;
    protected int age;
    protected double salary;

    public Employee() {
    }

    public Employee(String code, String name, String andress, int age, double salary) {
        this.code = code;
        this.name = name;
        this.andress = andress;
        this.age = age;
        this.salary = salary;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAndress() {
        return andress;
    }

    public void setAndress(String andress) {
        this.andress = andress;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public abstract double getFullSalary();
}
