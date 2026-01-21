public class Tile
{
    private char letter;
    private int value;
    
    public Tile (char letter, int value) {
        this.letter = letter;
        this.value = value;
    }
    
    public void printTile (Tile tile) {
        System.out.println ("Letter: " + tile.letter);
        System.out.println ("Value: " + tile.value);
    }
    
    public static void main (String [] args) {
        Tile tile = new Tile ('Z', 10);
        tile.printTile (tile);
    }
    
    public String toString () {
        return "Tile: Letter " + letter + ", Value = " + value;
    }
    
    public boolean equals (Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Tile other = (Tile) obj;
        return letter == other.letter && value == other.value;
    }
    
    //getters
    
    public char letter () {
        return letter;
    }
    
    public int value () {
        return value;
    }
    
    //setters
    public void letter (char letter) {
        this.letter = letter;
    }
    
    public void value (int value) {
        this.value = value;
    }
}