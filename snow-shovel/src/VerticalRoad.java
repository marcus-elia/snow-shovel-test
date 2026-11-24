
public class VerticalRoad extends Road {
	private int xCenter;
	
	public VerticalRoad(int x, int w, int squareSize) {
		super(w, squareSize);
		xCenter = Math.floorDiv(x, squareSize) * squareSize;
	}
	
	@Override
	public boolean isInRoad(int topLeftX, int topLeftY, int squareSize) {
		int squareCenterX = topLeftX + squareSize / 2;
		int tileDifference = Math.floorDiv(squareCenterX - xCenter , squareSize);
		return tileDifference >= -halfWidth && tileDifference < halfWidth;
	}
}
