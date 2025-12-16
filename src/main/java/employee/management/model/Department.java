package employee.management.model;



public class Department {
	
		protected int id;
		protected String name;
		protected String location;
		protected String dephead;
		
		public Department() {
		}
		
		public Department(String name, String location, String dephead) {
			super();
			this.name = name;
			this.location = location;
			this.dephead = dephead;
		}

		public Department(int id, String name, String location, String dephead) {
			super();
			this.id = id;
			this.name = name;
			this.location = location;
			this.dephead = dephead;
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
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public String getDephead() {
			return dephead;
		}
		public void setDephead(String dephead) {
			this.dephead = dephead;
		}
	}



