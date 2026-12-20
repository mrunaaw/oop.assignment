package models;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();
    // addPoint(Point) - adds to the container
    public void addPoint(Point p) {
        points.add(p);
    }
    // calculatePerimeter()
    public double calculatePerimeter() {
        double sum = 0;

        for (int i = 0; i < points.size() - 1; i++) {

            sum += points.get(i).distance(points.get(i+1));

        }


        sum += points.get(points.size() - 1).distance(points.get(0));
        return sum;
    }
    // getAverageSide()
    public double getAverageSide(){
        double avrgSide = calculatePerimeter() / points.size();
        return avrgSide;
    }

    // getLongestSide()
    public double getLongestSide(){
        double max = 0;

        for (int i = 0; i < points.size() - 1; i++){
            double side = points.get(i).distance(points.get(i + 1));
            max = Math.max(max, side);
        }
        max = Math.max(max, points.get(points.size()-1).distance(points.get(0)));
        return max;
    }
}
