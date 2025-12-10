package com.pluralsight.NorthwindTradersAPIPart5.dao.impl;


import com.pluralsight.NorthwindTradersAPIPart5.dao.interfaces.IProductDao;
import com.pluralsight.NorthwindTradersAPIPart5.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.*;
import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcProductDAO implements IProductDao {

    private DataSource dataSource;

    @Autowired
    public JdbcProductDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Product> getAll() {
        List<Product> products = new ArrayList<>();
        String getAllQuery = "SELECT * FROM products";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {

            while (resultSet.next()) {

                int productID = resultSet.getInt("ProductID");
                String productName = resultSet.getString("ProductName");
                int categoryId = resultSet.getInt("CategoryID");
                double unitPrice = resultSet.getDouble("UnitPrice");

                products.add(new Product(productID ,productName, categoryId, unitPrice));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public Product getById(int productId) {
        Product product = null;
        String getByIdQuery = "SELECT * FROM products WHERE ProductID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIdQuery)) {
            selectStatement.setInt(1, productId);

            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {

                    int id = resultSet.getInt("ProductID");
                    String productName = resultSet.getString("ProductName");
                    int categoryId = resultSet.getInt("CategoryID");
                    double unitPrice = resultSet.getDouble("UnitPrice");

                    product = new Product(id, productName, categoryId, unitPrice);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

    @Override
    public Product add(Product product) {
        String insertDataQuery = "INSERT INTO products (productName, CategoryID, UnitPrice) VALUES (?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery, Statement.RETURN_GENERATED_KEYS)) {

            insertStatement.setString(1, product.getProductName());
            insertStatement.setInt(2, product.getCategoryId());
            insertStatement.setDouble(3, product.getUnitPrice());
            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating product failed, no rows affected.");
            }

            try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    product.setProductId(generatedId);
                } else {
                    throw new SQLException("Creating product failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

    @Override
    public void update(int productID, Product product) {
        String updateDataQuery = "UPDATE products SET CategoryID = ?, ProductName = ?, unitPrice = ? WHERE productID = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement updateStatement = connection.prepareStatement(updateDataQuery)) {

            updateStatement.setInt(1, product.getCategoryId());
            updateStatement.setString(2, product.getProductName());
            updateStatement.setDouble(3, product.getUnitPrice());
            updateStatement.setInt(4, productID);
            updateStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}