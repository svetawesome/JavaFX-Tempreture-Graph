
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TempGraphController {

	@FXML
	private Canvas canvas;
	private TempLogic tl = new TempLogic();

	public void initialize() {
		drawGraph();
	}

	@FXML
	void nextPressed(ActionEvent event) {
		GraphicsContext gc = canvas.getGraphicsContext2D();
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		tl.advanceYear();
		drawGraph();
	}

	private void drawGraph() {
		GraphicsContext gc = canvas.getGraphicsContext2D();
		double[] tempt = tl.getTempTable();
		final double gch = canvas.getHeight();
		final double gcw = canvas.getWidth();
		final double spoint = 50;
		final double yax = 50;
		final double xax = 13;
		gc.strokeLine(spoint, 0, spoint, gch - spoint);
		gc.strokeLine(spoint, gch - spoint, gcw, gch - spoint);
		int min = isMin(tempt);
		int max = isMax(tempt);
		gc.strokeText(" " + tl.getThisYear(), gcw / 2, 20);
		for (int i = 0; i < 12; i++) {
			double x = tempt[i];
			if (i == min)
				gc.setFill(Color.BLUE);
			else if (i == max)
				gc.setFill(Color.RED);
			else
				gc.setFill(Color.GRAY);
			gc.strokeText(" " + x, spoint + (gcw / xax) * i, gch - spoint - (x * gch / yax));
			gc.strokeText(" " + (i + 1), spoint + (gcw / xax * (i)), gch - spoint / 2);
			gc.fillRect(spoint + (gcw / xax) * i, gch - spoint - (x * gch / yax), (gcw / xax), x * gch / yax);
		}
		for (int i = 0; i < yax; i = i + 2) {
			gc.strokeText(" " + i + " _", spoint / 2, gch - spoint - (gch / yax) * i);
		}

	}

	public int isMin(double[] tempt) {
		double min = tempt[0];
		int minIndex = 0;
		for (int i = 1; i < 12; i++) {
			if (tempt[i] < min) {
				min = tempt[i];
				minIndex = i;
			}
		}
		return minIndex;
	}

	public int isMax(double[] tempt) {
		double max = tempt[0];
		int maxIndex = 0;
		for (int i = 1; i < 12; i++) {
			if (tempt[i] > max) {
				max = tempt[i];
				maxIndex = i;
			}
		}
		return maxIndex;
	}
}