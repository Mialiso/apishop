package fr.iut.apishop;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import fr.iut.apishop.model.Produit;
import fr.iut.apishop.repository.ProduitRepository;

@SpringBootApplication
public class ApishopApplication implements CommandLineRunner {
	private ProduitRepository repo;

	public ApishopApplication(ProduitRepository repo) {
		this.repo = repo;
	}

	public static void main(String[] args) {
		SpringApplication.run(ApishopApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		this.repo.save(new Produit(null, "forme vert", 1.25, 10));
		this.repo.save(new Produit(null, "forme rouge", 1.25, 10));
		this.repo.save(new Produit(null, "forme jaune", 1.25, 10));
		this.repo.findAll().forEach(System.out::println);
	}

}
