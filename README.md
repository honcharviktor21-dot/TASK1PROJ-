# Task 1 – Spring Boot Application

## Project description
This project is a simple Spring Boot application created as part of **Task 1** for the *Spring Framework Apps* course.  
The purpose of the project is to demonstrate basic Spring Boot concepts such as:
- creating a Spring Boot project from scratch,
- handling HTTP requests,
- using controllers,
- returning HTTP responses using `@ResponseBody`,
- implementing the MVC pattern with Thymeleaf.

---

## Technologies used
- Java
- Spring Boot
- Spring Web
- Thymeleaf
- Maven
- IntelliJ IDEA

---

## Project structure
src
└── main
├── java
│ └── com.example.task1
│ └── controller
│ └── HelloController.java
└── resources
├── templates
│ └── greeting.html
└── static
└── vistula.png



**Description:**
This endpoint demonstrates the MVC (Model–View–Controller) design pattern.  
The controller receives the HTTP request, adds data to the model, and returns a view name.  
The view is rendered using Thymeleaf and displays a message passed from the backend as well as a static image.

---

## How to run the application
1. Open the project in **IntelliJ IDEA**
2. Make sure all Maven dependencies are downloaded and the project is built correctly
3. Run the `Task1Application.java` class
4. Open a web browser and test the application using the following URLs:
    - `http://localhost:8080/api/hello`
    - `http://localhost:8080/greeting`

---

## Controller explanation
The application uses a single controller class called `HelloController`.

- The `/api/hello` endpoint returns a plain text response using `@ResponseBody`.
- The `/greeting` endpoint implements the MVC approach and returns an HTML view rendered by Thymeleaf.
- Data is passed from the controller to the view using the `Model` object.
- Static resources such as images are stored in the `static` directory and are automatically served by Spring Boot.

---

## Screenshots
![img.png](img.png)

![img_1.    png](img_1.png)