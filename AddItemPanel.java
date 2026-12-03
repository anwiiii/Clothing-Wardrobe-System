import javax.swing.*;

import java.awt.*;

import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;

import java.io.File;



public class AddItemPanel extends JPanel {

    private MainFrame mainFrame;

    private JTextField nameField, colorField;

    private JComboBox<String> categoryBox;

    private JLabel imagePreviewLabel;

    private String selectedImagePath = "none";



    public AddItemPanel(MainFrame mainFrame) {

        this.mainFrame = mainFrame;



        // Week 10: Layout Manager (Strategy Pattern)

        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;



        JLabel title = new JLabel("Add New Clothing Item");

        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;

        add(title, gbc);



        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Item Name:"), gbc);

        nameField = new JTextField(15);

        gbc.gridx = 1; add(nameField, gbc);



        gbc.gridx = 0; gbc.gridy = 2; add(new JLabel("Category:"), gbc);

        categoryBox = new JComboBox<>(new String[]{"Top", "Bottom", "Shoes"});

        gbc.gridx = 1; add(categoryBox, gbc);



        gbc.gridx = 0; gbc.gridy = 3; add(new JLabel("Color:"), gbc);

        colorField = new JTextField(15);

        gbc.gridx = 1; add(colorField, gbc);



        JButton browseBtn = new JButton("Choose Photo...");

        gbc.gridx = 0; gbc.gridy = 4; add(browseBtn, gbc);



        // Week 9: Icon interface implementation via ImageIcon

        imagePreviewLabel = new JLabel("No Image Selected", SwingConstants.CENTER);

        imagePreviewLabel.setPreferredSize(new Dimension(120, 120));

        imagePreviewLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        gbc.gridx = 1; add(imagePreviewLabel, gbc);



        JButton saveBtn = new JButton("Save to Closet");

        saveBtn.setBackground(new Color(46, 139, 87));

        saveBtn.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;

        add(saveBtn, gbc);



        // Week 6 & 9: Anonymous Inner Class & Delegation Event Model

        browseBtn.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();

                if (chooser.showOpenDialog(AddItemPanel.this) == JFileChooser.APPROVE_OPTION) {

                    File file = chooser.getSelectedFile();

                    selectedImagePath = file.getAbsolutePath();

                    imagePreviewLabel.setText("");

                    imagePreviewLabel.setIcon(resizeImage(selectedImagePath, 120, 120));

                }

            }

        });



        saveBtn.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {

                saveClothingItem();

            }

        });

    }



    private void saveClothingItem() {

        String name = nameField.getText().trim();

        String color = colorField.getText().trim();

        String category = (String) categoryBox.getSelectedItem();



        // Week 14: Precondition validation

        if (name.isEmpty() || color.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please enter both Name and Color!");

            return;

        }



        ClothingItem item = new ClothingItem(name, category, color, selectedImagePath);

        mainFrame.getWardrobe().add(item);

        mainFrame.syncWardrobe();



        // Reset form

        nameField.setText("");

        colorField.setText("");

        selectedImagePath = "none";

        imagePreviewLabel.setIcon(null);

        imagePreviewLabel.setText("No Image Selected");

        JOptionPane.showMessageDialog(this, "Added to Closet!");

    }



    // Helper utility shared with other panels to scale Icon images

    public static Icon resizeImage(String path, int width, int height) {

        if (path == null || path.equals("none") || !new File(path).exists()) {

            return null;

        }

        ImageIcon rawIcon = new ImageIcon(path);

        Image scaled = rawIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaled);

    }

}
