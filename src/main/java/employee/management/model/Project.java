package employee.management.model;

import java.sql.Date;

public class Project {
		protected int id;
		protected String name;
		protected String head;
		protected String department;
		protected String duration;
		
		public Project(String name, String head, String department, String duration) {
			super();
			this.name = name;
			this.head= head;
			this.department = department;
			this.duration= duration;
			
		
		}
		
		public Project(int id, String name, String head ,String department,String duration  ) {
			super();
			this.id = id;
			this.name = name;
			this.head= head;
			this.department = department;
			this.duration= duration;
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
		public String getHead() {
			return head;
		}
		public void setHead(String head) {
			this.head = head;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getDuration() {
			return duration;
		}
		public void setDuration(String duration) {
			this.duration = duration;
		}
		
		
		

}
