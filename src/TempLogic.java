
public class TempLogic {
	private double[][] tempTable = { { 15, 16, 14, 22, 26, 29, 31, 31, 29, 25, 20, 16 },
			{ 15, 14, 19, 21, 27, 30, 32, 34, 36, 24, 19, 15 }, { 16, 17, 17, 23, 25, 28, 30, 31, 29, 26, 21, 17 },
			{ 13, 14, 18, 22, 26, 29, 31, 32, 30, 25, 20, 14 }, { 15, 16, 19, 24, 28, 31, 33, 33, 29, 24, 18, 16 } };
	private int startYear;
	private int index;

	public TempLogic() {
		startYear = 2020;
		index = 0;

	}

	public int getThisYear() {
		return startYear + index;
	}

	public double[] getTempTable() {
		return tempTable[index];

	}

	public void advanceYear() {
		index = index + 1;

		if (index > 4) {
			index = 0;
		}
	}
}
