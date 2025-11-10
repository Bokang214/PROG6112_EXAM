/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_exam.QUESTION_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;



/**
 * st10489414
 * Bokang Lenkoane
 */


public class ProductSalesApp extends JFrame {
    private JTextArea textArea;
    private JLabel yearsLabel;
    private JButton loadButton, saveButton;
    private ProductSales productSales;
    
    // Sample data from the requirement
    private final int[][] SAMPLE_DATA = {
        {300, 150, 700}, // Year 1: Microphone, Speakers, Mixing Desk
        {250, 200, 600}  // Year 2: Microphone, Speakers, Mixing Desk
    };
    
    public ProductSalesApp() {
        initializeUI();
        setupMenu();
    }
    
    private void initializeUI() {
        setTitle("Product Sales Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        
        // main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // load and save buttons
        JPanel buttonPanel = new JPanel();
        loadButton = new JButton("Load Product Data");
        saveButton = new JButton("Save Product Data");
        
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        
        // text area
        textArea = new JTextArea(15, 50);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        //  results panel
        JPanel resultsPanel = new JPanel(new GridLayout(0, 2));
        yearsLabel = new JLabel("Years Processed: 0");
        yearsLabel.setBorder(BorderFactory.createTitledBorder(""));
        
        resultsPanel.add(new JLabel("Total Sales: 0"));
        resultsPanel.add(new JLabel("Average Sales: 0"));
        resultsPanel.add(new JLabel("Sales over limit: 0"));
        resultsPanel.add(new JLabel("Sales under limit: 0"));
        resultsPanel.add(yearsLabel);
        
        // Add action listeners
        loadButton.addActionListener(new LoadButtonListener());
        saveButton.addActionListener(new SaveButtonListener());
        
        // Add components to main panel
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(resultsPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void setupMenu() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // Tools menu
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadMenuItem = new JMenuItem("Load Product Data");
        JMenuItem saveMenuItem = new JMenuItem("Save Product Data");
        JMenuItem clearMenuItem = new JMenuItem("Clear");
        
        loadMenuItem.addActionListener(new LoadButtonListener());
        saveMenuItem.addActionListener(new SaveButtonListener());
        clearMenuItem.addActionListener(e -> {
            textArea.setText("");
            yearsLabel.setText("Years Processed: 0");
            updateResultsPanel(0, 0, 0, 0, 0);
        });
        
        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);
        
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        
        setJMenuBar(menuBar);
    }
    
    private class LoadButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            productSales = new ProductSales(SAMPLE_DATA);
            displaySalesData();
            calculateAndDisplayResults();
        }
    }
    
    private class SaveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
                writer.write("Data Log\n");
                writer.write("*******************************\n");
                
                // Get current results from text area or recalculate
                if (productSales != null) {
                    writer.write("Total Sales: " + productSales.GetTotalSales() + "\n");
                    writer.write("Average Sales: " + String.format("%.0f", productSales.GetAverageSales()) + "\n");
                    writer.write("Sales over Limit: " + productSales.GetSalesOverLimit() + "\n");
                    writer.write("Sales under Limit: " + productSales.GetSalesUnderLimit() + "\n");
                } else {
                    // Extract from text area if available
                    String text = textArea.getText();
                    if (!text.isEmpty()) {
                        String[] lines = text.split("\n");
                        for (String line : lines) {
                            if (line.startsWith("Total") || line.startsWith("Average") || 
                                line.startsWith("Sales over") || line.startsWith("Sales under")) {
                                writer.write(line + "\n");
                            }
                        }
                    }
                }
                
                writer.write("*******************************\n");
                JOptionPane.showMessageDialog(ProductSalesApp.this, 
                    "Data saved to data.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(ProductSalesApp.this, 
                    "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void displaySalesData() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product Sales Data:\n");
        sb.append("===================\n");
        sb.append(String.format("%-15s %-12s %-12s %-12s\n", "Year", "Microphone", "Speakers", "Mixing Desk"));
        sb.append(String.format("%-15s %-12d %-12d %-12d\n", "Year 1", SAMPLE_DATA[0][0], SAMPLE_DATA[0][1], SAMPLE_DATA[0][2]));
        sb.append(String.format("%-15s %-12d %-12d %-12d\n", "Year 2", SAMPLE_DATA[1][0], SAMPLE_DATA[1][1], SAMPLE_DATA[1][2]));
        sb.append("\n");
        
        textArea.setText(sb.toString());
    }
    
    private void calculateAndDisplayResults() {
        if (productSales != null) {
            int totalSales = productSales.GetTotalSales();
            double averageSales = productSales.GetAverageSales();
            int salesOver = productSales.GetSalesOverLimit();
            int salesUnder = productSales.GetSalesUnderLimit();
            int yearsProcessed = productSales.GetProductsProcessed();
            
            // Update text area with results
            String currentText = textArea.getText();
            currentText += String.format("Total Sales: %d\n", totalSales);
            currentText += String.format("Average Sales: %.0f\n", averageSales);
            currentText += String.format("Sales over limit: %d\n", salesOver);
            currentText += String.format("Sales under limit: %d\n", salesUnder);
            textArea.setText(currentText);
            
            // Update results panel
            updateResultsPanel(totalSales, averageSales, salesOver, salesUnder, yearsProcessed);
            
            // Update years label
            yearsLabel.setText("Years Processed: " + yearsProcessed);
        }
    }
    
    private void updateResultsPanel(int total, double average, int over, int under, int years) {
        // This method  updates the results panel if we had references to the labels
        // For now, results are displayed in text area
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ProductSalesApp().setVisible(true);
        });
    }
    //to run the app, right click and click on "Run file" not on the run icon same with question 2.
}