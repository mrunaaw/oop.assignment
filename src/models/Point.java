package models;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point dest){

        double d = Math.sqrt(squares(this.x , dest.x) + squares(this.y , dest.y));
        return d;
    }
    private static double squares(double a , double b){
        return Math.pow((b - a),2);
    }

    // toString
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
