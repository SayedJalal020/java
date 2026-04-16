/*****************************************************************/
/* NAME: Your Name                                               */
/* ASGT: Activity 05                                             */
/* ORGN: CSUB - CMPS 3500                                        */
/* FILE: Point.java                                              */
/* DATE: MM/DD/YYYY                                              */
/*****************************************************************/

/*
 * A Point represents a location in 2D space with integer x and y coordinates.
 * Fields are private to enforce encapsulation -- all access goes through getters/setters.
 */
public class Point {
    private int x;
    private int y;

    /*
     * Default constructor: delegates to the two-argument constructor using this(0, 0).
     * Using this(...) avoids duplicating initialization logic across constructors.
     */
    public Point() {
        this(0, 0);
    }

    /*
     * Constructs a point at (x, y).
     * Calling setX/setY instead of assigning directly means any validation
     * added to the setters later will automatically apply here too.
     */
    public Point(int x, int y) {
        setX(x);
        setY(y);
    }

    // Getters provide read access to the private fields from outside the class.
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Setters provide controlled write access. Add validation here if needed (e.g., bounds checking).
    public void setX(int x) {
        this.x = x;  // 'this.x' refers to the field; plain 'x' refers to the parameter.
    }

    public void setY(int y) {
        this.y = y;
    }

    /*
     * Returns the Euclidean distance between this point and p2.
     * Formula: sqrt((x2 - x1)^2 + (y2 - y1)^2)
     * Note: dx and dy are computed as differences of the int fields,
     * then passed to Math.sqrt which expects doubles -- Java widens them automatically.
     */
    public double distance(Point p2) {
        int dx = this.x - p2.x;
        int dy = this.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /*
     * equals() tests VALUE equality: two Point objects are equal if they have
     * the same coordinates, regardless of whether they are the same object in memory.
     * This is different from ==, which tests whether two variables refer to the exact same object.
     *
     * The @Override annotation tells the compiler we are intentionally replacing
     * the equals() inherited from Object. Omitting it won't cause an error, but
     * the annotation catches typos in the method signature at compile time.
     *
     * The three guard checks are the standard equals() contract in Java:
     *   1. null check  -- an object is never equal to null.
     *   2. identity check -- an object is always equal to itself (and avoids field access on 'this').
     *   3. type check  -- only compare if 'other' is actually a Point.
     */
    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (other == this) {
            return true;
        }

        if (!(other instanceof Point)) {
            return false;
        }

        // Safe to cast now that we have confirmed the type above.
        Point p2 = (Point) other;
        return (this.x == p2.x) && (this.y == p2.y);
    }

    /*
     * toString() controls how a Point appears when printed or concatenated with a String.
     * Java calls this method automatically in expressions like: System.out.println(p1)
     */
    @Override
    public String toString() {
        return "(" + this.x + "," + this.y + ")";
    }

}

     

     

     