package com.pluralsight.NorthwindTradersAPIPart5.dao.interfaces;

import com.pluralsight.NorthwindTradersAPIPart5.models.Product;

import java.util.List;

public interface IProductDao {
    List<Product> getAll();

    Product getById(int productId);

    Product add (Product product);

    void update (int productID ,Product product);
}