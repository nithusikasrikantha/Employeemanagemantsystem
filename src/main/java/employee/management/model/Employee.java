package employee.management.model;

import java.sql.Date;

public class Employee {
	protected int id;
	protected String name;
	protected String email;
	protected String phone;
	protected double salary;
	protected String department;
	protected String designation;
	protected Date joiningDate;
   
	public Employee() {
	}  
    
  public Employee(String name, String email, String phone, double salary, String department, String designation,
			Date joiningDate) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.salary = salary;
		this.department = department;
		this.designation = designation;
		this.joiningDate = joiningDate;
	}
 public Employee(int id, String name, String email, String phone, double salary, String department,
			String designation, Date joiningDate) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.salary = salary;
		this.department = department;
		this.designation = designation;
		this.joiningDate = joiningDate;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Date getJoiningDate() {
		return joiningDate;
	}
	public void setJoiningDate(Date joiningDate) {
		this.joiningDate = joiningDate;
	}
	

}
