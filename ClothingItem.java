import java.io.Serializable;



// Week 5 & 6: Abstract base class implementing Comparable for sorting

abstract class WardrobePiece {

    private String name;

    private String color;

    private String imagePath;



    public WardrobePiece(String name, String color, String imagePath) {

        this.name = name;

        this.color = color;

        this.imagePath = imagePath;

    }



    // Week 2 & 13: Separation of Accessors and Mutators

    public String getName() { return name; }

    public String getColor() { return color; }

    public String getImagePath() { return imagePath; }



    // Polymorphic method overridden by subclass

    public abstract String getCategory();

}



// Week 5: Inheritance & Method Overriding

public class ClothingItem extends WardrobePiece implements Comparable<ClothingItem> {

    private String category; // "Top", "Bottom", or "Shoes"



    public ClothingItem(String name, String category, String color, String imagePath) {

        super(name, color, imagePath);

        this.category = category;

    }



    @Override

    public String getCategory() {

        return category;

    }



    // Week 6: Comparable interface to sort items alphabetically by name

    @Override

    public int compareTo(ClothingItem other) {

        return this.getName().compareToIgnoreCase(other.getName());

    }



    // Week 8: Overriding Object's toString() for JComboBox display

    @Override

    public String toString() {

        return getName() + " (" + getColor() + ")";

    }



    public String toCSV() {

        return getName() + "|" + category + "|" + getColor() + "|" + getImagePath();

    }

}
