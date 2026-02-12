package com.in28minsspringbootjpa.learn_jpa_and_hibernate.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28minsspringbootjpa.learn_jpa_and_hibernate.course.springdatajpa.CourseSpringDataJpaRepository;
@Component
public class CourseCommandLineRunner implements CommandLineRunner{
	//@Autowired
	//private CourseJdbcRepository repository;
	//@Autowired
	//private CourseJpaRepository repository;
	@Autowired
	private CourseSpringDataJpaRepository repository;

	@Override
	public void run(String... args) throws Exception {
		repository.save(new Course(1,"Learn JPA", "in28mins"));
		repository.save(new Course(2,"Learn APIGATEWAY", "in28mins"));
		repository.save(new Course(3,"Learn Eureka", "in28mins"));
		repository.save(new Course(4,"Learn Docker", "in28mins"));
		repository.deleteById(2l);
		System.out.println(repository.findById(3l));
		System.out.println(repository.findById(4l));
		System.out.println(repository.findAll());
		System.out.println(repository.findByAuthor("in28mins"));
		System.out.println(repository.findByAuthor(""));
		System.out.println(repository.findByName("Learn Docker"));
	}

}
