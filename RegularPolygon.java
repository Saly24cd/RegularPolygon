/* 
 * Sally Hassan
 * Programming exercise 9.9 Geometry: n-sided polygon 
 * Spring 2025 
 * COSC 1337
 */
public class RegularPolygon {
	private int n = 3;			//Number of sides 
	private double side = 1; 	//length of side 
	private double x; 			//X-coordinate of center 
	private double y; 			//Y-coordinate of center 
	
	//No-arg constructor with default vaules 
	public RegularPolygon() { 
	}
	
	//Constructor with specified number of sides and length, entered at (0, 0)
	public RegularPolygon(int n, double side) { 
		this.n = n; 
		this.side = side; 
	}
	
	//Constructor with specified number of side, length, and center 
	public RegularPolygon(int n, double side, double x, double y) { 
		this.n = n; 
		this.side = side; 
		this.x = x; 
		this.y = y; 
	}
	
	//Accessor for data fields 
	public int getN() { 
		return n; 
	}
	
	public double getSide() { 
		return side; 
	}
	
	public double getX() { 
		return x; 
	}
	
	public double getY() { 
		return y; 
	}
	
	//Mutators for data fields
	public void setN(int n) { 
		this.n = n; 
	}
	
	public void setSide(double side) { 
		this.side = side; 
	}
	
	public void setX(double x) { 
		this.x = x; 
	}
	
	public void setY(double y) { 
		this.y = y;
	}
	
	//Method to return perimeter of regular polygon
	public double getPerimeter() { 
		return n * side; 
	}
	
	//Method to return area of regular polygon
	public double getArea() { 
		return (n * Math.pow(side, 2)) / (4 * Math.tan(Math.PI / n)); 
	} 
}
