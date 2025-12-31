import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;

public class CarForm extends JFrame {

    private JTextField txtBrand, txtModel, txtYear, txtPlate, txtPrice;
    private JButton btnRegister, btnRefresh, btnClear;
    private DefaultListModel<String> listModel;
    private final CarDAO carDAO = new CarDAO();

    public CarForm() {
        setTitle("SmartDrive Rentals - Car Registration");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        refreshList();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));

        formPanel.add(new JLabel("Brand:"));
        txtBrand = new JTextField();
        formPanel.add(txtBrand);

        formPanel.add(new JLabel("Model:"));
        txtModel = new JTextField();
        formPanel.add(txtModel);

        formPanel.add(new JLabel("Year:"));
        txtYear = new JTextField();
        formPanel.add(txtYear);

        formPanel.add(new JLabel("Plate No:"));
        txtPlate = new JTextField();
        formPanel.add(txtPlate);

        formPanel.add(new JLabel("Price Per Day:"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        btnRegister = new JButton("Register Car");
        btnClear = new JButton("Clear");
        btnRefresh = new JButton("Refresh List");

        formPanel.add(btnRegister);
        formPanel.add(btnClear);

        JPanel listPanel = new JPanel(new BorderLayout(8, 8));
        listPanel.add(new JLabel("Registered Cars (Latest First):"), BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        JList<String> carList = new JList<>(listModel);
        listPanel.add(new JScrollPane(carList), BorderLayout.CENTER);
        listPanel.add(btnRefresh, BorderLayout.SOUTH);

        mainPanel.add(formPanel, BorderLayout.WEST);
        mainPanel.add(listPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        btnRegister.addActionListener(e -> registerCar());
        btnRefresh.addActionListener(e -> refreshList());
        btnClear.addActionListener(e -> clearFields());
    }

    private void registerCar() {
        String brand = txtBrand.getText().trim();
        String model = txtModel.getText().trim();
        String yearStr = txtYear.getText().trim();
        String plate = txtPlate.getText().trim();
        String priceStr = txtPrice.getText().trim();

        if (brand.isEmpty() || model.isEmpty() || yearStr.isEmpty() || plate.isEmpty() || priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int year;
        double price;
        try {
            year = Integer.parseInt(yearStr);
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Year must be an integer and Price must be a number.",
                    "Invalid Number Format",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Car car = new Car(brand, model, year, plate, price);

        try {
            carDAO.insertCar(car);
            JOptionPane.showMessageDialog(this, "Car registered successfully!");
            clearFields();
            refreshList();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage(),
                    "SQL Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshList() {
        listModel.clear();
        try {
            List<Car> cars = carDAO.getAllCars();
            for (Car c : cars) {
                listModel.addElement(c.toString());
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage(),
                    "SQL Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtBrand.setText("");
        txtModel.setText("");
        txtYear.setText("");
        txtPlate.setText("");
        txtPrice.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CarForm().setVisible(true));
    }
}
