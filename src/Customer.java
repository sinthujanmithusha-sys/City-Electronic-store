/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author nithu
 */
import javax.swing.JOptionPane;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.text.DecimalFormat;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Customer extends javax.swing.JFrame {
        private ArrayList<Add.Product> products;
         private ArrayList<Product> cartItems;
    private static final String DATA_FILE = "products.dat";
        private JPanel mainPanel;
    private JScrollPane scrollPane;
    private JPanel buttonPanel;
       private JPanel productsPanel;
       private JScrollPane productScrollPane;

    /**
     * Creates new form Customer
     */
    public Customer() {
       initComponents();
        cartItems = new ArrayList<>();
        loadProducts();
        displayProductsInGrid();
//        setBackgroundColor();
        this.setVisible(true);
    }
    
  
    
    
      public static class Product implements Serializable {
        private String name;
        private double price;
        private int quantity;

        public Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        // Getters and Setters
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

  private void loadProducts() {
        products = new ArrayList<>();
        File dataFile = new File(DATA_FILE);
        
        if(dataFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                Object readObject = ois.readObject();
                
                if(readObject instanceof ArrayList<?>) {
                    ArrayList<?> list = (ArrayList<?>) readObject;
                    if(!list.isEmpty() && list.get(0) instanceof Add.Product) {
                        products = (ArrayList<Add.Product>) readObject;
                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Product loading error: " + e.getMessage(), 
                    "error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
  
  private void displayProductsInGrid() {
        productsPanel = new JPanel();
        productsPanel.setLayout(new GridLayout(0, 3, 10, 10)); // 3 columns, with 10px gaps
        productsPanel.setBackground(new Color(0, 102, 102));
        
        DecimalFormat df = new DecimalFormat("#,##0.00");

        for (Add.Product product : products) {
            JPanel productPanel = new JPanel();
            productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
            productPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
            productPanel.setBackground(new Color(0, 102, 102));
            productPanel.setPreferredSize(new Dimension(200, 150));

            // Product name
            JLabel nameLabel = new JLabel(product.getName());
            nameLabel.setForeground(Color.WHITE);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Price
            JLabel priceLabel = new JLabel("Price: Rs. " + df.format(product.getPrice()));
            priceLabel.setForeground(Color.WHITE);
            priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Quantity spinner
            JPanel quantityPanel = new JPanel();
            quantityPanel.setBackground(new Color(0, 102, 102));
            JLabel quantityLabel = new JLabel("Quantity:");
            quantityLabel.setForeground(Color.WHITE);
            
            SpinnerModel spinnerModel = new SpinnerNumberModel(0, 0, 100, 1);
            JSpinner spinner = new JSpinner(spinnerModel);
            
            quantityPanel.add(quantityLabel);
            quantityPanel.add(spinner);

            // Buy button
            JButton buyButton = new JButton("Buy");
            buyButton.setBackground(new Color(0, 153, 153));
            buyButton.setForeground(Color.BLACK);
            buyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            buyButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int quantity = (Integer) spinner.getValue();
                    if (quantity > 0) {
                        cartItems.add(new Product(product.getName(), product.getPrice(), quantity));
                        updateCartDisplay();
                        spinner.setValue(0);
                    }
                }
            });

            productPanel.add(Box.createVerticalStrut(10));
            productPanel.add(nameLabel);
            productPanel.add(priceLabel);
            productPanel.add(Box.createVerticalStrut(10));
            productPanel.add(quantityPanel);
            productPanel.add(Box.createVerticalStrut(10));
            productPanel.add(buyButton);
            productPanel.add(Box.createVerticalGlue());

            productsPanel.add(productPanel);
        }

        productScrollPane = new JScrollPane(productsPanel);
        productScrollPane.setPreferredSize(new Dimension(400, 400));
        
        // Clear existing components and add new ones
        jPanel1.removeAll();
        
        // Main panel layout
        jPanel1.setLayout(new BorderLayout());
        
        // Left panel for products
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(productScrollPane, BorderLayout.CENTER);
        
        // Right panel for text areas and buttons
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        
        // Empty text areas
        jTextArea1.setText("");
        jTextArea2.setText("");
        
        JScrollPane textArea1Scroll = new JScrollPane(jTextArea1);
        textArea1Scroll.setPreferredSize(new Dimension(400, 600));
        JScrollPane textArea2Scroll = new JScrollPane(jTextArea2);
        textArea2Scroll.setPreferredSize(new Dimension(400, 600));
        
        rightPanel.add(textArea1Scroll);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        rightPanel.add(textArea2Scroll);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(jButton1);
        buttonPanel.add(jButton2);
        rightPanel.add(buttonPanel);
        
        // Add panels to main panel
        jPanel1.add(leftPanel, BorderLayout.CENTER);
        jPanel1.add(rightPanel, BorderLayout.EAST);
        
        jPanel1.revalidate();
        jPanel1.repaint();
    }

 private void updateCartDisplay() {
    jTextArea1.setText(""); // Clear existing content
    
    if (cartItems.isEmpty()) {
        jTextArea1.setText("Cart is empty.");
        return;
    }

    DecimalFormat df = new DecimalFormat("#,##0.00");
    double total = 0;
    
    jTextArea1.append(String.format("%-15s %-15s %-10s %-10s\n", 
        "Product", "Price", "Quantity", "total"));
    jTextArea1.append("--------------------------------------------------\n");
    
    for (Product item : cartItems) {
        jTextArea1.append(String.format("%-15s Rs.%-10s %-10d Rs.%-10s\n", 
            item.getName(), 
            df.format(item.getPrice()), 
            item.getQuantity(), 
            df.format(item.getPrice() * item.getQuantity())));
        total += item.getPrice() * item.getQuantity();
    }
    
  jTextArea1.append("\ntotal price: Rs." + df.format(total));
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(102, 51, 0));

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Pay");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(711, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        if (cartItems.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No products in cart!", "error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Clear jTextArea2 and print receipt
    jTextArea2.setText("");
    DecimalFormat df = new DecimalFormat("#,##0.00");
    double total = 0;

    // Add header
    jTextArea2.append("Bill Receipt\n");
    jTextArea2.append("--------------------------------\n");
    jTextArea2.append(String.format("%-15s %-10s %-8s %-10s\n", 
        "Product", "Price", "Quantity", "Total"));

    // Add cart items
    for (Product item : cartItems) {
        jTextArea2.append(String.format("%-15s Rs.%-8s %-8d Rs.%-10s\n", 
            item.getName(), 
            df.format(item.getPrice()), 
            item.getQuantity(), 
            df.format(item.getPrice() * item.getQuantity())));
        total += item.getPrice() * item.getQuantity();
    }

    // Add grand total
    jTextArea2.append("--------------------------------\n");
    jTextArea2.append("Total Price: Rs." + df.format(total) + "\n");
    jTextArea2.append("Thank You! Come Again!");

    // Clear cart after payment
    cartItems.clear();
    updateCartDisplay();


    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        new Login().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Customer().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    // End of variables declaration//GEN-END:variables
}
