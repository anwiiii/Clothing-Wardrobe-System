import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.StringTokenizer;

public class OutfitBuilderPanel extends JPanel implements ClosetObserver {
    private MainFrame mainFrame;
    private JComboBox<ClothingItem> topBox, bottomBox, shoesBox;
    private JLabel topImg, bottomImg, shoesImg;

    public OutfitBuilderPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Top selectors
        JPanel selectorPanel = new JPanel(new GridLayout(2, 3, 10, 5));
        selectorPanel.add(new JLabel("Select Top:", SwingConstants.CENTER));
        selectorPanel.add(new JLabel("Select Bottom:", SwingConstants.CENTER));
        selectorPanel.add(new JLabel("Select Shoes:", SwingConstants.CENTER));

        topBox = new JComboBox<>();
        bottomBox = new JComboBox<>();
        shoesBox = new JComboBox<>();
        selectorPanel.add(topBox);
        selectorPanel.add(bottomBox);
        selectorPanel.add(shoesBox);
        add(selectorPanel, BorderLayout.NORTH);

        // Center side-by-side outfit preview
        JPanel previewPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        topImg = createPreviewSlot("Top Preview");
        bottomImg = createPreviewSlot("Bottom Preview");
        shoesImg = createPreviewSlot("Shoes Preview");
        previewPanel.add(topImg);
        previewPanel.add(bottomImg);
        previewPanel.add(shoesImg);
        add(previewPanel, BorderLayout.CENTER);

        // Bottom button bar (Save + View Saved Outfits)
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        JButton saveOutfitBtn = new JButton("Save Favorite Outfit");
        saveOutfitBtn.setFont(new Font("SansSerif", Font.BOLD, 14));

        JButton viewSavedBtn = new JButton("View Saved Outfits");
        viewSavedBtn.setFont(new Font("SansSerif", Font.BOLD, 14));

        buttonPanel.add(saveOutfitBtn);
        buttonPanel.add(viewSavedBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Event Listeners
        topBox.addActionListener(e -> updatePreview(topBox, topImg, "Top"));
        bottomBox.addActionListener(e -> updatePreview(bottomBox, bottomImg, "Bottom"));
        shoesBox.addActionListener(e -> updatePreview(shoesBox, shoesImg, "Shoes"));

        saveOutfitBtn.addActionListener(e -> saveFavoriteOutfit());
        viewSavedBtn.addActionListener(e -> showSavedOutfitsDialog());

        onWardrobeUpdated();
    }

    private JLabel createPreviewSlot(String title) {
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setBorder(BorderFactory.createTitledBorder(title));
        return label;
    }

    @Override
    public void onWardrobeUpdated() {
        topBox.removeAllItems();
        bottomBox.removeAllItems();
        shoesBox.removeAllItems();

        for (ClothingItem item : mainFrame.getWardrobe()) {
            switch (item.getCategory()) {
                case "Top": topBox.addItem(item); break;
                case "Bottom": bottomBox.addItem(item); break;
                case "Shoes": shoesBox.addItem(item); break;
            }
        }
    }

    private void updatePreview(JComboBox<ClothingItem> box, JLabel targetLabel, String fallbackText) {
        ClothingItem selected = (ClothingItem) box.getSelectedItem();
        if (selected != null) {
            Icon icon = AddItemPanel.resizeImage(selected.getImagePath(), 180, 180);
            targetLabel.setIcon(icon);
            targetLabel.setText(icon == null ? selected.getName() : "");
        } else {
            targetLabel.setIcon(null);
            targetLabel.setText("No " + fallbackText);
        }
    }

    private void saveFavoriteOutfit() {
        ClothingItem t = (ClothingItem) topBox.getSelectedItem();
        ClothingItem b = (ClothingItem) bottomBox.getSelectedItem();
        ClothingItem s = (ClothingItem) shoesBox.getSelectedItem();

        if (t == null || b == null || s == null) {
            JOptionPane.showMessageDialog(this, "Please select a Top, Bottom, and Shoes first!");
            return;
        }

        // Save both names and image paths separated by "|"
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("saved_outfits.txt", true))) {
            bw.write(t.getName() + "|" + t.getImagePath() + "|"
                   + b.getName() + "|" + b.getImagePath() + "|"
                   + s.getName() + "|" + s.getImagePath());
            bw.newLine();
            JOptionPane.showMessageDialog(this, "Favorite Outfit Saved!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving outfit.");
        }
    }

    // Opens a visual popup showing all saved outfits with their 3 photos
    private void showSavedOutfitsDialog() {
        File file = new File("saved_outfits.txt");
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "No favorite outfits saved yet!");
            return;
        }

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 1;
            while ((line = br.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(line, "|");
                if (st.countTokens() == 6) {
                    String tName = st.nextToken(), tPath = st.nextToken();
                    String bName = st.nextToken(), bPath = st.nextToken();
                    String sName = st.nextToken(), sPath = st.nextToken();

                    JPanel outfitCard = new JPanel(new GridLayout(1, 3, 10, 5));
                    outfitCard.setBorder(BorderFactory.createTitledBorder(
                            "Outfit #" + count++ + ": " + tName + " + " + bName + " + " + sName));

                    outfitCard.add(createMiniSlot(tName, tPath));
                    outfitCard.add(createMiniSlot(bName, bPath));
                    outfitCard.add(createMiniSlot(sName, sPath));

                    listPanel.add(outfitCard);
                    listPanel.add(Box.createVerticalStrut(10));
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading saved outfits.");
            return;
        }

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setPreferredSize(new Dimension(550, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "My Saved Favorite Outfits", JOptionPane.PLAIN_MESSAGE);
    }

    private JLabel createMiniSlot(String name, String path) {
        JLabel lbl = new JLabel(name, SwingConstants.CENTER);
        lbl.setVerticalTextPosition(SwingConstants.BOTTOM);
        lbl.setHorizontalTextPosition(SwingConstants.CENTER);
        Icon icon = AddItemPanel.resizeImage(path, 100, 100);
        if (icon != null) lbl.setIcon(icon);
        return lbl;
    }
}
