# Simple-Employee-Management-V1

## Sample Requests

## 1. Create Employee

POST - http://localhost:8080/employee/save

```
{
    "empId":1,
    "empName":"Yeshwanth",
    "empDepartment":"IT",
    "empSalary":35000
}

```

## 2. Get All Employees

GET - http://localhost:8080/employee/allEmployees

## 3. Update Employee

PUT - http://localhost:8080/employee/updateEmployee/1

```
{
    "empId":1,
    "empName":"Yeshwanth Kumar",
    "empDepartment":"IT",
    "empSalary":35000
}

```

## 4. Delete Employee

DELETE - http://localhost:8080/employee/deleteEmployee/1