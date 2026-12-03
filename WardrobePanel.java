import javax.swing.*;

import java.awt.*;

import java.util.Iterator;



public class WardrobePanel extends JPanel implements ClosetObserver {

    private MainFrame mainFrame;

    private JPanel gridPanel;

    private JComboBox<String> filterBox;



    public WardrobePanel(MainFrame mainFrame) {

        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));



        // Top filter bar

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));

        topBar.add(new JLabel("Filter by Category:"));

        filterBox = new JComboBox<>(new String[]{"All", "Top", "Bottom", "Shoes"});

        topBar.add(filterBox);

        add(topBar, BorderLayout.NORTH);



        // Center grid for clothing cards

        gridPanel = new JPanel(new GridLayout(0, 3, 15, 15));

        gridPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        // Week 10: Decorator Pattern (JScrollPane wraps gridPanel to add scrolling)

        JScrollPane scrollPane = new JScrollPane(gridPanel);

        add(scrollPane, BorderLayout.CENTER);



        filterBox.addActionListener(e -> refreshGrid());

        refreshGrid();

    }



    @Override

    public void onWardrobeUpdated() {

        refreshGrid();

    }



    private void refreshGrid() {

        gridPanel.removeAll();

        String selectedFilter = (String) filterBox.getSelectedItem();



        // Week 4: Using Iterator to traverse ArrayList

        Iterator<ClothingItem> iterator = mainFrame.getWardrobe().iterator();

        while (iterator.hasNext()) {

            ClothingItem item = iterator.next();

            if (selectedFilter.equals("All") || item.getCategory().equals(selectedFilter)) {

                gridPanel.add(createItemCard(item));

            }

        }



        gridPanel.revalidate();

        gridPanel.repaint();

    }



    private JPanel createItemCard(ClothingItem item) {

        JPanel card = new JPanel(new BorderLayout(5, 5));

        card.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),

                BorderFactory.createEmptyBorder(8, 8, 8, 8)

        ));

        card.setBackground(Color.WHITE);



        JLabel imgLabel = new JLabel("", SwingConstants.CENTER);

        imgLabel.setPreferredSize(new Dimension(130, 130));

        Icon icon = AddItemPanel.resizeImage(item.getImagePath(), 130, 130);

        if (icon != null) {

            imgLabel.setIcon(icon);

        } else {

            imgLabel.setText("[No Photo]");

        }



        JLabel infoLabel = new JLabel("<html><b>" + item.getName() + "</b><br>"

                + item.getCategory() + " • " + item.getColor() + "</html>", SwingConstants.CENTER);



        JButton deleteBtn = new JButton("Delete");

        deleteBtn.addActionListener(e -> {

            mainFrame.getWardrobe().remove(item);

            mainFrame.syncWardrobe();

        });



        card.add(imgLabel, BorderLayout.CENTER);

        card.add(infoLabel, BorderLayout.NORTH);

        card.add(deleteBtn, BorderLayout.SOUTH);

        return card;

    }

}
