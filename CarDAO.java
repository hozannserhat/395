import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {
    
    public void insertCar(Car car) throws SQLException {
        String sql = "INSERT INTO cars (brand, model, year, plate_no, price_per_day) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getYear());
            ps.setString(4, car.getPlateNo());
            ps.setDouble(5, car.getPricePerDay());

            ps.executeUpdate();
        }
    }

    public List<Car> getAllCars() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT id, brand, model, year, plate_no, price_per_day FROM cars ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cars.add(new Car(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getString("plate_no"),
                        rs.getDouble("price_per_day")
                ));
            }
        }
        return cars;
    }
}
