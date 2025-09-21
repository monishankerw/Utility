To set up Service Discovery in a Spring Boot Microservices architecture, the most commonly used tool is Spring Cloud Netflix Eureka.

Here’s a complete guide to implement Service Discovery using Eureka in a microservices environment:

⸻

🔧 Tech Stack
•	Spring Boot
•	Spring Cloud Netflix Eureka
•	Maven or Gradle
•	Java 17+

⸻

🧩 Project Overview

We’ll create:
1.	Eureka Server – Service Registry
2.	User-Service – A client that registers itself
3.	Order-Service – Another client that registers and discovers other services

⸻

1️⃣ Eureka Server (Service Registry)

🔹 Add dependencies (pom.xml)

<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>

<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-dependencies</artifactId>
            <version>2022.0.4</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

🔹 Main Class

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
public static void main(String[] args) {
SpringApplication.run(EurekaServerApplication.class, args);
}
}

🔹 application.yml

server:
port: 8761

spring:
application:
name: eureka-server

eureka:
client:
register-with-eureka: false
fetch-registry: false


⸻

2️⃣ User Service (Eureka Client)

🔹 Dependencies

<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>

🔹 application.yml

server:
port: 8081

spring:
application:
name: user-service

eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka

🔹 Main Class

@SpringBootApplication
@EnableEurekaClient
public class UserServiceApplication {
public static void main(String[] args) {
SpringApplication.run(UserServiceApplication.class, args);
}
}


⸻

3️⃣ Order Service (Eureka Client)

Same setup as User-Service, with:
•	different spring.application.name: order-service
•	different server.port: 8082

⸻

4️⃣ Sample Controller in UserService

@RestController
@RequestMapping("/users")
public class UserController {
@GetMapping("/info")
public String getUserInfo() {
return "User Info from User-Service";
}
}


⸻

✅ Eureka Dashboard

After starting all services, go to:

http://localhost:8761

You’ll see user-service and order-service registered.

⸻

🧪 Optional: Using RestTemplate to call other services

@Bean
@LoadBalanced
public RestTemplate restTemplate() {
return new RestTemplate();
}

Then use:

String response = restTemplate.getForObject("http://user-service/users/info", String.class);


⸻

🗂 Folder Structure

- eureka-server
- user-service
- order-service


⸻

Would you like me to generate the complete folder structure or provide a GitHub-ready zip file or codebase?
To set up Service Discovery in a Spring Boot Microservices architecture, the most commonly used tool is Spring Cloud Netflix Eureka.

Here’s a complete guide to implement Service Discovery using Eureka in a microservices environment:

⸻

🔧 Tech Stack
•	Spring Boot
•	Spring Cloud Netflix Eureka
•	Maven or Gradle
•	Java 17+

⸻

🧩 Project Overview

We’ll create:
1.	Eureka Server – Service Registry
2.	User-Service – A client that registers itself
3.	Order-Service – Another client that registers and discovers other services

⸻

1️⃣ Eureka Server (Service Registry)

🔹 Add dependencies (pom.xml)

<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>

<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-dependencies</artifactId>
            <version>2022.0.4</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

🔹 Main Class

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
public static void main(String[] args) {
SpringApplication.run(EurekaServerApplication.class, args);
}
}

🔹 application.yml

server:
port: 8761

spring:
application:
name: eureka-server

eureka:
client:
register-with-eureka: false
fetch-registry: false


⸻

2️⃣ User Service (Eureka Client)

🔹 Dependencies

<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>

🔹 application.yml

server:
port: 8081

spring:
application:
name: user-service

eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka

🔹 Main Class

@SpringBootApplication
@EnableEurekaClient
public class UserServiceApplication {
public static void main(String[] args) {
SpringApplication.run(UserServiceApplication.class, args);
}
}


⸻

3️⃣ Order Service (Eureka Client)

Same setup as User-Service, with:
•	different spring.application.name: order-service
•	different server.port: 8082

⸻

4️⃣ Sample Controller in UserService

@RestController
@RequestMapping("/users")
public class UserController {
@GetMapping("/info")
public String getUserInfo() {
return "User Info from User-Service";
}
}


⸻

✅ Eureka Dashboard

After starting all services, go to:

http://localhost:8761

You’ll see user-service and order-service registered.

⸻

🧪 Optional: Using RestTemplate to call other services

@Bean
@LoadBalanced
public RestTemplate restTemplate() {
return new RestTemplate();
}

Then use:

String response = restTemplate.getForObject("http://user-service/users/info", String.class);


⸻

🗂 Folder Structure

- eureka-server
- user-service
- order-service


⸻

Would you like me to generate the complete folder structure or provide a GitHub-ready zip file or codebase?

Great! Let’s extend your Spring Cloud Netflix Eureka based microservices architecture by adding an API Gateway using Spring Cloud Gateway.

⸻

✅ What is an API Gateway?

An API Gateway acts as a single entry point for all client requests in a microservices architecture. It:
•	Routes requests to appropriate microservices
•	Performs cross-cutting concerns:
•	Authentication
•	Rate Limiting
•	Logging
•	CORS, Headers, Path Rewriting, etc.

⸻

🧩 Components of Full Architecture

Client → API Gateway → Eureka Server → Microservices (User, Order, etc.)


⸻

🛠️ Step-by-Step Setup

⸻

🔹 1. API Gateway Setup (api-gateway)

✅ Add Dependencies in pom.xml

<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-gateway</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    </dependency>
</dependencies>


⸻

✅ application.yml

server:
port: 8080

spring:
application:
name: api-gateway
cloud:
gateway:
routes:
- id: user-service
uri: lb://user-service
predicates:
- Path=/users/**
- id: order-service
uri: lb://order-service
predicates:
- Path=/orders/**

eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka

lb:// means LoadBalanced via Eureka.

⸻

✅ Main Class

@SpringBootApplication
@EnableEurekaClient
public class ApiGatewayApplication {
public static void main(String[] args) {
SpringApplication.run(ApiGatewayApplication.class, args);
}
}


⸻

🔹 2. Eureka Server (discovery-server)

Already built: Add @EnableEurekaServer and run on port 8761

⸻

🔹 3. Example Microservices (e.g. user-service)

application.yml

server:
port: 8081

spring:
application:
name: user-service

eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka

Main Class

@SpringBootApplication
@EnableEurekaClient
public class UserServiceApplication {
public static void main(String[] args) {
SpringApplication.run(UserServiceApplication.class, args);
}
}


⸻

🧪 How it works?

🔀 Gateway Routes:

Request URL	Routed to
http://localhost:8080/users/get/1	user-service
http://localhost:8080/orders/view/1	order-service


⸻

✅ Benefits of API Gateway
•	☁ Centralized entry point
•	🔐 Handles authentication
•	⚙️ Performs logging & monitoring
•	♻️ Supports load balancing & routing
•	🔁 Can rewrite paths & add headers

⸻

Want JWT Auth or Rate Limiting on Gateway?

I can help you add:
•	✅ Spring Security + JWT Auth
•	✅ Custom Filters (logging, IP block)
•	✅ Resilience4j for retry, fallback

Let me know what you’d like next!