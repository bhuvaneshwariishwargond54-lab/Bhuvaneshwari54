
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ECommerceSystem extends JFrame {

    String[] products = {
        "Laptop", "Mobile", "Headphones",
        "Keyboard", "Mouse"
    };

    int[] prices = {50000, 20000, 2000, 1500, 800};

    ArrayList<String> orders = new ArrayList<>();

    JComboBox<String> productList;
    JTextField quantityField;
    JTextArea output;
    JLabel totalLabel;

    double total = 0;

    ECommerceSystem() {

        setTitle("E-Commerce Product and Order Management System");
        setSize(650, 550);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel(
            "E-COMMERCE PRODUCT AND ORDER MANAGEMENT");

        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        add(new JLabel("Product Name:"));

        productList = new JComboBox<>(products);
        add(productList);

        add(new JLabel("Quantity:"));

        quantityField = new JTextField(10);
        add(quantityField);

        JButton addButton = new JButton("Add to Cart");
        JButton orderButton = new JButton("Place Order");
        JButton viewButton = new JButton("View Orders");
        JButton clearButton = new JButton("Clear Cart");

        add(addButton);
        add(orderButton);
        add(viewButton);
        add(clearButton);

        output = new JTextArea(17, 55);
        output.setEditable(false);

        add(new JScrollPane(output));

        totalLabel = new JLabel("Total Amount: Rs. 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(totalLabel);

        output.setText(
            "PRODUCT NAME       QUANTITY       PRICE       TOTAL\n"
        );

        addButton.addActionListener(e -> addToCart());

        orderButton.addActionListener(e -> placeOrder());

        viewButton.addActionListener(e -> viewOrders());

        clearButton.addActionListener(e -> clearCart());

        setVisible(true);
    }

    void addToCart() {

        try {

            int index = productList.getSelectedIndex();
            int quantity = Integer.parseInt(
                quantityField.getText());

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid quantity!");
                return;
            }

            int price = prices[index];
            double itemTotal = price * quantity;

            total += itemTotal;

            String row = String.format(
                "%-18s %-14d %-12d %.2f",
                products[index], quantity, price, itemTotal);

            output.append(row + "\n");

            totalLabel.setText(
                "Total Amount: Rs. " + total);

            quantityField.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Please enter a valid quantity!");
        }
    }

    void placeOrder() {

        if (total == 0) {
            JOptionPane.showMessageDialog(this,
                "Please add products first!");
            return;
        }

        String order = output.getText()
            + "\nOrder Total: Rs. " + total
            + "\nOrder Status: Successful";

        orders.add(order);

        JOptionPane.showMessageDialog(this,
            "Order placed successfully!");

        clearCart();
    }

    void viewOrders() {

        output.setText("ORDER HISTORY\n\n");

        if (orders.isEmpty()) {
            output.append("No orders available.");
        }

        for (String order : orders) {
            output.append(order + "\n\n");
        }
    }

    void clearCart() {

        total = 0;

        output.setText(
            "PRODUCT NAME       QUANTITY       PRICE       TOTAL\n"
        );

        totalLabel.setText("Total Amount: Rs. 0");
    }

    public static void main(String[] args) {
        new ECommerceSystem();
    }
}

