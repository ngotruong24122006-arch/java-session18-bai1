CREATE DATABASE ProductManagement;

CREATE TABLE Product (
    Product_Id SERIAL PRIMARY KEY,
    Product_Name VARCHAR(100) UNIQUE NOT NULL,
    Product_Price FLOAT NOT NULL CHECK(Product_Price > 0),
    Product_Title VARCHAR(200) NOT NULL,
    Product_Created DATE NOT NULL,
    Product_Catalog VARCHAR(100) NOT NULL,
    Product_Status BOOLEAN DEFAULT TRUE
);

CREATE OR REPLACE FUNCTION get_all_products()
RETURNS TABLE(
    product_id INT,
    product_name VARCHAR,
    product_price FLOAT,
    product_title VARCHAR,
    product_created DATE,
    product_catalog VARCHAR,
    product_status BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT *
    FROM Product;
END;
$$;

CREATE OR REPLACE FUNCTION check_catalog(
    p_catalog VARCHAR
)
RETURNS BOOLEAN
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN EXISTS(
        SELECT 1
        FROM Product
        WHERE Product_Catalog = p_catalog
    );
END;
$$;

CREATE OR REPLACE PROCEDURE add_product(
    p_name VARCHAR,
    p_price FLOAT,
    p_title VARCHAR,
    p_created DATE,
    p_catalog VARCHAR
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO Product(
        Product_Name,
        Product_Price,
        Product_Title,
        Product_Created,
        Product_Catalog
    )
    VALUES(
        p_name,
        p_price,
        p_title,
        p_created,
        p_catalog
    );
END;
$$;

CREATE OR REPLACE PROCEDURE update_product(
    p_id INT,
    p_name VARCHAR,
    p_price FLOAT,
    p_title VARCHAR,
    p_catalog VARCHAR,
    p_status BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE Product
    SET Product_Name = p_name,
        Product_Price = p_price,
        Product_Title = p_title,
        Product_Catalog = p_catalog,
        Product_Status = p_status
    WHERE Product_Id = p_id;
END;
$$;

CREATE OR REPLACE PROCEDURE delete_product(
    p_id INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    DELETE FROM Product
    WHERE Product_Id = p_id;
END;
$$;

CREATE OR REPLACE FUNCTION get_product_by_id(
    p_id INT
)
RETURNS TABLE(
    product_id INT,
    product_name VARCHAR,
    product_price FLOAT,
    product_title VARCHAR,
    product_created DATE,
    product_catalog VARCHAR,
    product_status BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT *
    FROM Product
    WHERE Product_Id = p_id;
END;
$$;

CREATE OR REPLACE FUNCTION search_product(
    p_name VARCHAR
)
RETURNS TABLE(
    product_id INT,
    product_name VARCHAR,
    product_price FLOAT,
    product_title VARCHAR,
    product_created DATE,
    product_catalog VARCHAR,
    product_status BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT *
    FROM Product
    WHERE LOWER(Product_Name)
    LIKE LOWER('%' || p_name || '%');
END;
$$;

CREATE OR REPLACE FUNCTION statistic_catalog()
RETURNS TABLE(
    catalog VARCHAR,
    total BIGINT
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT Product_Catalog,
           COUNT(*)
    FROM Product
    GROUP BY Product_Catalog;
END;
$$;