package bersihku;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LaundryGUI extends JFrame {
    private final OrderManager orderManager = new OrderManager();
    private final ArrayList<ServiceItem> pendingItems = new ArrayList<>();

    private JTextField nameField, phoneField, quantityField, searchField;
    private JCheckBox memberBox, expressBox;
    private JComboBox<String> serviceBox, statusBox;
    private JTextArea receiptArea;
    private JLabel pendingLabel;

    public LaundryGUI() {
        setTitle("BersihKu Laundry Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("BersihKu Laundry Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));
        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Create Order", buildCreatePanel());
        tabs.addTab("Find / Update Order", buildManagePanel());
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel buildCreatePanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Customer and Service Details"));

        nameField = new JTextField();
        phoneField = new JTextField();
        memberBox = new JCheckBox("Customer is a member");
        expressBox = new JCheckBox("Express service (+RM10.00)");
        serviceBox = new JComboBox<>(new String[]{"Wash & Fold", "Dry Cleaning", "Ironing"});
        quantityField = new JTextField();

        form.add(new JLabel("Customer name:")); form.add(nameField);
        form.add(new JLabel("Phone number:")); form.add(phoneField);
        form.add(new JLabel("Membership:")); form.add(memberBox);
        form.add(new JLabel("Express service:")); form.add(expressBox);
        form.add(new JLabel("Service type:")); form.add(serviceBox);
        form.add(new JLabel("Weight (kg) / Quantity (pieces):")); form.add(quantityField);

        JButton addItemButton = new JButton("Add Service Item");
        JButton createButton = new JButton("Create Order");
        JButton clearButton = new JButton("Clear Form");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addItemButton); buttons.add(createButton); buttons.add(clearButton);

        pendingLabel = new JLabel("Service items added: 0");
        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        receiptArea = new JTextArea(16, 55);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(receiptArea);

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(top, BorderLayout.NORTH);
        panel.add(pendingLabel, BorderLayout.CENTER);
        panel.add(scroll, BorderLayout.SOUTH);

        addItemButton.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { addPendingItem(); }
        });
        createButton.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { createOrder(); }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { clearForm(); }
        });
        return panel;
    }

    private JPanel buildManagePanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        searchField = new JTextField(12);
        JButton searchButton = new JButton("Search Order");
        statusBox = new JComboBox<>(new String[]{"Received", "In Process", "Ready for Pickup", "Collected"});
        JButton updateButton = new JButton("Update Status");
        panel.add(new JLabel("Order ID:"));
        panel.add(searchField);
        panel.add(searchButton);
        panel.add(new JLabel("New status:"));
        panel.add(statusBox);
        panel.add(updateButton);

        searchButton.addActionListener(e -> searchOrder());
        updateButton.addActionListener(e -> updateStatus());
        return panel;
    }

    private void addPendingItem() {
        try {
            String service = (String) serviceBox.getSelectedItem();
            String value = quantityField.getText().trim();
            if (value.isEmpty()) throw new InvalidInputException("Enter a weight or quantity.");

            ServiceItem item;
            if ("Wash & Fold".equals(service)) {
                double weight = Double.parseDouble(value);
                item = new WashFold(weight);
            } else {
                int quantity = Integer.parseInt(value);
                if ("Dry Cleaning".equals(service)) item = new DryCleaning(quantity);
                else item = new Ironing(quantity);
            }
            pendingItems.add(item);
            pendingLabel.setText("Service items added: " + pendingItems.size());
            quantityField.setText("");
            JOptionPane.showMessageDialog(this, item.getDescription() + " added.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number. Use a decimal for weight and a whole number for pieces.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void createOrder() {
        try {
            Customer customer = new Customer(nameField.getText(), phoneField.getText(), memberBox.isSelected());
            LaundryOrder order = new LaundryOrder(customer, expressBox.isSelected());
            for (ServiceItem item : pendingItems) order.addItem(item);
            orderManager.addOrder(order);
            receiptArea.setText(order.generateReceipt());
            pendingItems.clear();
            pendingLabel.setText("Service items added: 0");
            JOptionPane.showMessageDialog(this, "Order created successfully: " + order.getOrderId());
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Unable to Create Order", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchOrder() {
        LaundryOrder order = orderManager.findOrder(searchField.getText());
        if (order == null) {
            JOptionPane.showMessageDialog(this, "Order not found. Check the order ID.");
        } else {
            receiptArea.setText(order.generateReceipt());
            statusBox.setSelectedItem(order.getStatus());
            JOptionPane.showMessageDialog(this, "Order found: " + order.getOrderId());
        }
    }

    private void updateStatus() {
        LaundryOrder order = orderManager.findOrder(searchField.getText());
        if (order == null) {
            JOptionPane.showMessageDialog(this, "Search for a valid order first.");
            return;
        }
        try {
            order.setStatus((String) statusBox.getSelectedItem());
            receiptArea.setText(order.generateReceipt());
            JOptionPane.showMessageDialog(this, "Order status updated.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Status", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        memberBox.setSelected(false);
        expressBox.setSelected(false);
        quantityField.setText("");
        pendingItems.clear();
        pendingLabel.setText("Service items added: 0");
        receiptArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LaundryGUI().setVisible(true));
    }
}
