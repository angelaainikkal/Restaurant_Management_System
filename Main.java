import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
public class Main {
 public static JFrame mainFrame;
 public static CardLayout cardLayout;
 public static JPanel mainPanel;
 public static Inventory inventory;
 public static Menu menu;
 public static Restaurant restaurant; // NEW: Restaurant instance
 public static ArrayList<RestaurantTable> tables = new ArrayList<>();
 public static ArrayList<Reservation> reservations = new ArrayList<>();
 public static int reservationId = 1;
 public static ArrayList<Order> orders = new ArrayList<>();
 public static ArrayList<Bill> bills = new ArrayList<>();
 public static ArrayList<Payment> payments = new ArrayList<>();
  public static void main(String[] args) {
  
   //ADD DATA
   inventory = new Inventory();
   inventory.ingredients.put("Tomato", new Ingredient("Tomato", 5.0, "kg",2.0 ));
   inventory.ingredients.put("Cheese", new Ingredient("Cheese", 2.0, "kg", 1.0));
   inventory.ingredients.put("Onion", new Ingredient("Onion", 3.5, "kg", 1.0));
   inventory.ingredients.put("Flour", new Ingredient("Flour", 10.0, "kg", 5.0));
  
   menu = new Menu();
   MenuItem pizza = new MenuItem(1, "Margherita Pizza", "Main Course", 250.0, List.of("Cheese", "Tomato"));
   menu.addItem(pizza);
   MenuItem pasta = new MenuItem(2, "Red Sauce Pasta", "Main Course", 350.0, List.of("Cheese", "Tomato"));
   menu.addItem(pasta);
   System.out.println("Search result: " + menu.searchByName("Pizza"));
  
   // NEW: Initialize Restaurant with sample employees
   restaurant = new Restaurant("Spice Garden");
   restaurant.addEmployee(new Chef("Rajesh Kumar"));
   restaurant.addEmployee(new Chef("Priya Sharma"));
   restaurant.addEmployee(new Waiter("Amit Patel"));
   restaurant.addEmployee(new Waiter("Sneha Reddy"));
   restaurant.addEmployee(new Manager("Vikram Singh"));
  
   // Initialize tables
   int tableId = 1;
   for (int i = 0; i < 8; i++) tables.add(new RestaurantTable(tableId++, 4));
   for (int i = 0; i < 6; i++) tables.add(new RestaurantTable(tableId++, 6));
   for (int i = 0; i < 2; i++) tables.add(new RestaurantTable(tableId++, 10));
   for (int i = 0; i < 6; i++) tables.add(new RestaurantTable(tableId++, 2));
  
   // Initialize main frame once
   mainFrame = new JFrame("Spice Garden");
   mainFrame.setSize(800, 600);
   mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   mainFrame.setLocationRelativeTo(null);
    // Set up CardLayout
   cardLayout = new CardLayout();
   mainPanel = new JPanel(cardLayout);
   mainFrame.add(mainPanel);
    // Add all panels
   mainPanel.add(createWelcomePanel(), "WELCOME");
   mainPanel.add(createRoleSelectionPanel(), "ROLE_SELECTION");
   mainPanel.add(createManagerPanel(), "MANAGER");
   mainPanel.add(createMenuDisplayPanel(), "MENU_DISPLAY");
   mainPanel.add(createRemoveItemPanel(), "REMOVE_ITEM");
   mainPanel.add(createAddItemPanel(), "ADD_ITEM");
   mainPanel.add(createInventoryPanel(), "INVENTORY");
   mainPanel.add(createReservationPanel(), "RESERVATION");
   mainPanel.add(createChefPanel(), "CHEF");
   mainPanel.add(createWaiterPanel(), "WAITER");
   mainPanel.add(createOrderManagementPanel(), "ORDER_MANAGEMENT");
   mainPanel.add(createEmployeeManagementPanel(), "EMPLOYEE_MANAGEMENT"); // NEW
    // Show welcome panel first
   cardLayout.show(mainPanel, "WELCOME");
   mainFrame.setVisible(true);
 }
  private static JPanel createWelcomePanel() {
   JPanel panel = new JPanel();
   panel.setBackground(new Color(255, 228, 196));
   panel.setLayout(new BorderLayout());
    JLabel welcomeLabel = new JLabel("~Welcome to Spice Garden~", SwingConstants.CENTER);
   welcomeLabel.setFont(new Font("Serif", Font.BOLD, 24));
   welcomeLabel.setForeground(new Color(139, 69, 19));
   panel.add(welcomeLabel, BorderLayout.NORTH);
  
   JButton enterButton = new JButton("Enter");
   enterButton.setFont(new Font("SansSerif", Font.PLAIN, 18));
   enterButton.setBackground(new Color(255, 160, 122));
   enterButton.setForeground(Color.WHITE);
   enterButton.setFocusPainted(false);
   enterButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
   enterButton.addActionListener(e -> {
       cardLayout.show(mainPanel, "ROLE_SELECTION");
   });
   panel.add(enterButton, BorderLayout.CENTER);
    return panel;
 }
  private static JPanel createRoleSelectionPanel() {
   JPanel panel = new JPanel();
   panel.setBackground(new Color(255, 248, 220));
   panel.setLayout(new BorderLayout());
    JLabel label = new JLabel("Select your role:");
   label.setFont(new Font("Serif", Font.BOLD, 40));
   label.setHorizontalAlignment(SwingConstants.CENTER);
   panel.add(label, BorderLayout.NORTH);
  
   JPanel buttonPanel = new JPanel();
   buttonPanel.setBackground(new Color(255, 248, 220));
   buttonPanel.setLayout(new GridLayout(2, 2, 10, 10));
    String[] roles = {"Manager", "Chef", "Waiter", "Receptionist"};
   for (String role : roles) {
       JButton roleButton = new JButton(role);
       roleButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
       roleButton.setBackground(new Color(255, 160, 122));
       roleButton.setForeground(Color.WHITE);
       roleButton.setFocusPainted(false);
       roleButton.addActionListener(e -> {
           JOptionPane.showMessageDialog(mainFrame, "You selected: " + role);
           if(role.equals("Manager")) {
               cardLayout.show(mainPanel, "MANAGER");
           } else if(role.equals("Receptionist")) {
               cardLayout.show(mainPanel, "RESERVATION");
           } else if(role.equals("Chef")) {
               cardLayout.show(mainPanel, "CHEF");
           } else if(role.equals("Waiter")) {
               cardLayout.show(mainPanel, "WAITER");
           }
       });
       buttonPanel.add(roleButton);
   }
    panel.add(buttonPanel, BorderLayout.CENTER);
    JButton backButton = new JButton("Back");
   backButton.addActionListener(e -> cardLayout.show(mainPanel, "WELCOME"));
   panel.add(backButton, BorderLayout.SOUTH);
    return panel;
 }
  private static JPanel createManagerPanel() {
   JPanel panel = new JPanel();
   panel.setBackground(new Color(244, 164, 96));
   panel.setLayout(new BorderLayout());
    JLabel label = new JLabel("Select an action:");
   label.setFont(new Font("Serif", Font.BOLD, 40));
   label.setHorizontalAlignment(SwingConstants.CENTER);
   panel.add(label, BorderLayout.NORTH);
    JPanel buttonPanel = new JPanel();
   buttonPanel.setBackground(new Color(244, 164, 96));
   buttonPanel.setLayout(new GridLayout(4, 2, 10, 10)); // Changed to 4 rows for new button
    String[] actions = {"DisplayMenu", "RemoveItem", "AddItem", "View Ingredients",
                       "Order Management", "View Reports", "Employee Management", ""}; // NEW
   for(String action : actions) {
       if(action.isEmpty()) {
           buttonPanel.add(new JLabel()); // Empty space
           continue;
       }
       JButton actionButton = new JButton(action);
       actionButton.setBackground(new Color(245, 222, 179));
       actionButton.setForeground(new Color(34, 139, 34));
       actionButton.setBorderPainted(false);
       actionButton.addActionListener(e -> {
           if(action.equals("DisplayMenu")) {
               cardLayout.show(mainPanel, "MENU_DISPLAY");
           } else if(action.equals("RemoveItem")) {
               cardLayout.show(mainPanel, "REMOVE_ITEM");
           } else if(action.equals("AddItem")) {
               cardLayout.show(mainPanel, "ADD_ITEM");
           } else if(action.equals("View Ingredients")) {
               cardLayout.show(mainPanel, "INVENTORY");
           } else if(action.equals("Order Management")) {
               cardLayout.show(mainPanel, "ORDER_MANAGEMENT");
           } else if(action.equals("View Reports")) {
               viewReports();
           } else if(action.equals("Employee Management")) { // NEW
               cardLayout.show(mainPanel, "EMPLOYEE_MANAGEMENT");
           }
       });
       buttonPanel.add(actionButton);
   }
    panel.add(buttonPanel, BorderLayout.CENTER);
    JButton backButton = new JButton("Back");
   backButton.setBackground(new Color(245, 222, 179));
   backButton.setForeground(new Color(34, 139, 34));
   backButton.setBorderPainted(false);
   backButton.addActionListener(e -> cardLayout.show(mainPanel, "ROLE_SELECTION"));
   panel.add(backButton, BorderLayout.SOUTH);
    return panel;
 }
  // ==================== NEW: EMPLOYEE MANAGEMENT PANEL ====================
 private static JPanel createEmployeeManagementPanel() {
   JPanel panel = new JPanel(new BorderLayout(10, 10));
   panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
   panel.setBackground(new Color(245, 245, 245));
  
   // Header
   JLabel header = new JLabel("🏢 " + restaurant.name + " — Employee Management", SwingConstants.CENTER);
   header.setFont(new Font("Segoe UI", Font.BOLD, 24));
   header.setForeground(Color.WHITE);
   JPanel headerPanel = new JPanel();
   headerPanel.setBackground(new Color(44, 62, 80));
   headerPanel.add(header);
   panel.add(headerPanel, BorderLayout.NORTH);
  
   // Table
   String[] columns = {"ID", "Name", "Role", "Action"};
   DefaultTableModel employeeModel = new DefaultTableModel(columns, 0);
   JTable employeeTable = new JTable(employeeModel);
   employeeTable.setRowHeight(28);
   employeeTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
   employeeTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 15));
   employeeTable.getTableHeader().setBackground(new Color(52, 152, 219));
   employeeTable.getTableHeader().setForeground(Color.WHITE);
   JScrollPane scrollPane = new JScrollPane(employeeTable);
   panel.add(scrollPane, BorderLayout.CENTER);
  
   // Method to refresh table
   Runnable updateTable = () -> {
       employeeModel.setRowCount(0);
       for (Employee e : restaurant.getEmployees()) {
           employeeModel.addRow(new Object[]{
               e.getId(), e.getName(), e.getRole(), e.getAction()
           });
       }
   };
   updateTable.run();
  
   // Button Panel
   JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 10, 10));
  
   JButton addChefBtn = createStyledButton("Add Chef", new Color(231, 76, 60));
   JButton addWaiterBtn = createStyledButton("Add Waiter", new Color(46, 204, 113));
   JButton addManagerBtn = createStyledButton("Add Manager", new Color(155, 89, 182));
   JButton viewBtn = createStyledButton("Refresh", new Color(52, 152, 219));
   JButton deleteBtn = createStyledButton("Remove Employee", new Color(241, 196, 15));
   JButton demoBtn = createStyledButton("Demo Workflow", new Color(230, 126, 34));
   JButton backBtn = createStyledButton("Back", new Color(44, 62, 80));
  
   // Button Actions
   addChefBtn.addActionListener(e -> {
       String name = JOptionPane.showInputDialog(mainFrame, "Enter Chef name:");
       if (name != null && !name.trim().isEmpty()) {
           restaurant.addEmployee(new Chef(name));
           JOptionPane.showMessageDialog(mainFrame, "Chef " + name + " added successfully!");
           updateTable.run();
       }
   });
  
   addWaiterBtn.addActionListener(e -> {
       String name = JOptionPane.showInputDialog(mainFrame, "Enter Waiter name:");
       if (name != null && !name.trim().isEmpty()) {
           restaurant.addEmployee(new Waiter(name));
           JOptionPane.showMessageDialog(mainFrame, "Waiter " + name + " added successfully!");
           updateTable.run();
       }
   });
  
   addManagerBtn.addActionListener(e -> {
       String name = JOptionPane.showInputDialog(mainFrame, "Enter Manager name:");
       if (name != null && !name.trim().isEmpty()) {
           restaurant.addEmployee(new Manager(name));
           JOptionPane.showMessageDialog(mainFrame, "Manager " + name + " added successfully!");
           updateTable.run();
       }
   });
  
   viewBtn.addActionListener(e -> updateTable.run());
  
   deleteBtn.addActionListener(e -> {
       try {
           String idStr = JOptionPane.showInputDialog(mainFrame, "Enter Employee ID to remove:");
           if (idStr == null) return;
           int id = Integer.parseInt(idStr);
           Employee emp = restaurant.findEmployee(id);
           if (emp == null) {
               JOptionPane.showMessageDialog(mainFrame, "❌ Employee not found!");
               return;
           }
           restaurant.getEmployees().remove(emp);
           JOptionPane.showMessageDialog(mainFrame, "🗑 Employee " + emp.getName() + " removed.");
           updateTable.run();
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(mainFrame, "⚠ Invalid ID!");
       }
   });
  
   demoBtn.addActionListener(e -> {
       String message =
           "🧩 Restaurant Workflow Simulation\n\n" +
           "1️⃣ Waiter takes an order from customer.\n" +
           "2️⃣ Chef prepares the order.\n" +
           "3️⃣ Waiter serves the meal.\n" +
           "4️⃣ Manager reviews operations and handles payment.\n\n" +
           "💡 Integrated Employee Management System";
       JTextArea area = new JTextArea(message);
       area.setFont(new Font("Monospaced", Font.PLAIN, 14));
       area.setEditable(false);
       area.setBackground(new Color(250, 250, 250));
       JOptionPane.showMessageDialog(mainFrame, new JScrollPane(area),
           "Restaurant Workflow", JOptionPane.INFORMATION_MESSAGE);
   });
  
   backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MANAGER"));
  
   buttonPanel.add(addChefBtn);
   buttonPanel.add(addWaiterBtn);
   buttonPanel.add(addManagerBtn);
   buttonPanel.add(viewBtn);
   buttonPanel.add(deleteBtn);
   buttonPanel.add(demoBtn);
   buttonPanel.add(backBtn);
   buttonPanel.add(new JLabel()); // Empty space
  
   panel.add(buttonPanel, BorderLayout.SOUTH);
  
   return panel;
 }
  private static JButton createStyledButton(String text, Color color) {
   JButton b = new JButton(text);
   b.setFont(new Font("Segoe UI", Font.BOLD, 13));
   b.setBackground(color);
   b.setForeground(Color.WHITE);
   b.setFocusPainted(false);
   return b;
 }
  private static JPanel createMenuDisplayPanel() {
   JPanel panel = new JPanel();
   panel.setLayout(new BorderLayout());
    String[] columns = {"Dish Name", "Category", "Price", "Availability"};
   DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
   JTable table = new JTable(tableModel);
   table.setBackground(new Color(255, 218, 185));
   JScrollPane scrollPane = new JScrollPane(table);
    // Method to refresh the table data
   Runnable refreshTable = () -> {
       tableModel.setRowCount(0); // Clear existing rows
       for (MenuItem item : menu.getItems()) {
           Object[] row = {
                   item.getName(),
                   item.getCategory(),
                   item.getPrice(),
                   item.isAvailable() ? "Yes" : "No"
           };
           tableModel.addRow(row);
       }
   };
    // Initial load
   refreshTable.run();
    panel.add(scrollPane, BorderLayout.CENTER);
    JButton refreshButton = new JButton("Refresh");
   refreshButton.setBackground(new Color(189, 252, 201));
   refreshButton.addActionListener(e -> refreshTable.run());
    JButton backButton = new JButton("Go Back");
   backButton.setBackground(new Color(189, 252, 201));
   backButton.setPreferredSize(new Dimension(100,40));
   backButton.addActionListener(e -> cardLayout.show(mainPanel, "MANAGER"));
    JPanel buttonPanel = new JPanel();
   buttonPanel.add(refreshButton);
   buttonPanel.add(backButton);
   panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
 }
  private static JPanel createRemoveItemPanel() {
   JPanel panel = new JPanel();
   panel.setLayout(new BorderLayout());
    String[] columns = {"ID", "Name", "Category", "Price", "Available"};
   DefaultTableModel model = new DefaultTableModel(columns, 0);
   JTable table = new JTable(model);
   table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
   JScrollPane scrollPane = new JScrollPane(table);
    // Method to refresh the table data
   Runnable refreshTable = () -> {
       model.setRowCount(0); // Clear existing rows
       for (MenuItem item : menu.getItems()) {
           Object[] row = {
               item.getId(),
               item.getName(),
               item.getCategory(),
               item.getPrice(),
               item.isAvailable() ? "Yes" : "No"
           };
           model.addRow(row);
       }
   };
    // Initial load
   refreshTable.run();
    panel.add(scrollPane, BorderLayout.CENTER);
    JButton removeBtn = new JButton("Remove Item");
   removeBtn.addActionListener(e -> {
       int selectedRow = table.getSelectedRow();
       if (selectedRow >= 0) {
           int itemId = Integer.parseInt(table.getValueAt(selectedRow, 0).toString());
           int confirm = JOptionPane.showConfirmDialog(mainFrame,
                   "Are you sure you want to remove this item?",
                   "Confirm Removal", JOptionPane.YES_NO_OPTION);
           if (confirm == JOptionPane.YES_OPTION) {
               menu.getItems().removeIf(i -> i.getId() == itemId);
               refreshTable.run(); // Refresh the table after removal
               JOptionPane.showMessageDialog(mainFrame, "Item removed successfully!");
           }
       } else {
           JOptionPane.showMessageDialog(mainFrame, "Please select an item first.");
       }
   });
  
   JButton refreshBtn = new JButton("Refresh");
   refreshBtn.addActionListener(e -> refreshTable.run());
  
   JButton backBtn = new JButton("Back");
   backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MANAGER"));
  
   JPanel buttonPanel = new JPanel();
   buttonPanel.add(removeBtn);
   buttonPanel.add(refreshBtn);
   buttonPanel.add(backBtn);
   panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
 }
  private static JPanel createAddItemPanel() {
   JPanel panel = new JPanel();
   panel.setLayout(new BorderLayout());
    // Create form panel
   JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
   formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    JTextField idField = new JTextField();
   JTextField nameField = new JTextField();
   JTextField categoryField = new JTextField();
   JTextField priceField = new JTextField();
   JTextField ingredientsField = new JTextField();
    formPanel.add(new JLabel("ID:"));
   formPanel.add(idField);
   formPanel.add(new JLabel("Name:"));
   formPanel.add(nameField);
   formPanel.add(new JLabel("Category:"));
   formPanel.add(categoryField);
   formPanel.add(new JLabel("Price (₹):"));
   formPanel.add(priceField);
   formPanel.add(new JLabel("Ingredients (comma-separated):"));
   formPanel.add(ingredientsField);
    panel.add(formPanel, BorderLayout.CENTER);
    // Buttons panel
   JPanel buttonPanel = new JPanel();
    JButton addButton = new JButton("Add Item");
   addButton.addActionListener(e -> {
       try {
           int id = Integer.parseInt(idField.getText().trim());
        
           // Check for duplicate ID
           for (MenuItem item : menu.getItems()) {
               if (item.getId() == id) {
                   throw new Exception("ID already exists. Please use a unique ID.");
               }
           }
        
           String name = nameField.getText().trim();
           String category = categoryField.getText().trim();
        
           if (name.isEmpty() || category.isEmpty()) {
               throw new Exception("Name and Category cannot be empty.");
           }
           if (name.matches("\\d+") || category.matches("\\d+")) {
               throw new Exception("Name and Category cannot be numbers.");
           }
        
           double price = Double.parseDouble(priceField.getText().trim());
           if (price < 10.0 || price > 1000.0) {
               throw new Exception("Price must be between 10.0 and 1000.0");
           }
        
           List<String> ingredients = new ArrayList<>();
           String ingText = ingredientsField.getText().trim();
           if (!ingText.isEmpty()) {
               ingredients = new ArrayList<>(Arrays.asList(ingText.split(",")));
               for (int i = 0; i < ingredients.size(); i++) {
                   ingredients.set(i, ingredients.get(i).trim());
               }
           }
        
           MenuItem newItem = new MenuItem(id, name, category, price, ingredients);
           menu.addItem(newItem);
        
           JOptionPane.showMessageDialog(mainFrame, "Item added successfully!");
        
           // Reset fields
           idField.setText("");
           nameField.setText("");
           categoryField.setText("");
           priceField.setText("");
           ingredientsField.setText("");
        
       } catch (NumberFormatException ex) {
           JOptionPane.showMessageDialog(mainFrame, "ID and Price must be numeric.");
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(mainFrame, ex.getMessage());
       }
   });
    JButton backButton = new JButton("Back");
   backButton.addActionListener(e -> cardLayout.show(mainPanel, "MANAGER"));
    buttonPanel.add(addButton);
   buttonPanel.add(backButton);
   panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
 }
  private static JPanel createInventoryPanel() {
   InventoryUI inventoryUI = new InventoryUI(inventory);
   return inventoryUI.getContentPane();
 }
 private static JPanel createReservationPanel() {
   JPanel panel = new JPanel(new BorderLayout(10, 10));
   panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
   panel.setBackground(new Color(240, 248, 255));
  
   // Table View
   String[] columns = {"Table ID", "Capacity", "Status"};
   DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
   JTable tableView = new JTable(tableModel);
   JScrollPane tableScrollPane = new JScrollPane(tableView);
 
   // Method to refresh table view
   Runnable refreshTableView = () -> {
       tableModel.setRowCount(0);
       for (RestaurantTable t : tables) {
           tableModel.addRow(new Object[]{t.table_id, t.capacity, t.getStatus()});
       }
   };
   refreshTableView.run();
  
   panel.add(tableScrollPane, BorderLayout.CENTER);
  
   // Buttons
   JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));
 
   JButton btnReserve = new JButton("Make Reservation");
   JButton btnWalkIn = new JButton("Walk-in Allocation");
   JButton btnViewRes = new JButton("View Reservations");
   JButton btnFree = new JButton("Free a Table");
   JButton btnRefresh = new JButton("Refresh");
   JButton btnBack = new JButton("Back");
 
   buttonPanel.add(btnReserve);
   buttonPanel.add(btnWalkIn);
   buttonPanel.add(btnViewRes);
   buttonPanel.add(btnFree);
   buttonPanel.add(btnRefresh);
   buttonPanel.add(btnBack);
 
   panel.add(buttonPanel, BorderLayout.SOUTH);
 
   // Reservation Display
   JTextArea reservationArea = new JTextArea(15, 25);
   reservationArea.setEditable(false);
   reservationArea.setBorder(BorderFactory.createTitledBorder("Reservation Details"));
   panel.add(new JScrollPane(reservationArea), BorderLayout.EAST);
 
   // Button Actions
   btnReserve.addActionListener(e -> makeReservation(true, refreshTableView));
   btnWalkIn.addActionListener(e -> makeReservation(false, refreshTableView));
   btnViewRes.addActionListener(e -> viewReservations(reservationArea));
   btnFree.addActionListener(e -> {
       freeTable(refreshTableView);
   });
   btnRefresh.addActionListener(e -> refreshTableView.run());
   btnBack.addActionListener(e -> cardLayout.show(mainPanel, "ROLE_SELECTION"));
 
   return panel;
 }
 private static void makeReservation(boolean isReservation, Runnable refreshTableView) {
   try {
       String dt = isReservation ? JOptionPane.showInputDialog(mainFrame, "Enter Date & Time:") : "Walk-in";
       if (dt == null || (isReservation && dt.trim().isEmpty())) return;
     
       // Customer ID validation
       String cidStr = JOptionPane.showInputDialog(mainFrame, "Enter Customer ID:");
       if (cidStr == null) return;
       if (!cidStr.matches("\\d+")) {
           JOptionPane.showMessageDialog(mainFrame, "Customer ID must be a number!");
           return;
       }
       int cid = Integer.parseInt(cidStr);
       if (cid <= 0) {
           JOptionPane.showMessageDialog(mainFrame, "Customer ID must be a positive number!");
           return;
       }
     
       // Name validation
       String name = JOptionPane.showInputDialog(mainFrame, "Enter Customer Name:");
       if (name == null || name.trim().isEmpty()) return;
       if (name.matches("\\d+")) {
           JOptionPane.showMessageDialog(mainFrame, "Name cannot be all numbers!");
           return;
       }
     
       // Phone validation - must be 10 digits
       String phone = JOptionPane.showInputDialog(mainFrame, "Enter Phone (10 digits):");
       if (phone == null) return;
       phone = phone.trim();
       if (!phone.matches("\\d{10}")) {
           JOptionPane.showMessageDialog(mainFrame, "Phone number must be exactly 10 digits!");
           return;
       }
     
       // Email validation
       String email = JOptionPane.showInputDialog(mainFrame, "Enter Email:");
       if (email == null || email.trim().isEmpty()) return;
     
       // Seats validation
       String seatsStr = JOptionPane.showInputDialog(mainFrame, "Seats Needed:");
       if (seatsStr == null) return;
       if (!seatsStr.matches("\\d+")) {
           JOptionPane.showMessageDialog(mainFrame, "Seats must be a positive number!");
           return;
       }
       int seatsNeeded = Integer.parseInt(seatsStr);
       if (seatsNeeded <= 0) {
           JOptionPane.showMessageDialog(mainFrame, "Seats must be greater than zero!");
           return;
       }
     
       // Check available seats
       int totalAvailable = tables.stream()
               .filter(t -> t.isAvailable)
               .mapToInt(t -> t.capacity)
               .sum();
     
       if (seatsNeeded > totalAvailable) {
           JOptionPane.showMessageDialog(mainFrame, "Not enough seats available! Available: " + totalAvailable);
           return;
       }
     
       // Get available tables
       ArrayList<RestaurantTable> availableTables = new ArrayList<>();
       for (RestaurantTable t : tables) {
           if (t.isAvailable) availableTables.add(t);
       }
     
       ArrayList<RestaurantTable> best = getBestTableCombination(availableTables, seatsNeeded);
       if (best.isEmpty()) {
           JOptionPane.showMessageDialog(mainFrame, "Could not allocate tables!");
           return;
       }
     
       // Occupy the allocated tables
       for (RestaurantTable t : best) {
           t.occupyTable();
       }
     
       Customer c = new Customer(cid, name, phone, email);
       reservations.add(new Reservation(reservationId++, c, best, dt));
     
       JOptionPane.showMessageDialog(mainFrame, "Reservation confirmed!");
       refreshTableView.run();
   } catch (NumberFormatException e) {
       JOptionPane.showMessageDialog(mainFrame, "Invalid number format!");
   } catch (Exception e) {
       JOptionPane.showMessageDialog(mainFrame, "An error occurred: " + e.getMessage());
   }
 }
 private static void viewReservations(JTextArea reservationArea) {
   if (reservations.isEmpty()) {
       reservationArea.setText("No reservations found!");
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   for (Reservation r : reservations) {
       sb.append("\n--- Reservation ID: ").append(r.reservationId).append(" ---\n")
               .append("Customer: ").append(r.customer.name)
               .append(" (").append(r.customer.phone).append(")\n")
               .append("Tables: ");
       int totalSeats = 0;
       for (RestaurantTable t : r.allocatedTables) {
           sb.append(t.table_id).append("(").append(t.capacity).append(") ");
           totalSeats += t.capacity;
       }
       sb.append("\nTotal Seats: ").append(totalSeats)
               .append("\nDate & Time: ").append(r.dateTime)
               .append("\n-----------------------------\n");
   }
   reservationArea.setText(sb.toString());
 }
 private static void freeTable(Runnable refreshTableView) {
   String tidStr = JOptionPane.showInputDialog(mainFrame, "Enter Table ID to free:");
   if (tidStr == null) return;
 
   tidStr = tidStr.trim();
 
   // Validate that input is numeric
   if (!tidStr.matches("\\d+")) {
       JOptionPane.showMessageDialog(mainFrame, "Table ID must be a number!");
       return;
   }
 
   try {
       int tid = Integer.parseInt(tidStr);
       if (tid <= 0) {
           JOptionPane.showMessageDialog(mainFrame, "Table ID must be a positive number!");
           return;
       }
     
       if (tid > tables.size()) {
           JOptionPane.showMessageDialog(mainFrame, "Invalid Table ID! Maximum table ID is " + tables.size());
           return;
       }
     
       RestaurantTable table = tables.get(tid - 1);
       if (table.isAvailable) {
           JOptionPane.showMessageDialog(mainFrame, "Table " + tid + " is already free!");
           return;
       }
     
       table.freeTable();
       JOptionPane.showMessageDialog(mainFrame, "Table " + tid + " is now free.");
       refreshTableView.run();
   } catch (NumberFormatException e) {
       JOptionPane.showMessageDialog(mainFrame, "Invalid number format!");
   } catch (Exception e) {
       JOptionPane.showMessageDialog(mainFrame, "An error occurred: " + e.getMessage());
   }
 }
 private static ArrayList<RestaurantTable> getBestTableCombination(ArrayList<RestaurantTable> available, int seatsNeeded) {
   ArrayList<RestaurantTable> best = new ArrayList<>();
   int minTables = Integer.MAX_VALUE;
   int closestSeats = Integer.MAX_VALUE;
 
   int n = available.size();
   for (int mask = 1; mask < (1 << n); mask++) {
       ArrayList<RestaurantTable> combo = new ArrayList<>();
       int totalSeats = 0;
       for (int i = 0; i < n; i++) {
           if ((mask & (1 << i)) != 0) {
               combo.add(available.get(i));
               totalSeats += available.get(i).capacity;
           }
       }
       if (totalSeats >= seatsNeeded) {
           if (combo.size() < minTables || (combo.size() == minTables && totalSeats < closestSeats)) {
               minTables = combo.size();
               closestSeats = totalSeats;
               best = combo;
           }
       }
   }
   return best;
 }
 // ==================== REPORTS METHOD ====================
 private static void viewReports() {
   StringBuilder sb = new StringBuilder();
   sb.append("============ RESTAURANT REPORTS ============\n\n");
 
   sb.append("ORDERS:\n");
   sb.append("Total Orders: ").append(Main.orders.size()).append("\n");
   int pending = 0, confirmed = 0, preparing = 0, ready = 0, delivered = 0, cancelled = 0;
   for (Order order : Main.orders) {
       switch(order.getStatus()) {
           case PENDING: pending++; break;
           case CONFIRMED: confirmed++; break;
           case PREPARING: preparing++; break;
           case READY: ready++; break;
           case DELIVERED: delivered++; break;
           case CANCELLED: cancelled++; break;
       }
   }
   sb.append("  - Pending: ").append(pending).append("\n");
   sb.append("  - Confirmed: ").append(confirmed).append("\n");
   sb.append("  - Preparing: ").append(preparing).append("\n");
   sb.append("  - Ready: ").append(ready).append("\n");
   sb.append("  - Delivered: ").append(delivered).append("\n");
   sb.append("  - Cancelled: ").append(cancelled).append("\n\n");
 
   sb.append("BILLS:\n");
   sb.append("Total Bills: ").append(Main.bills.size()).append("\n");
   double totalRevenue = 0;
   for (Bill bill : Main.bills) {
       totalRevenue += bill.getTotal();
   }
   sb.append("Total Revenue: Rs.").append(String.format("%.2f", totalRevenue)).append("\n\n");
 
   sb.append("TABLES:\n");
   int available = 0, occupied = 0;
   for (RestaurantTable table : Main.tables) {
       if (table.isAvailable) available++;
       else occupied++;
   }
   sb.append("  - Available: ").append(available).append("\n");
   sb.append("  - Occupied: ").append(occupied).append("\n\n");
  
   // NEW: Employee statistics
   sb.append("EMPLOYEES:\n");
   sb.append("Total Employees: ").append(restaurant.getEmployees().size()).append("\n");
   int chefs = 0, waiters = 0, managers = 0;
   for (Employee emp : restaurant.getEmployees()) {
       switch(emp.getRole()) {
           case CHEF: chefs++; break;
           case WAITER: waiters++; break;
           case MANAGER: managers++; break;
       }
   }
   sb.append("  - Chefs: ").append(chefs).append("\n");
   sb.append("  - Waiters: ").append(waiters).append("\n");
   sb.append("  - Managers: ").append(managers).append("\n");
 
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(600, 450));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "Restaurant Reports", JOptionPane.INFORMATION_MESSAGE);
 }
 // ==================== CHEF ACTION METHODS ====================
 private static void viewAllOrdersChef() {
   if (Main.orders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No orders available!\nTotal orders in system: " + Main.orders.size(), "Chef Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   sb.append("============ ALL ORDERS ============\n");
   sb.append("Total Orders: ").append(Main.orders.size()).append("\n\n");
   for (Order order : Main.orders) {
       sb.append("Order #").append(order.getOrderId())
         .append(" | Table: ").append(order.getTableNo())
         .append(" | Status: ").append(order.getStatus())
         .append(" | Items: ").append(order.getItemCount()).append("\n");
   }
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(500, 300));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "All Orders", JOptionPane.INFORMATION_MESSAGE);
 }
 private static void updateOrderStatusChef() {
   if (Main.orders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No orders available!", "Chef Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   // Show current orders
   StringBuilder orderList = new StringBuilder();
   for (Order order : Main.orders) {
       orderList.append("Order #").append(order.getOrderId())
               .append(" | Table ").append(order.getTableNo())
               .append(" | Status: ").append(order.getStatus()).append("\n");
   }
 
   String orderIdStr = JOptionPane.showInputDialog(mainFrame,
       "Current Orders:\n" + orderList + "\nEnter Order ID to update:");
   if (orderIdStr == null) return;
 
   try {
       int orderId = Integer.parseInt(orderIdStr);
       Order order = null;
       for (Order o : Main.orders) {
           if (o.getOrderId() == orderId) {
               order = o;
               break;
           }
       }
     
       if (order == null) {
           JOptionPane.showMessageDialog(mainFrame, "Order not found!");
           return;
       }
     
       // Get valid next statuses for chef
       ArrayList<OrderStatus> validStatuses = new ArrayList<>();
       OrderStatus currentStatus = order.getStatus();
     
       if (currentStatus == OrderStatus.PENDING) {
           validStatuses.add(OrderStatus.CONFIRMED);
           validStatuses.add(OrderStatus.CANCELLED);
       } else if (currentStatus == OrderStatus.CONFIRMED) {
           validStatuses.add(OrderStatus.PREPARING);
           validStatuses.add(OrderStatus.CANCELLED);
       } else if (currentStatus == OrderStatus.PREPARING) {
           validStatuses.add(OrderStatus.READY);
           validStatuses.add(OrderStatus.CANCELLED);
       } else {
           JOptionPane.showMessageDialog(mainFrame, "Order is in " + currentStatus + " status. Cannot update from Chef dashboard.");
           return;
       }
     
       if (validStatuses.isEmpty()) {
           JOptionPane.showMessageDialog(mainFrame, "No valid status transitions available!");
           return;
       }
     
       OrderStatus[] statusArray = validStatuses.toArray(new OrderStatus[0]);
       OrderStatus newStatus = (OrderStatus) JOptionPane.showInputDialog(
           mainFrame,
           "Current Status: " + currentStatus + "\nSelect New Status:",
           "Change Status",
           JOptionPane.QUESTION_MESSAGE,
           null,
           statusArray,
           statusArray[0]
       );
     
       if (newStatus != null) {
           boolean changed = order.changeStatus(newStatus);
           if (changed) {
               JOptionPane.showMessageDialog(mainFrame, "Status updated to: " + newStatus);
           } else {
               JOptionPane.showMessageDialog(mainFrame, "Invalid status transition!");
           }
       }
     
   } catch (NumberFormatException ex) {
       JOptionPane.showMessageDialog(mainFrame, "Invalid Order ID!");
   }
 }
 private static void viewPendingOrdersChef() {
   ArrayList<Order> pendingOrders = new ArrayList<>();
   for (Order order : Main.orders) {
       if (order.getStatus() == OrderStatus.PENDING || order.getStatus() == OrderStatus.CONFIRMED || order.getStatus() == OrderStatus.PREPARING) {
           pendingOrders.add(order);
       }
   }
 
   if (pendingOrders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No pending orders!", "Chef Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   sb.append("============ PENDING ORDERS ============\n\n");
   for (Order order : pendingOrders) {
       sb.append("Order #").append(order.getOrderId())
         .append(" | Table: ").append(order.getTableNo())
         .append(" | Status: ").append(order.getStatus())
         .append("\nItems:\n");
       for (OrderItem item : order.getItems()) {
           sb.append("  - ").append(item).append("\n");
       }
       sb.append("\n");
   }
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(500, 400));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "Pending Orders", JOptionPane.INFORMATION_MESSAGE);
 }
 // ==================== WAITER ACTION METHODS ====================
 private static void viewReadyOrdersWaiter() {
   ArrayList<Order> readyOrders = new ArrayList<>();
   for (Order order : Main.orders) {
       if (order.getStatus() == OrderStatus.READY) {
           readyOrders.add(order);
       }
   }
 
   if (readyOrders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No ready orders!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   sb.append("============ READY ORDERS ============\n\n");
   for (Order order : readyOrders) {
       sb.append("Order #").append(order.getOrderId())
         .append(" | Table: ").append(order.getTableNo())
         .append(" | Items: ").append(order.getItemCount())
         .append("\nItems:\n");
       for (OrderItem item : order.getItems()) {
           sb.append("  - ").append(item).append("\n");
       }
       sb.append("\n");
   }
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(500, 400));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "Ready Orders", JOptionPane.INFORMATION_MESSAGE);
 }
 private static void markAsDeliveredWaiter() {
   ArrayList<Order> readyOrders = new ArrayList<>();
   for (Order order : Main.orders) {
       if (order.getStatus() == OrderStatus.READY) {
           readyOrders.add(order);
       }
   }
 
   if (readyOrders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No ready orders to deliver!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder orderList = new StringBuilder();
   orderList.append("============ READY ORDERS ============\n");
   for (Order order : readyOrders) {
       orderList.append("Order #").append(order.getOrderId())
               .append(" | Table ").append(order.getTableNo())
               .append(" | Items: ").append(order.getItemCount()).append("\n");
   }
 
   String orderIdStr = JOptionPane.showInputDialog(mainFrame,
       orderList + "\nEnter Order ID to mark as delivered:");
   if (orderIdStr == null) return;
 
   try {
       int orderId = Integer.parseInt(orderIdStr);
       Order order = null;
       for (Order o : Main.orders) {
           if (o.getOrderId() == orderId && o.getStatus() == OrderStatus.READY) {
               order = o;
               break;
           }
       }
     
       if (order == null) {
           JOptionPane.showMessageDialog(mainFrame, "Order not found or not ready!");
           return;
       }
     
       boolean changed = order.changeStatus(OrderStatus.DELIVERED);
       if (changed) {
           JOptionPane.showMessageDialog(mainFrame, "Order marked as delivered!");
       } else {
           JOptionPane.showMessageDialog(mainFrame, "Failed to update status!");
       }
     
   } catch (NumberFormatException ex) {
       JOptionPane.showMessageDialog(mainFrame, "Invalid Order ID!");
   }
 }
 private static void generateBillWaiter() {
   if (Main.orders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No orders available!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   // Find delivered orders
   ArrayList<Order> deliveredOrders = new ArrayList<>();
   for (Order order : Main.orders) {
       if (order.getStatus() == OrderStatus.DELIVERED) {
           deliveredOrders.add(order);
       }
   }
 
   if (deliveredOrders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No delivered orders available for billing!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder orderList = new StringBuilder();
   orderList.append("============ DELIVERED ORDERS ============\n");
   for (Order order : deliveredOrders) {
       orderList.append("Order #").append(order.getOrderId())
               .append(" | Table ").append(order.getTableNo())
               .append(" | Total: Rs.").append(String.format("%.2f", order.calculateTotal())).append("\n");
   }
 
   String orderIdStr = JOptionPane.showInputDialog(mainFrame,
       orderList + "\nEnter Order ID to generate bill:");
   if (orderIdStr == null) return;
 
   try {
       int orderId = Integer.parseInt(orderIdStr);
       Order order = null;
       for (Order o : Main.orders) {
           if (o.getOrderId() == orderId && o.getStatus() == OrderStatus.DELIVERED) {
               order = o;
               break;
           }
       }
     
       if (order == null) {
           JOptionPane.showMessageDialog(mainFrame, "Order not found or not delivered!");
           return;
       }
     
       Bill bill = new Bill(order);
       Main.bills.add(bill);
      
       // Create payment for the bill
       Payment payment = new Payment(bill);
       Main.payments.add(payment);
      
       JOptionPane.showMessageDialog(mainFrame, "Bill generated successfully!\nBill ID: " + bill.getBillId() + "\nPayment Status: PENDING");
     
   } catch (Exception ex) {
       JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage());
   }
 }
 private static void viewBillsWaiter1() {
   if (Main.bills.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No bills available!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   sb.append("============ ALL BILLS ============\n\n");
   for (Bill bill : Main.bills) {
       // Find payment for this bill
       Payment payment = null;
       for (Payment p : Main.payments) {
           if (p.getBill().getBillId() == bill.getBillId()) {
               payment = p;
               break;
           }
       }
      
       String paymentStatus = payment != null ? payment.getStatus().toString() : "NO PAYMENT";
      
       sb.append("Bill #").append(bill.getBillId())
         .append(" | Order #").append(bill.getOrder().getOrderId())
         .append(" | Table ").append(bill.getOrder().getTableNo())
         .append(" | Total: Rs.").append(String.format("%.2f", bill.getTotal()))
         .append(" | Payment: ").append(paymentStatus).append("\n");
   }
 
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(700, 300));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "All Bills", JOptionPane.INFORMATION_MESSAGE);
 }
  // NEW: Process Payment method
 private static void processPayment() {
   if (Main.bills.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No bills available!", "Payment", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
  
   // Find unpaid bills
   ArrayList<Bill> unpaidBills = new ArrayList<>();
   for (Bill bill : Main.bills) {
       Payment payment = null;
       for (Payment p : Main.payments) {
           if (p.getBill().getBillId() == bill.getBillId()) {
               payment = p;
               break;
           }
       }
       if (payment != null && payment.getStatus() == PaymentStatus.UNPAID) {
           unpaidBills.add(bill);
       }
   }
  
   if (unpaidBills.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No unpaid bills!", "Payment", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
  
   StringBuilder billList = new StringBuilder();
   billList.append("============ UNPAID BILLS ============\n");
   for (Bill bill : unpaidBills) {
       billList.append("Bill #").append(bill.getBillId())
               .append(" | Order #").append(bill.getOrder().getOrderId())
               .append(" | Table ").append(bill.getOrder().getTableNo())
               .append(" | Total: Rs.").append(String.format("%.2f", bill.getTotal())).append("\n");
   }
  
   String billIdStr = JOptionPane.showInputDialog(mainFrame,
       billList + "\nEnter Bill ID to process payment:");
   if (billIdStr == null) return;
  
   try {
       int billId = Integer.parseInt(billIdStr);
       Bill bill = null;
       for (Bill b : unpaidBills) {
           if (b.getBillId() == billId) {
               bill = b;
               break;
           }
       }
      
       if (bill == null) {
           JOptionPane.showMessageDialog(mainFrame, "Bill not found!");
           return;
       }
      
       // Find payment for this bill
       Payment payment = null;
       for (Payment p : Main.payments) {
           if (p.getBill().getBillId() == bill.getBillId()) {
               payment = p;
               break;
           }
       }
      
       if (payment == null) {
           JOptionPane.showMessageDialog(mainFrame, "Payment record not found!");
           return;
       }
      
       // Select payment method
       PaymentMethod[] methods = PaymentMethod.values();
       PaymentMethod method = (PaymentMethod) JOptionPane.showInputDialog(
           mainFrame,
           "Select Payment Method:",
           "Payment Method",
           JOptionPane.QUESTION_MESSAGE,
           null,
           methods,
           methods[0]
       );
      
       if (method == null) return;
      
       // Enter amount
       String amountStr = JOptionPane.showInputDialog(mainFrame,
           "Bill Total: Rs." + String.format("%.2f", bill.getTotal()) +
           "\nEnter Payment Amount:");
       if (amountStr == null) return;
      
       double amount = Double.parseDouble(amountStr);
      
       boolean isPaid = payment.makePayment(method, amount);
      
       if (isPaid) {
           JOptionPane.showMessageDialog(mainFrame,
               "✅ Payment Successful!\nBill #" + billId + " is now PAID");
       } else {
           double remaining = payment.getRemainingBalance();
           JOptionPane.showMessageDialog(mainFrame,
               "Partial payment received.\nRemaining: Rs." + String.format("%.2f", remaining));
       }
      
   } catch (NumberFormatException ex) {
       JOptionPane.showMessageDialog(mainFrame, "Invalid number format!");
   } catch (Exception ex) {
       JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage());
   }
 }
 private static void generateBillWaiter1() {
   if (Main.orders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No orders available!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   // Find delivered orders
   ArrayList<Order> deliveredOrders = new ArrayList<>();
   for (Order order : Main.orders) {
       if (order.getStatus() == OrderStatus.DELIVERED) {
           deliveredOrders.add(order);
       }
   }
 
   if (deliveredOrders.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No delivered orders available for billing!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder orderList = new StringBuilder();
   orderList.append("============ DELIVERED ORDERS ============\n");
   for (Order order : deliveredOrders) {
       orderList.append("Order #").append(order.getOrderId())
               .append(" | Table ").append(order.getTableNo())
               .append(" | Total: Rs.").append(String.format("%.2f", order.calculateTotal())).append("\n");
   }
 
   String orderIdStr = JOptionPane.showInputDialog(mainFrame,
       orderList + "\nEnter Order ID to generate bill:");
   if (orderIdStr == null) return;
 
   try {
       int orderId = Integer.parseInt(orderIdStr);
       Order order = null;
       for (Order o : Main.orders) {
           if (o.getOrderId() == orderId && o.getStatus() == OrderStatus.DELIVERED) {
               order = o;
               break;
           }
       }
     
       if (order == null) {
           JOptionPane.showMessageDialog(mainFrame, "Order not found or not delivered!");
           return;
       }
     
       Bill bill = new Bill(order);
       Main.bills.add(bill);
      
       // Create payment for the bill
       Payment payment = new Payment(bill);
       Main.payments.add(payment);
      
       JOptionPane.showMessageDialog(mainFrame, "Bill generated successfully!\nBill ID: " + bill.getBillId() + "\nPayment Status: PENDING");
     
   } catch (Exception ex) {
       JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage());
   }
 }
 private static void viewBillsWaiter() {
   if (Main.bills.isEmpty()) {
       JOptionPane.showMessageDialog(mainFrame, "No bills available!", "Waiter Dashboard", JOptionPane.INFORMATION_MESSAGE);
       return;
   }
 
   StringBuilder sb = new StringBuilder();
   sb.append("============ ALL BILLS ============\n\n");
   for (Bill bill : Main.bills) {
       // Find payment for this bill
       Payment payment = null;
       for (Payment p : Main.payments) {
           if (p.getBill().getBillId() == bill.getBillId()) {
               payment = p;
               break;
           }
       }
      
       String paymentStatus = payment != null ? payment.getStatus().toString() : "NO PAYMENT";
      
       sb.append("Bill #").append(bill.getBillId())
         .append(" | Order #").append(bill.getOrder().getOrderId())
         .append(" | Table ").append(bill.getOrder().getTableNo())
         .append(" | Total: Rs.").append(String.format("%.2f", bill.getTotal()))
         .append(" | Payment: ").append(paymentStatus).append("\n");
   }
 
   JTextArea textArea = new JTextArea(sb.toString());
   textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
   JScrollPane scrollPane = new JScrollPane(textArea);
   scrollPane.setPreferredSize(new Dimension(700, 300));
   JOptionPane.showMessageDialog(mainFrame, scrollPane, "All Bills", JOptionPane.INFORMATION_MESSAGE);
 }
 // ==================== CHEF PANEL ====================
 private static JPanel createChefPanel() {
   JPanel panel = new JPanel();
   panel.setBackground(new Color(240, 248, 255));
   panel.setLayout(new BorderLayout());
 
   JLabel label = new JLabel("👨‍🍳 Chef Dashboard", SwingConstants.CENTER);
   label.setFont(new Font("Serif", Font.BOLD, 30));
   panel.add(label, BorderLayout.NORTH);
 
   JPanel buttonPanel = new JPanel();
   buttonPanel.setBackground(new Color(240, 248, 255));
   buttonPanel.setLayout(new GridLayout(2, 2, 15, 15));
   buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
 
   JButton viewOrdersBtn = new JButton("View Orders");
   JButton updateStatusBtn = new JButton("Update Order Status");
   JButton viewPendingBtn = new JButton("View Pending Orders");
   JButton backBtn = new JButton("Back");
 
   buttonPanel.add(viewOrdersBtn);
   buttonPanel.add(updateStatusBtn);
   buttonPanel.add(viewPendingBtn);
   buttonPanel.add(backBtn);
 
   viewOrdersBtn.addActionListener(e -> viewAllOrdersChef());
   updateStatusBtn.addActionListener(e -> updateOrderStatusChef());
   viewPendingBtn.addActionListener(e -> viewPendingOrdersChef());
 
   backBtn.addActionListener(e -> cardLayout.show(mainPanel, "ROLE_SELECTION"));
 
   panel.add(buttonPanel, BorderLayout.CENTER);
   return panel;
 }
 // ==================== WAITER PANEL ====================
 private static JPanel createWaiterPanel() {
   JPanel panel = new JPanel();
   panel.setBackground(new Color(255, 250, 240));
   panel.setLayout(new BorderLayout());
 
   JLabel label = new JLabel("👨‍💼 Waiter Dashboard", SwingConstants.CENTER);
   label.setFont(new Font("Serif", Font.BOLD, 30));
   panel.add(label, BorderLayout.NORTH);
 
   JPanel buttonPanel = new JPanel();
   buttonPanel.setBackground(new Color(255, 250, 240));
   buttonPanel.setLayout(new GridLayout(3, 3, 15, 15)); // Changed to 3x3 grid
   buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
 
   JButton createOrderBtn = new JButton("Create Order");
   JButton viewReadyBtn = new JButton("View Ready Orders");
   JButton markDeliveredBtn = new JButton("Mark as Delivered");
   JButton generateBillBtn = new JButton("Generate Bill");
   JButton viewBillsBtn = new JButton("View Bills");
   JButton processPaymentBtn = new JButton("Process Payment"); // NEW
   JButton backBtn = new JButton("Back");
 
   buttonPanel.add(createOrderBtn);
   buttonPanel.add(viewReadyBtn);
   buttonPanel.add(markDeliveredBtn);
   buttonPanel.add(generateBillBtn);
   buttonPanel.add(viewBillsBtn);
   buttonPanel.add(processPaymentBtn); // NEW
   buttonPanel.add(backBtn);
   buttonPanel.add(new JLabel()); // Empty space
   buttonPanel.add(new JLabel()); // Empty space
 
   createOrderBtn.addActionListener(e -> cardLayout.show(mainPanel, "ORDER_MANAGEMENT"));
   viewReadyBtn.addActionListener(e -> viewReadyOrdersWaiter());
   markDeliveredBtn.addActionListener(e -> markAsDeliveredWaiter());
   generateBillBtn.addActionListener(e -> generateBillWaiter());
   viewBillsBtn.addActionListener(e -> viewBillsWaiter1());
   processPaymentBtn.addActionListener(e -> processPayment()); // NEW
 
   backBtn.addActionListener(e -> cardLayout.show(mainPanel, "ROLE_SELECTION"));
 
   panel.add(buttonPanel, BorderLayout.CENTER);
   return panel;
 }
 // ==================== ORDER MANAGEMENT PANEL ====================
 private static JPanel createOrderManagementPanel() {
   JPanel panel = new JPanel(new BorderLayout(10, 10));
   panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
   JLabel titleLabel = new JLabel("Order Management", JLabel.CENTER);
   titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
   panel.add(titleLabel, BorderLayout.NORTH);
 
   // Menu display
   String[] columns = {"ID", "Name", "Category", "Price"};
   DefaultTableModel menuModel = new DefaultTableModel(columns, 0);
   JTable menuTable = new JTable(menuModel);
   menuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
 
   Runnable refreshMenuTable = () -> {
       menuModel.setRowCount(0);
       for (MenuItem item : menu.getItems()) {
           if (item.isAvailable()) {
               menuModel.addRow(new Object[]{
                   item.getId(),
                   item.getName(),
                   item.getCategory(),
                   item.getPrice()
               });
           }
       }
   };
   refreshMenuTable.run();
 
   JScrollPane menuScrollPane = new JScrollPane(menuTable);
   menuScrollPane.setBorder(BorderFactory.createTitledBorder("Available Menu Items"));
   panel.add(menuScrollPane, BorderLayout.CENTER);
 
   // Buttons panel
   JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));
 
   JButton addToOrderBtn = new JButton("Add to Order");
   JButton createOrderBtn = new JButton("Create New Order");
   JButton finishOrderBtn = new JButton("Finish Order");
   JButton viewCurrentBtn = new JButton("View Current Items");
   JButton refreshBtn = new JButton("Refresh Menu");
   JButton backBtn = new JButton("Back to Waiter");
 
   buttonPanel.add(addToOrderBtn);
   buttonPanel.add(createOrderBtn);
   buttonPanel.add(finishOrderBtn);
   buttonPanel.add(viewCurrentBtn);
   buttonPanel.add(refreshBtn);
   buttonPanel.add(backBtn);
 
   panel.add(buttonPanel, BorderLayout.SOUTH);
 
   // Store current order being created
   final Order[] currentOrder = {null};
 
   createOrderBtn.addActionListener(e -> {
       String tableStr = JOptionPane.showInputDialog(mainFrame, "Enter Table Number:");
       if (tableStr != null && !tableStr.trim().isEmpty()) {
           try {
               int tableNo = Integer.parseInt(tableStr);
               currentOrder[0] = new Order(tableNo);
               JOptionPane.showMessageDialog(mainFrame, "New order created for Table " + tableNo + "\nOrder ID: " + currentOrder[0].getOrderId());
           } catch (NumberFormatException ex) {
               JOptionPane.showMessageDialog(mainFrame, "Invalid table number!");
           }
       }
   });
 
   addToOrderBtn.addActionListener(e -> {
       if (currentOrder[0] == null) {
           JOptionPane.showMessageDialog(mainFrame, "Please create an order first!");
           return;
       }
     
       int selectedRow = menuTable.getSelectedRow();
       if (selectedRow < 0) {
           JOptionPane.showMessageDialog(mainFrame, "Please select an item from the menu!");
           return;
       }
     
       int itemId = (Integer) menuModel.getValueAt(selectedRow, 0);
       String itemName = (String) menuModel.getValueAt(selectedRow, 1);
       double price = (Double) menuModel.getValueAt(selectedRow, 3);
     
       String qtyStr = JOptionPane.showInputDialog(mainFrame, "Enter Quantity for " + itemName + ":");
       if (qtyStr == null) return;
     
       try {
           int qty = Integer.parseInt(qtyStr);
           if (qty <= 0) {
               JOptionPane.showMessageDialog(mainFrame, "Quantity must be positive!");
               return;
           }
         
           OrderItem item = new OrderItem(itemName, price, qty);
           currentOrder[0].addItem(item);
           JOptionPane.showMessageDialog(mainFrame, "Item added to order!");
         
       } catch (NumberFormatException ex) {
           JOptionPane.showMessageDialog(mainFrame, "Invalid quantity!");
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage());
       }
   });
 
   viewCurrentBtn.addActionListener(e -> {
       if (currentOrder[0] == null || currentOrder[0].getItems().isEmpty()) {
           JOptionPane.showMessageDialog(mainFrame, "No items in current order!");
           return;
       }
     
       StringBuilder sb = new StringBuilder();
       sb.append("Order #").append(currentOrder[0].getOrderId())
         .append(" | Table: ").append(currentOrder[0].getTableNo())
         .append(" | Status: ").append(currentOrder[0].getStatus())
         .append("\n\nItems:\n");
       for (OrderItem item : currentOrder[0].getItems()) {
           sb.append(item).append("\n");
       }
       sb.append("\nSubtotal: Rs.").append(String.format("%.2f", currentOrder[0].calculateSubtotal()));
       sb.append("\nTotal: Rs.").append(String.format("%.2f", currentOrder[0].calculateTotal()));
     
       JTextArea textArea = new JTextArea(sb.toString());
       textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
       JScrollPane scrollPane = new JScrollPane(textArea);
       scrollPane.setPreferredSize(new Dimension(500, 300));
       JOptionPane.showMessageDialog(mainFrame, scrollPane, "Current Order", JOptionPane.INFORMATION_MESSAGE);
   });
 
   finishOrderBtn.addActionListener(e -> {
       if (currentOrder[0] == null) {
           JOptionPane.showMessageDialog(mainFrame, "No order to finish!");
           return;
       }
     
       if (currentOrder[0].getItems().isEmpty()) {
           JOptionPane.showMessageDialog(mainFrame, "Cannot submit empty order!");
           return;
       }
     
       Main.orders.add(currentOrder[0]);
       JOptionPane.showMessageDialog(mainFrame, "Order submitted successfully!\nOrder ID: " + currentOrder[0].getOrderId() +
           "\nTotal Orders in System: " + Main.orders.size());
       currentOrder[0] = null;
   });
 
   refreshBtn.addActionListener(e -> refreshMenuTable.run());
   backBtn.addActionListener(e -> cardLayout.show(mainPanel, "WAITER"));
 
   return panel;
 }
}
// ==================== EMPLOYEE CLASSES (NEW) ====================
abstract class Employee {
 protected int id;
 protected String name;
 protected EmployeeRole role;
 private static int counter = 1;
 public Employee(String name, EmployeeRole role) {
     this.id = counter++;
     this.name = name;
     this.role = role;
 }
 public int getId() { return id; }
 public String getName() { return name; }
 public EmployeeRole getRole() { return role; }
 public abstract String getAction();
}
class Chef extends Employee {
 public Chef(String name) { super(name, EmployeeRole.CHEF); }
 public String getAction() { return "👨‍🍳 Preparing orders"; }
}
class Waiter extends Employee {
 public Waiter(String name) { super(name, EmployeeRole.WAITER); }
 public String getAction() { return "🍽 Serving customers"; }
}
class Manager extends Employee {
 public Manager(String name) { super(name, EmployeeRole.MANAGER); }
 public String getAction() { return "🧾 Overseeing restaurant operations"; }
}
// ==================== EMPLOYEE ROLE ENUM (NEW) ====================
enum EmployeeRole { CHEF, WAITER, MANAGER }
// ==================== RESTAURANT CLASS (NEW) ====================
class Restaurant {
 String name;
 ArrayList<Employee> employees = new ArrayList<>();
 public Restaurant(String name) { this.name = name; }
 public void addEmployee(Employee e) { employees.add(e); }
 public ArrayList<Employee> getEmployees() { return employees; }
 public Employee findEmployee(int id) {
     for (Employee e : employees)
         if (e.getId() == id) return e;
     return null;
 }
}
// ==================== EXISTING CLASSES ====================
class Menu {
 private List<MenuItem> items = new ArrayList<>(); // Changed from static
  public void addItem(MenuItem item) {
     items.add(item);
 }
  public List<MenuItem> getItems(){
     return items;
 }
  public List<MenuItem> searchByName(String name) {
     return items.stream()
             .filter(i -> i.getName().toLowerCase().contains(name.toLowerCase()))
             .toList();
 }
  public List<MenuItem> filterByCategory(String category) {
     return items.stream()
             .filter(i -> i.getCategory().equalsIgnoreCase(category))
             .toList();
 }
  public List<MenuItem> filterByAvailability(boolean available) {
     return items.stream()
             .filter(i -> i.isAvailable() == available)
             .toList();
 }
}
class MenuItem {
 private int id;
 private String name;
 private String category;
 private double price;
 private boolean available;
 private List<String> ingredients;
  public MenuItem(int id, String name, String category, double price, List<String> ingredients) {
     this.id = id;
     this.name = name;
     this.category = category;
     this.price = price;
     this.available = true;
     this.ingredients = ingredients;
 }
  public void toggleAvailability() {
     available = !available;
 }
  public int getId() { return id; }
 public String getName() { return name; }
 public String getCategory() { return category; }
 public boolean isAvailable() { return available; }
 public double getPrice() { return price; }
}
class InventoryUI {
 private Inventory inventory;
 private JTable ingredientTable;
 private DefaultTableModel tableModel;
 private JPanel contentPanel;
  private void restockIngredient() {
     List<Ingredient> allIngredients = inventory.getAllIngredients();
     if (allIngredients.isEmpty()) {
         JOptionPane.showMessageDialog(Main.mainFrame, "No ingredients available to restock.");
         return;
     }
     String[] names = allIngredients.stream().map(Ingredient::getName).toArray(String[]::new);
     JComboBox<String> ingredientDropdown = new JComboBox<>(names);
     JTextField quantityField = new JTextField();
     Object[] fields = {
         "Select Ingredient:", ingredientDropdown,
         "Quantity to add:", quantityField
     };
     int option = JOptionPane.showConfirmDialog(Main.mainFrame, fields, "Restock Ingredient", JOptionPane.OK_CANCEL_OPTION);
     if (option == JOptionPane.OK_OPTION) {
         try {
             String selectedName = (String) ingredientDropdown.getSelectedItem();
             double addQuantity = Double.parseDouble(quantityField.getText().trim());
             if (addQuantity <= 0) throw new Exception("Quantity must be positive.");
             Ingredient ing = inventory.getIngredient(selectedName);
             double newQuantity = ing.getQuantity() + addQuantity;
             if (newQuantity > ing.getThreshold()) {
                 throw new Exception("Cannot restock. Quantity exceeds threshold of " + ing.getThreshold());
             }
             ing.setQuantity(newQuantity);
             JOptionPane.showMessageDialog(Main.mainFrame, "Ingredient restocked successfully!");
             refreshTable();
         } catch (NumberFormatException ex) {
             JOptionPane.showMessageDialog(Main.mainFrame, "Quantity must be numeric.");
         } catch (Exception ex) {
             JOptionPane.showMessageDialog(Main.mainFrame, ex.getMessage());
         }
     }
 }
  private void deleteIngredient() {
     int selectedRow = ingredientTable.getSelectedRow();
     if (selectedRow >= 0) {
         String ingredientName = (String) tableModel.getValueAt(selectedRow, 0);
         int confirm = JOptionPane.showConfirmDialog(Main.mainFrame,
                 "Are you sure you want to delete '" + ingredientName + "'?",
                 "Confirm Deletion", JOptionPane.YES_NO_OPTION);
         if (confirm == JOptionPane.YES_OPTION) {
             inventory.ingredients.remove(ingredientName);
             refreshTable();
             JOptionPane.showMessageDialog(Main.mainFrame, "Ingredient deleted successfully!");
         }
     } else {
         JOptionPane.showMessageDialog(Main.mainFrame, "Please select an ingredient to delete.");
     }
 }
  public InventoryUI(Inventory inventory) {
     this.inventory = inventory;
     this.contentPanel = new JPanel(new BorderLayout(10, 10));
    
     String[] columnNames = {"Name", "Quantity", "Threshold", "Unit"};
     tableModel = new DefaultTableModel(columnNames, 0);
     ingredientTable = new JTable(tableModel);
     ingredientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
     JScrollPane scrollPane = new JScrollPane(ingredientTable);
     contentPanel.add(scrollPane, BorderLayout.CENTER);
    
     JPanel buttonPanel = new JPanel();
     JButton addButton = new JButton("Add Ingredient");
     addButton.addActionListener(e -> inventory.addIngredientGUI(null));
    
     JButton viewButton = new JButton("View Ingredients");
     viewButton.addActionListener(e -> refreshTable());
    
     JButton restockButton = new JButton("Restock Ingredient");
     restockButton.addActionListener(e -> restockIngredient());
    
     JButton deleteButton = new JButton("Delete Ingredient");
     deleteButton.addActionListener(e -> deleteIngredient());
    
     buttonPanel.add(addButton);
     buttonPanel.add(viewButton);
     buttonPanel.add(restockButton);
     buttonPanel.add(deleteButton);
     contentPanel.add(buttonPanel, BorderLayout.SOUTH);
    
     refreshTable();
    
     JButton backButton = new JButton("Back");
     backButton.addActionListener(e -> Main.cardLayout.show(Main.mainPanel, "MANAGER"));
     buttonPanel.add(backButton);
 }
  public JPanel getContentPane() {
     return contentPanel;
 }
  private void refreshTable() {
     tableModel.setRowCount(0);
     List<Ingredient> ingredients = inventory.getAllIngredients();
     for (Ingredient ing : ingredients) {
         tableModel.addRow(new Object[]{
                 ing.getName(),
                 ing.getQuantity(),
                 ing.getThreshold(),
                 ing.getUnit()
         });
     }
 }
}
class Inventory {
 public Map<String, Ingredient> ingredients = new HashMap<>();
  public void alertLowStock() {
     for (Ingredient ing : ingredients.values()) {
         if (ing.isLowStock()) {
             System.out.println("⚠️ Low stock: " + ing.getName());
         }
     }
 }
  public void addIngredientGUI(JDialog parent) {
     JTextField nameField = new JTextField();
     JTextField quantityField = new JTextField();
     JTextField thresholdField = new JTextField();
     JTextField unitField = new JTextField();
     boolean adding = true;
    
     while (adding) {
         Object[] fields = {
             "Name:", nameField,
             "Quantity:", quantityField,
             "Threshold:", thresholdField,
             "Unit:", unitField
         };
         int option = JOptionPane.showConfirmDialog(parent, fields, "Add New Ingredient", JOptionPane.OK_CANCEL_OPTION);
         if (option != JOptionPane.OK_OPTION) {
             break;
         }
         try {
             String name = nameField.getText().trim();
             if (name.isEmpty() || name.matches("\\d+")) {
                 throw new Exception("Name must be non-empty and non-numeric.");
             }
             if (ingredients.containsKey(name)) {
                 throw new Exception("Ingredient already exists.");
             }
             double quantity = Double.parseDouble(quantityField.getText().trim());
             double threshold = Double.parseDouble(thresholdField.getText().trim());
             String unit = unitField.getText().trim();
             if (unit.isEmpty()) throw new Exception("Unit cannot be empty.");
             if (quantity >= threshold) {
                 throw new Exception("Quantity must be less than threshold.");
             }
             Ingredient ing = new Ingredient(name, quantity, unit, threshold);
             ingredients.put(name, ing);
            
             int nextOption = JOptionPane.showOptionDialog(parent,
                     "Ingredient added successfully! What next?",
                     "Add Ingredient",
                     JOptionPane.YES_NO_OPTION,
                     JOptionPane.INFORMATION_MESSAGE,
                     null,
                     new String[]{"Add Another Ingredient", "Back"},
                     "Add Another Ingredient");
             if (nextOption == JOptionPane.YES_OPTION) {
                 nameField.setText("");
                 quantityField.setText("");
                 thresholdField.setText("");
                 unitField.setText("");
             } else {
                 adding = false;
             }
         } catch (NumberFormatException ex) {
             JOptionPane.showMessageDialog(parent, "Quantity and Threshold must be numeric.");
         } catch (Exception ex) {
             JOptionPane.showMessageDialog(parent, ex.getMessage());
         }
     }
 }
  public Ingredient getIngredient(String name) {
     return ingredients.get(name);
 }
  public List<Ingredient> getAllIngredients() {
     return new ArrayList<>(ingredients.values());
 }
}
class Ingredient {
 private String name;
 private double quantity;
 private double threshold;
 private String unit;
  public String getName() { return name; }
 public double getQuantity() { return quantity; }
 public void setQuantity(double quantity) { this.quantity = quantity; }
 public double getThreshold() { return threshold; }
 public String getUnit() { return unit; }
  public Ingredient() {}
  public Ingredient(String name, double quantity, String unit, double threshold) {
     this.name = name;
     this.quantity = quantity;
     this.unit = unit;
     this.threshold = threshold;
 }
  public void consume(double amount) {
     if (amount > quantity)
         throw new IllegalArgumentException("Insufficient stock for " + name);
     quantity -= amount;
 }
  public boolean isLowStock() {
     return quantity < threshold;
 }
}
class Customer {
 int customerId;
 String name;
 String phone;
 String email;
  Customer(int id, String name, String phone, String email) {
     this.customerId = id;
     this.name = name;
     this.phone = phone;
     this.email = email;
 }
}
class RestaurantTable {
 int table_id;
 int capacity;
 boolean isAvailable;
  RestaurantTable(int id, int cap) {
     this.table_id = id;
     this.capacity = cap;
     this.isAvailable = true;
 }
  void occupyTable() { isAvailable = false; }
 void freeTable() { isAvailable = true; }
 String getStatus() { return isAvailable ? "Available" : "Occupied"; }
}
class Reservation {
 int reservationId;
 Customer customer;
 ArrayList<RestaurantTable> allocatedTables;
 String dateTime;
  Reservation(int id, Customer c, ArrayList<RestaurantTable> tables, String dt) {
     this.reservationId = id;
     this.customer = c;
     this.allocatedTables = tables;
     this.dateTime = dt;
 }
}
// ==================== ORDER MANAGEMENT ENUMS ====================
enum OrderStatus {
 PENDING, CONFIRMED, PREPARING, READY, DELIVERED, CANCELLED
}
enum PaymentStatus {
 UNPAID, PAID, REFUNDED, PARTIALLY_REFUNDED
}
enum PaymentMethod {
 CASH, CARD, UPI, WALLET
}
// ==================== ORDER ITEM CLASS ====================
class OrderItem {
 private static int counter = 1;
 private int itemId;
 private String itemName;
 private double price;
 private int quantity;
  public OrderItem(String name, double price, int qty) {
     if (price <= 0 || qty <= 0) {
         throw new IllegalArgumentException("Invalid price or quantity");
     }
     this.itemId = counter++;
     this.itemName = name;
     this.price = price;
     this.quantity = qty;
 }
  public double getSubtotal() {
     return price * quantity;
 }
  public void updateQuantity(int newQty) {
     if (newQty <= 0) {
         throw new IllegalArgumentException("Quantity must be positive");
     }
     this.quantity = newQty;
 }
  public int getItemId() { return itemId; }
 public String getItemName() { return itemName; }
 public double getPrice() { return price; }
 public int getQuantity() { return quantity; }
  @Override
 public String toString() {
     return itemName + " x" + quantity + " @ Rs." + price + " = Rs." + getSubtotal();
 }
}
// ==================== ORDER CLASS ====================
class Order {
 private static int counter = 1;
 private int orderId;
 private int tableNo;
 private LocalDateTime time;
 private OrderStatus status;
 private ArrayList<OrderItem> items;
 private double discount;
 private double tax;
  public Order(int table) {
     this.orderId = counter++;
     this.tableNo = table;
     this.time = LocalDateTime.now();
     this.status = OrderStatus.PENDING;
     this.items = new ArrayList<>();
     this.discount = 0.0;
     this.tax = 5.0;
 }
  public void addItem(OrderItem item) {
     if (status == OrderStatus.CANCELLED || status == OrderStatus.DELIVERED) {
         throw new IllegalStateException("Cannot modify order");
     }
     items.add(item);
 }
  public boolean removeItem(int itemId) {
     if (status == OrderStatus.CANCELLED || status == OrderStatus.DELIVERED) {
         throw new IllegalStateException("Cannot modify order");
     }
     for (int i = 0; i < items.size(); i++) {
         if (items.get(i).getItemId() == itemId) {
             items.remove(i);
             return true;
         }
     }
     return false;
 }
  public double calculateSubtotal() {
     double total = 0;
     for (int i = 0; i < items.size(); i++) {
         total = total + items.get(i).getSubtotal();
     }
     return total;
 }
  public double calculateDiscount() {
     return calculateSubtotal() * (discount / 100.0);
 }
  public double calculateTax() {
     double subtotal = calculateSubtotal();
     double afterDiscount = subtotal - calculateDiscount();
     return afterDiscount * (tax / 100.0);
 }
  public double calculateTotal() {
     double subtotal = calculateSubtotal();
     double discountAmt = calculateDiscount();
     double taxAmt = calculateTax();
     return subtotal - discountAmt + taxAmt;
 }
  public boolean changeStatus(OrderStatus newStatus) {
     if (status == OrderStatus.PENDING) {
         if (newStatus == OrderStatus.CONFIRMED || newStatus == OrderStatus.CANCELLED) {
             status = newStatus;
             return true;
         }
     }
     else if (status == OrderStatus.CONFIRMED) {
         if (newStatus == OrderStatus.PREPARING || newStatus == OrderStatus.CANCELLED) {
             status = newStatus;
             return true;
         }
     }
     else if (status == OrderStatus.PREPARING) {
         if (newStatus == OrderStatus.READY || newStatus == OrderStatus.CANCELLED) {
             status = newStatus;
             return true;
         }
     }
     else if (status == OrderStatus.READY) {
         if (newStatus == OrderStatus.DELIVERED) {
             status = newStatus;
             return true;
         }
     }
     return false;
 }
  public int getOrderId() { return orderId; }
 public int getTableNo() { return tableNo; }
 public OrderStatus getStatus() { return status; }
 public int getItemCount() { return items.size(); }
 public ArrayList<OrderItem> getItems() { return items; }
  public void setDiscount(double d) {
     if (d < 0 || d > 100) {
         throw new IllegalArgumentException("Invalid discount");
     }
     this.discount = d;
 }
  public void setTax(double t) {
     if (t < 0) {
         throw new IllegalArgumentException("Invalid tax");
     }
     this.tax = t;
 }
  public double getDiscount() { return discount; }
 public double getTax() { return tax; }
}
// ==================== BILL CLASS ====================
class Bill {
 private static int counter = 1;
 private int billId;
 private Order order;
 private LocalDateTime billTime;
 private double subtotal;
 private double discount;
 private double tax;
 private double total;
  public Bill(Order order) {
     if (order.getItemCount() == 0) {
         throw new IllegalArgumentException("Cannot generate bill for empty order");
     }
    
     this.billId = counter++;
     this.order = order;
     this.billTime = LocalDateTime.now();
     this.subtotal = order.calculateSubtotal();
     this.discount = order.calculateDiscount();
     this.tax = order.calculateTax();
     this.total = order.calculateTotal();
 }
  public int getBillId() { return billId; }
 public double getTotal() { return total; }
 public double getSubtotal() { return subtotal; }
 public double getDiscount() { return discount; }
 public double getTax() { return tax; }
 public Order getOrder() { return order; }
 public LocalDateTime getBillTime() { return billTime; }
}
// ==================== PAYMENT CLASS ====================
class Payment {
 private static int counter = 1;
 private int paymentId;
 private Bill bill;
 private PaymentStatus status;
 private ArrayList<Transaction> transactions;
 private double totalPaid;
 private double totalRefunded;
  class Transaction {
     PaymentMethod method;
     double amount;
     LocalDateTime time;
     String transactionId;
    
