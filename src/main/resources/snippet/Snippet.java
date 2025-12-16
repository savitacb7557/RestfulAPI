package snippet;

public class Snippet {
		ConfigurableApplicationContext context =SpringApplication.run(HibernateJpaMappingApplication.class, args);
	Environment environment = context.getEnvironment();
	System.out.println(environment.getProperty("spring.application.name"));
}

