\# Employee Management Auto-Sorting System



\## Project Overview



The Employee Management Auto-Sorting System is a backend application developed using Java, Spring Boot, Spring Data JPA, and MySQL.



It helps manage employee information through REST APIs and provides dynamic searching, filtering, and sorting capabilities.



\## Features



\- \*\*Add Employee:\*\* Create new employee records.

\- \*\*View Employees:\*\* Retrieve all employees or a specific employee by ID.

\- \*\*Update Employee:\*\* Modify existing employee details.

\- \*\*Delete Employee:\*\* Remove employee records.

\- \*\*Search Employees:\*\* Search employees by name.

\- \*\*Filter Employees:\*\* Filter employees by department, designation, status, and name.

\- \*\*Dynamic Sorting:\*\* Sort employees by name, salary, department, and joining date in ascending or descending order.



\## Technologies Used



\- Java

\- Spring Boot

\- Spring Data JPA

\- Hibernate

\- MySQL

\- Maven

\- REST APIs

\- Postman

\- Git and GitHub



\## Project Structure



```text

EmployeeManagement

&#x20;└── src

&#x20;    └── main

&#x20;        ├── java

&#x20;        │   └── com.jsp.EmployeeManagement

&#x20;        │       ├── Controller

&#x20;        │       ├── Entity

&#x20;        │       ├── Repository

&#x20;        │       ├── Service

&#x20;        │       └── Specification

&#x20;        └── resources

&#x20;            └── application.properties

```



\## REST API Endpoints



Base URL: `http://localhost:8083/api/employees`



| Method | Endpoint | Description |

|---|---|---|

| POST | `/api/employees` | Add employee |

| GET | `/api/employees` | Get all employees |

| GET | `/api/employees/{id}` | Get employee by ID |

| PUT | `/api/employees/{id}` | Update employee |

| DELETE | `/api/employees/{id}` | Delete employee |

| GET | `/api/employees/search?name=Ananya` | Search by name |

| GET | `/api/employees/filter?department=IT` | Filter employees |

| GET | `/api/employees/sort?field=salary\&direction=desc` | Sort employees |



\## Sample Employee JSON



```json

{

&#x20; "employeeCode": "EMP002",

&#x20; "name": "Test Employee",

&#x20; "email": "test.employee@example.com",

&#x20; "phone": "9876543210",

&#x20; "department": "IT",

&#x20; "designation": "Java Developer",

&#x20; "salary": 45000,

&#x20; "joiningDate": "2026-12-14",

&#x20; "status": "ACTIVE"

}

```



\## How to Run the Project



1\. Clone the repository:



```bash

git clone https://github.com/Megha-mahajan27/Employee-Management-Auto-Sorting-System.git

```



2\. Open the project in IntelliJ IDEA or Eclipse.



3\. Create a MySQL database:



```sql

CREATE DATABASE employee\_management\_db;

```



4\. Configure your MySQL username and password in `application.properties`. Keep credentials private and do not commit real passwords.



5\. Run the Spring Boot application:



```bash

mvn spring-boot:run

```



6\. The application runs at:



```text

http://localhost:8083

```



7\. Test the REST APIs using Postman.



\## Sorting Examples



Sort employees by name (ascending):



```text

GET /api/employees/sort?field=name\&direction=asc

```



Sort employees by salary (descending):



```text

GET /api/employees/sort?field=salary\&direction=desc

```



Sort employees by department:



```text

GET /api/employees/sort?field=department\&direction=asc

```



\## Author



\*\*Megha Mahajan\*\*



GitHub: \[Megha-mahajan27](https://github.com/Megha-mahajan27)



Repository: \[Employee Management Auto-Sorting System](https://github.com/Megha-mahajan27/Employee-Management-Auto-Sorting-System)



