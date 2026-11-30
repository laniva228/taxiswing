package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaxiDAO {

    public List<Object[]> getAllTripsForTable() {
        List<Object[]> rows = new ArrayList<>();

        String sql = """
                SELECT trips.id, trips.driver_id, drivers.name AS driver,
                       trips.passenger_id, passengers.name AS passenger,
                       trips.from_address, trips.to_address, trips.price
                FROM trips
                JOIN drivers ON trips.driver_id = drivers.id
                JOIN passengers ON trips.passenger_id = passengers.id
                ORDER BY trips.id
                """;

        try (
                Connection connection = DBConnection.getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)
        ) {
            while (result.next()) {
                rows.add(new Object[]{
                        result.getInt("id"),
                        result.getInt("driver_id"),
                        result.getString("driver"),
                        result.getInt("passenger_id"),
                        result.getString("passenger"),
                        result.getString("from_address"),
                        result.getString("to_address"),
                        result.getDouble("price")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

    public List<String> getDriversList() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, name FROM drivers ORDER BY id";

        try (
                Connection connection = DBConnection.getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)
        ) {
            while (result.next()) {
                list.add(result.getInt("id") + " — " + result.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<String> getPassengersList() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, name FROM passengers ORDER BY id";

        try (
                Connection connection = DBConnection.getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)
        ) {
            while (result.next()) {
                list.add(result.getInt("id") + " — " + result.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addTrip(int driverId, int passengerId,
                        String from, String to, double price) {

        String sql = """
                INSERT INTO trips
                (driver_id, passenger_id, from_address, to_address, price)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, driverId);
            statement.setInt(2, passengerId);
            statement.setString(3, from);
            statement.setString(4, to);
            statement.setDouble(5, price);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTrip(int id, String from, String to, double price) {

        String sql = """
                UPDATE trips
                SET from_address = ?, to_address = ?, price = ?
                WHERE id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, from);
            statement.setString(2, to);
            statement.setDouble(3, price);
            statement.setInt(4, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteTrip(int id) {

        String sql = "DELETE FROM trips WHERE id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}