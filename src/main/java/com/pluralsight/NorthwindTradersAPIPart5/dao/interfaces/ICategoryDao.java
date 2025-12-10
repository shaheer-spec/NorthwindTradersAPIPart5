package com.pluralsight.NorthwindTradersAPIPart5.dao.interfaces;

import com.pluralsight.NorthwindTradersAPIPart5.models.Category;
import com.pluralsight.NorthwindTradersAPIPart5.models.Product;

import java.util.List;

public interface ICategoryDao {

    List<Category> getAllCategories();

    Category getById(int categoryID);

    Category add(Category category);

    void update (int categoryID , Category category);

}
