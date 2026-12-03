import javax.swing.*;

import java.awt.*;

import java.util.ArrayList;

import java.util.Collections;



// Week 10: Observer Pattern interface so panels auto-refresh when wardrobe changes

interface ClosetObserver {

    void onWardrobeUpdated();

}



public class MainFrame extends JFrame {

    private ArrayList<ClothingItem> wardrobe;

    private ArrayList<ClosetObserver> observers = new ArrayList<>();



    public MainFrame() {

        // Load existing clothes via Singleton FileManager

        wardrobe = FileManager.getInstance().loadItems();

        Collections.sort(wardrobe);



        setTitle("Digital Closet - Java OOP Project");

        setSize(850, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        // Week 10: Composite Pattern (Container holding child UI panels)

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 14));



        AddItemPanel addPanel = new AddItemPanel(this);

        WardrobePanel wardrobePanel = new WardrobePanel(this);

        OutfitBuilderPanel outfitPanel = new OutfitBuilderPanel(this);



        // Register panels as Observers

        observers.add(wardrobePanel);

        observers.add(outfitPanel);



        tabbedPane.addTab("1. Add Clothes", addPanel);

        tabbedPane.addTab("2. My Wardrobe", wardrobePanel);

        tabbedPane.addTab("3. Outfit Builder", outfitPanel);



        add(tabbedPane);

    }



    public ArrayList<ClothingItem> getWardrobe() {

        return wardrobe;

    }



    // Notify all tabs & save to file whenever an item is added or deleted

    public void syncWardrobe() {

        Collections.sort(wardrobe);

        try {

            FileManager.getInstance().saveItems(wardrobe);

        } catch (ClosetStorageException e) {

            JOptionPane.showMessageDialog(this, e.getMessage(), "Storage Error", JOptionPane.ERROR_MESSAGE);

        }

        for (ClosetObserver obs : observers) {

            obs.onWardrobeUpdated();

        }

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));

    }

}
