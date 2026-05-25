package com.di;
import java.util.List;
import java.util.Map;
public class Employee {
	
	private int id; //primitive dependency
	private String name;
	private double salary;
	private List<String> roles; //Collection dependency
	private Map<Integer, String> team;
	private Address address; //reference dependency
	
	public Employee() {
		
	}

	public Employee(int id, String name, double salary, List<String> roles, Map<Integer, String> team,
			Address address) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.roles = roles;
		this.team = team;
		this.address = address;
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

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public List<String> getRoles() {
		return roles;
	}

	public void setRoles(List<String> roles) {
		this.roles = roles;
	}

	public Map<Integer, String> getTeam() {
		return team;
	}

	public void setTeam(Map<Integer, String> team) {
		this.team = team;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", roles=" + roles + ", team=" + team
				+ ", address=" + address + "]";
	}
	
	
}
