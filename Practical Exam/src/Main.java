
public class Main {
	public static void main(String[] args) {
		int[][] intervals = {{1,3},{2,5},{5,7},{8,9},{4,9},{2,7}};

		for (int i = 0; i < intervals.length - 1; i++) {
			for (int j = 0; j < intervals.length - i - 1; j++) {

				if (intervals[j][0] > intervals[j + 1][0]) {
					int[] temp = intervals[j];
					intervals[j] = intervals[j + 1];
					intervals[j + 1] = temp;
				}
			}
		}
		int start = intervals[0][0];
		int end = intervals[0][1];

		for (int i = 1; i < intervals.length; i++) {

			if (intervals[i][0] <= end) {
				end = Math.max(end, intervals[i][1]);
			} else {
				System.out.println(start + " " + end);

				start = intervals[i][0];
				end = intervals[i][1];
			}
		}

		System.out.println(start + " " + end);


	}
}