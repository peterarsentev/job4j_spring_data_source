package ru.job4j.jdbctemplate.constants;

public enum QueryConstants {
    ;
    public static final String INSERT =
      "INSERT INTO customers (fio, phone, address, created) VALUES (:fio, :phone, :address, :created) RETURNING ID";
    public static final String SELECT = "SELECT * FROM customers c WHERE c.id = :id";
    public static final String UPDATE =
      "UPDATE customers SET fio = :fio, address = :address, phone = :phone WHERE id = :id";
    public static final String DELETE = "DELETE FROM customers WHERE id = :id";
    public static final String SELECT_ALL = "SELECT id, fio, phone, address, created FROM customers";
}
