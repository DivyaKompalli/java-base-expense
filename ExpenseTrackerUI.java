import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ExpenseTrackerUI extends JFrame {
    private ExpenseTracker tracker;
    private DefaultListModel<String> listModel;

    public ExpenseTrackerUI() {
        tracker = new ExpenseTracker();
        listModel = new DefaultListModel<>();

        // Set up the main frame
        setTitle("Personal Expense Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create input panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        
        // Date input
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        JTextField dateField = new JTextField(LocalDate.now().toString());
        
        // Category input
        inputPanel.add(new JLabel("Category:"));
        String[] categories = {"Food", "Transportation", "Entertainment", "Utilities", "Rent", "Other"};
        JComboBox<String> categoryDropdown = new JComboBox<>(categories);
        
        // Amount input
        inputPanel.add(new JLabel("Amount:"));
        JTextField amountField = new JTextField();
        
        // Description input
        inputPanel.add(new JLabel("Description:"));
        JTextField descriptionField = new JTextField();
        
        // Add button
        JButton addButton = new JButton("Add Expense");
        
        // Add components to input panel
        inputPanel.add(dateField);
        inputPanel.add(categoryDropdown);
        inputPanel.add(amountField);
        inputPanel.add(descriptionField);
        inputPanel.add(addButton);

        // Create expense list
        JList<String> expenseList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(expenseList);

        // Create summary panel
        JPanel summaryPanel = new JPanel();
        JButton showTotalButton = new JButton("Show Total");
        JLabel totalLabel = new JLabel("Total: $0.00");
        summaryPanel.add(showTotalButton);
        summaryPanel.add(totalLabel);

        // Add panels to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(summaryPanel, BorderLayout.SOUTH);

        // Add button action
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    LocalDate date = LocalDate.parse(dateField.getText());
                    String category = (String) categoryDropdown.getSelectedItem();
                    double amount = Double.parseDouble(amountField.getText());
                    String description = descriptionField.getText();

                    Expense expense = new Expense(date, category, amount, description);
                    tracker.addExpense(expense);
                    listModel.addElement(expense.toString());

                    // Clear input fields
                    amountField.setText("");
                    descriptionField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ExpenseTrackerUI.this, 
                            "Invalid input: " + ex.getMessage(), 
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Show total button action
        showTotalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double total = tracker.getTotalSpent();
                totalLabel.setText(String.format("Total: $%.2f", total));
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ExpenseTrackerUI().setVisible(true);
            }
        });
    }
}