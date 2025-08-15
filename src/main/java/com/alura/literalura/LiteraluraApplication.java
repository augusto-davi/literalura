package com.alura.literalura;

import com.alura.literalura.main.Main;
import com.alura.literalura.repository.IAutorRepo;
import com.alura.literalura.repository.ILivroRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private ILivroRepo bookRepository;

	@Autowired
	private IAutorRepo authorRepository;

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	public void run(String... args) throws Exception{
		Main main = new Main(bookRepository, authorRepository);
		main.start();
	}

}
