import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class App extends JFrame {
    // Попълнете името и факултетния си номер преди предаване.
    private static final String TITLE = "Каталог на видеоигри - [Димитър Христов] - [24180113]";
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=games_catalog;"
            + "encrypt=true;trustServerCertificate=true;";
    private static final String USER = "games_user";

    private final JTextField idField = new JTextField();
    private final JTextField titleField = new JTextField();
    private final JTextField platformField = new JTextField();
    private final JTextField priceField = new JTextField();
    private final JTextField qtyField = new JTextField();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Име на играта", "Платформа", "Цена (EUR)", "Количество"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public App() {
        setTitle(TITLE);
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel fields = new JPanel(new GridLayout(5, 2, 5, 5));
        fields.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        fields.add(new JLabel("ID:"));
        fields.add(idField);
        fields.add(new JLabel("Име на играта:"));
        fields.add(titleField);
        fields.add(new JLabel("Платформа:"));
        fields.add(platformField);
        fields.add(new JLabel("Цена (EUR):"));
        fields.add(priceField);
        fields.add(new JLabel("Количество:"));
        fields.add(qtyField);

        JButton showButton = new JButton("Покажи всички");
        JButton addButton = new JButton("Добави игра");
        JButton deleteButton = new JButton("Изтрий игра");
        JPanel buttons = new JPanel();
        buttons.add(showButton);
        buttons.add(addButton);
        buttons.add(deleteButton);

        add(fields, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        showButton.addActionListener(e -> showGames());
        addButton.addActionListener(e -> addGame());
        deleteButton.addActionListener(e -> deleteGame());

        setVisible(true);
        showGames();
    }

    // Паролата се задава локално чрез променлива на средата DB_PASSWORD.
    private static Connection connect() throws SQLException {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new SQLException("Задайте DB_PASSWORD в терминала преди стартиране.");
        }
        return DriverManager.getConnection(URL, USER, password);
    }

    private void showGames() {
        String sql = "SELECT id, title, platform, price, qty FROM dbo.games ORDER BY id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"), rs.getString("title"),
                    rs.getString("platform"), rs.getBigDecimal("price"),
                    rs.getInt("qty")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Грешка с базата данни",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addGame() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String title = titleField.getText().trim();
            String platform = platformField.getText().trim();
            BigDecimal price = new BigDecimal(priceField.getText().trim());
            int qty = Integer.parseInt(qtyField.getText().trim());

            if (id <= 0 || title.isEmpty() || platform.isEmpty()
                    || title.length() > 100 || platform.length() > 100
                    || price.signum() < 0 || price.stripTrailingZeros().scale() > 2
                    || price.compareTo(new BigDecimal("99999999.99")) > 0
                    || qty < 0) {
                JOptionPane.showMessageDialog(this,
                        "Невалидни данни. Проверете ID, текстовите полета, цената и количеството.");
                return;
            }

            String sql = "INSERT INTO dbo.games (id, title, platform, price, qty) VALUES (?, ?, ?, ?, ?)";
            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, id);
                statement.setString(2, title);
                statement.setString(3, platform);
                statement.setBigDecimal(4, price);
                statement.setInt(5, qty);
                statement.executeUpdate();
            }
            clearFields();
            showGames();
            JOptionPane.showMessageDialog(this, "Играта е добавена успешно!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Въведете валидни числа. За цената използвайте точка, например 29.99.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Грешка с базата данни",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteGame() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (id <= 0) {
                JOptionPane.showMessageDialog(this, "Въведете положително ID.");
                return;
            }

            String sql = "DELETE FROM dbo.games WHERE id = ?";
            int rows;
            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, id);
                rows = statement.executeUpdate();
            }
            clearFields();
            showGames();
            JOptionPane.showMessageDialog(this,
                    rows > 0 ? "Играта е изтрита успешно!" : "Не е намерена игра с това ID.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Въведете валидно ID!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Грешка с базата данни",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        platformField.setText("");
        priceField.setText("");
        qtyField.setText("");
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test-db")) {
            try (Connection connection = connect()) {
                System.out.println("Връзката е успешна! База данни: " + connection.getCatalog());
            } catch (SQLException e) {
                System.err.println(e.getMessage());
                System.exit(1);
            }
            return;
        }
        SwingUtilities.invokeLater(() -> new App());
    }
}
