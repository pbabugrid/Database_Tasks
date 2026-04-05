package com.ecovolt.config;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;


public class DatabaseConfig {

    public static final String URL = "jdbc:mysql://localhost:3306/ecovolt_billing";
    public static final String USER = "ecovolt_user";
    public static final String PASSWORD = "neeraj";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private DatabaseConfig() {
    }

    public void execute(String query, Object... args) {

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void execute(String query, Consumer<PreparedStatement> consumer) {

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            consumer.accept(ps);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public <T> T findOne(
            String query,
            Function<ResultSet, T> mapper,
            Object... args) {

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return null;
            }

            T result = mapper.apply(rs);

            if (rs.next()) {
                throw new RuntimeException("Expected one result but found many");
            }

            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public <T> List<T> findMany(
            String query,
            Function<ResultSet, T> mapper,
            Object... args) {

        List<T> results = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                results.add(mapper.apply(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return results;
    }

}
