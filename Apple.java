public class Apple {
	public Color color;
	public int size;

	Apple() {}

	Apple(Color color , int size) {
		this.color = color;
		this.size = size;
	}
}


class Color {
	public byte r, g, b;

	Color(byte r , byte g , byte b){
		this.r = r;
		this.g = g;
		this.b = b;
	}
}
