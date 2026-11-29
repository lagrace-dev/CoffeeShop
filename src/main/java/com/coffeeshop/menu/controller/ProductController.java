package com.coffeeshop.menu.controller;

import java.util.ArrayList;
import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.coffeeshop.menu.model.Product;
import com.coffeeshop.menu.service.ProductService;

@Controller
@RequestMapping("/products")


public class ProductController {
	
	// @Autowired
	// private ProductService productService;
	private final ProductService productService;

	//@Autowired
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	 private List<Product> productsList = new ArrayList<>(
			 List.of(
			 new Product(1, "Espresso", 2.50, "https://example.com/images/espresso.jpg"),
		     new Product(2, "Latte", 3.50, "https://example.com/images/latte.jpg"),
		     new Product(3, "Croissant", 2.00, "https://example.com/images/croissant.jpg"),
		     new Product(4, "Chocolate Muffin", 2.25, "https://example.com/images/chocolate-muffin.jpg"),
		     new Product(5, "Americano", 2.75, "https://example.com/images/americano.jpg")
		    )
			 );
@RequestMapping("/")
@ResponseBody
	 public String home() {
	     return "Welcome to the Coffee Shop!";
	 }
@RequestMapping("/list")
public String listProducts(Model productListModel) {
    List<Product> products = productService.getAllProducts();
    System.out.println("Nombre de produits = " + products.size());
    if (!products.isEmpty()) {
        System.out.println("Premier produit = " + products.get(0).getName());
    }

    productListModel.addAttribute("products", products);
    return "menu";
}

@RequestMapping("/details/{id}") // This maps to the URL http://localhost:8080/products/details/{id}
@ResponseBody
public String getProductDetailsByID(@PathVariable int id){
	Product product = productService.getProductById(id);
	 return "Product ID: " + product.getId()
    + "<br>Name: " + product.getName()
    + "<br>Price: $" + product.getPrice()
	+ "<br>Image: <img src='" + product.getImage() + "' alt='" + product.getName() + "' width='100' height='100'>";
}
   
@RequestMapping("/add") //Map to the URL http://localhost:8080/add
public String showProductForm(Model productAddFormModel) {
	productAddFormModel.addAttribute("product", new Product(0, null, 0.00, null));//Add a new product
	return "add-new-product";
	}
@PostMapping("/addNewProduct")  // Handles the form submission
public String addProduct(Product product) {
    productService.addProduct(product);  // Adds the submitted product to productsList
    System.out.println("Méthode appelée !");
    System.out.println(product);
    System.out.println(productsList);  // Logs the updated product list
    return "redirect:/products/list";  // Redirects back to the main product list view
}
@GetMapping("/showFormForUpdate/{id}")
public String showFormForUpdateString (@PathVariable int id, Model model) {
	Product product= productService.getProductById(id);
	model.addAttribute("product", product);
	return "update-product";
}
@GetMapping("/deleteProduct/{id}")
public String deleteProduct(@PathVariable int id){
    this.productService.deleteProductById(id);
    return "redirect:/products/list";
}
@PostMapping("/updateProduct")
public String updateProduct(Product product) {
    productService.updateProduct(product);
    return "redirect:/products/list";
}
}