package net.engineeringdigest.journalApp;

// REST API:  Representational State Transfer Application Programming Interface. (HTTP verb + URL)
//Client requests server and server responses. Used for communication to access server.
//GET -> Used for seeing or accessing something.
//POST-> Used to create something
//PUT -> Used to modify something
//DELETE -> Used to  delete  somthing.

// @RestController: A special version of @Component. All endpoints land in the class annotated with this.
// Special type of classes or components that handle http requests
// @Component: Registers anything as Sprring bean.
// @GetMapping: Maps function to a path or maps it to an endpoint specified.
// @Autowired: The @Autowired annotation in Spring is used for automatic dependency injection. It tells Spring to
// automatically wire (inject) an instance of a class into another class.

// If written /id?name = vipul then name is a request parameter, while if written /id/vipul tehn vipul is a path varia.

// ORM: A technique used to map Java objects to database tables. It allows developer to work with databases using oop
// concepts making it easier to work with relational databases.(Object relational mapping)

// JPA: It requires a persistence provider (ORM tools) for implementation.Java Persistence API provides set if rules to
// achieve ORM, includes intefacess and annotations that you use in java classes. To use JPA, you need a persistence provider.
// A persistence provider is a specific implementation of the JPA specification. Examples of JPA persistence providers
// include Hibernate, EclipseLink, and OpenJPA. These providers implement the JPA interfaces and provide the underlying
// functionality to interact with databases. We'll be using Hibernate.
// JPA is primarily designed for working with relational databases, where data is stored in tables with a predefined
// schema. MongoDB, on the other hand, is a NoSQL database that uses a different data model, typically based on
// collections of documents, which are schema-less or have flexible schemas. This fundamental difference in data models
// and storage structures is why JPA is not used with MongoDB.
// In the case of MongoDB, you don't have a traditional JPA persistence provider. MongoDB is a NoSQL database, and
// Spring Data MongoDB serves as the "persistence provider" for MongoDB(we add dependency). It provides the necessary abstractions and
// implementations to work with MongoDB in a Spring application.

// SpringData JPA: Spring Data JPA is built on top of the JPA (Java Persistence API) specification, but it is not a JPA
// implementation itself. Instead, it simplifies working with JPA by providing higher-level abstractions and utilities.
// However, to use Spring Data JPA effectively, you still need a JPA implementation, such as Hibernate, EclipseLink, or
// another JPA-compliant provider, to handle the actual database interactions.

// Note:- Query Method DSL and Criteria API are two different ways to interact with a database when using Spring Data
// JPA for relational databases and Spring Data MongoDB for MongoDB databases. Query Method DSL is a simple and
// convenient way to create queries based on method naming conventions, while the Criteria API offers a more dynamic and
// programmatic approach for building complex and custom queries.

// ********* Spring Security *********
// 1. Spring Security is a powerful and highly customizable security framework that is often used in Spring Boot
// applications to handle authentication and authorization.

// 2. Once the dependency is added, Spring Boot's auto-configuration feature will automatically apply security to the
// application.

// 3. By default, Spring Security uses HTTP Basic Authentication. The client sends an Authorization header:
//Authorization: Basic <encoded-string>
//The server decodes the string, extracts the
//username and password, and verifies them. If
//they're correct, access is granted. Otherwise, an
//"Unauthorized" response is sent back.

//4. Encoding credentials are combined into a string like username:password which is then encoded using Base64.

// 5. By default, all endpoints will be secured. Spring security will generate a default user with a random password
// that is printed in the console logs on startup.

// 6. @EnableWebSecurity: This signals Spring to enable its web security support and tells it that we are going to
// customize it. This is what makes your application secured. It is used in conjunction with @Configuration.


// ******** CLASS PATH ********
// 1. Class path is a list of jars and directories that is used by jvm. It contains .class and configuration files too.
// JVM needs bytecode and class path contains it. Class path is a way to tell jvm that here's the bytecode and all other
// things you need.

// 2. How does SpringBoot know where's the application.properties? It knows it by class path as the location
// src/main/resources is already added into class path.

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.client.RestTemplate;

//@SpringBootApplication is equivalent to these three annotations:-
//@Configuration -> It is used to define beans. Says "This class contains settings or instructions for how to build and
//configure your app."

//@EnableAutoConfiguration -> Tells Spring Boot to automatically configure beans based on dependencies in the classpath.
//Example: If you added Spring Web, it sets up Tomcat, a DispatcherServlet, etc.

//@ComponentScan ->  Automatically detects and registers beans. Says "Look in this package and its sub-packages for
//classes with special Spring labels (@Component, @Service, @Repository, etc.) and make them ready to use."

// Bean -  Bean is an object that is managed by the Spring IoC(Inversion of Control). It can be created automatically
// using @Component (Spring automatically picks up beans) or manually by @Bean in a @Configuration annotated class.
@SpringBootApplication

//PlatformTransactionManager is the main hero which provides this implmentation of transactions.
//It is extended by MongoTransactionManager. Therefore we will have to make a bean that tells springboot that MTM is an
//implementation of PTM.
@EnableTransactionManagement //to enable transactions in springboot.
@EnableScheduling
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
	}

//	MongoDatabaseFactory:- It is an interface provided by Spring Data MongoDB. It acts as a factory for creating and
//	providing access to MongoDB database instances in a Spring application. It is used to make connections and sessions
//	with database.

//  Beta Prashu aaaj se apan localhost pe ni kr rhe h kaam, mongodb atlas use kia jayga. usme hote h clusters.
//  A Cluster is a group of nodes that is used to create replication and provides sharding.
//  Ek hi cluster pe one or many servers chalu rhte h.
//  Yaha sirf ek instance of mongob db chalu tha localhost me
//  Replication ka mtlb hai server ki ek aur copy bn jaygi taki kch khrabi ajaye to bhi ek copy zinda rhe
//  Sharding means distributing data in different servers on basis of a condition.
	@Bean
	public PlatformTransactionManager add(MongoDatabaseFactory dbFactory){
		return new MongoTransactionManager(dbFactory);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

}
