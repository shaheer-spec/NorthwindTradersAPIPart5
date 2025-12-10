package com.pluralsight.NorthwindTradersAPIPart5.controllers;



import com.pluralsight.NorthwindTradersAPIPart5.dao.interfaces.IProductDao;
import com.pluralsight.NorthwindTradersAPIPart5.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final IProductDao productDAO;

    @Autowired
    public ProductController(IProductDao productDAO) {
        this.productDAO = productDAO;
    }

    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> getAllProducts() {
        return productDAO.getAll();
    }

    @RequestMapping(path = "/products/{productID}", method = RequestMethod.GET)
    public Product getProductById(@PathVariable int productID) {
        return productDAO.getById(productID);
    }

    @RequestMapping(path = "/products", method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.CREATED)
    public Product addProduct(@RequestBody Product product) {
        return productDAO.add(product);
    }

    @RequestMapping(path = "/products/{productID}", method = RequestMethod.PUT)
    public void updateProduct(@PathVariable int productID, @RequestBody Product product) {
        productDAO.update(productID, product);
    }
}