     Transaction(PaymentMethod m, double amt) {
         this.method = m;
         this.amount = amt;
         this.time = LocalDateTime.now();
         this.transactionId = "TXN" + System.currentTimeMillis();
     }
    
     public PaymentMethod getMethod() { return method; }
     public double getAmount() { return amount; }
     public String getTransactionId() { return transactionId; }
 }
  public Payment(Bill bill) {
     this.paymentId = counter++;
     this.bill = bill;
     this.status = PaymentStatus.UNPAID;
     this.transactions = new ArrayList<>();
     this.totalPaid = 0.0;
     this.totalRefunded = 0.0;
 }
  public boolean makePayment(PaymentMethod method, double amount) {
     if (status == PaymentStatus.PAID) {
         throw new IllegalStateException("Already paid");
     }
     if (amount <= 0) {
         throw new IllegalArgumentException("Invalid amount");
     }
    
     double remaining = bill.getTotal() - totalPaid + totalRefunded;
     if (amount > remaining + 0.01) {
         throw new IllegalArgumentException("Amount exceeds bill total");
     }
    
     Transaction t = new Transaction(method, amount);
     transactions.add(t);
     totalPaid = totalPaid + amount;
    
     if (totalPaid - totalRefunded >= bill.getTotal() - 0.01) {
         status = PaymentStatus.PAID;
         return true;
     }
     return false;
 }
  public boolean giveRefund(double amount) {
     if (status == PaymentStatus.UNPAID) {
         throw new IllegalStateException("Nothing to refund");
     }
     if (amount <= 0) {
         throw new IllegalArgumentException("Invalid refund amount");
     }
    
     double maxRefund = totalPaid - totalRefunded;
     if (amount > maxRefund + 0.01) {
         throw new IllegalArgumentException("Refund exceeds paid amount");
     }
    
     totalRefunded = totalRefunded + amount;
    
     if (totalRefunded >= totalPaid - 0.01) {
         status = PaymentStatus.REFUNDED;
     } else {
         status = PaymentStatus.PARTIALLY_REFUNDED;
     }
     return true;
 }
  public double getRemainingBalance() {
     double remaining = bill.getTotal() - totalPaid + totalRefunded;
     return remaining < 0 ? 0 : remaining;
 }
  public int getPaymentId() { return paymentId; }
 public PaymentStatus getStatus() { return status; }
 public double getTotalPaid() { return totalPaid; }
 public double getTotalRefunded() { return totalRefunded; }
 public Bill getBill() { return bill; }
 public ArrayList<Transaction> getTransactions() { return transactions; }
}

