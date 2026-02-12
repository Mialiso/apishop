package fr.iut.apishop.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.iut.apishop.model.Produit;
import fr.iut.apishop.repository.ProduitRepository;

@RestController
@RequestMapping("/api/produits")
public class ProduitRestController {
    @Autowired
    private ProduitRepository repo;

    @GetMapping()
    public List<Produit> getAllProduits(){
        return this.repo.findAll();

    }
    @GetMapping("/{id}")
    public Produit getOneProduits(@PathVariable Long id){
        Optional<Produit> optP = this.repo.findById(id);
        if (optP.isPresent()){
            return optP.get();
        }else{
            return null;
        }
    }
    @PostMapping
    public Produit addProduit(@RequestBody Produit produit){
        return this.repo.save(produit);     
    }
}
