import java.util.*;

class Main2 {

	static class Interval {
		int start, end;

		Interval(int s, int e) {
			start = s;
			end = e;
		}
	}

	public static void main(String[] args) {

		Interval[] arr = {
				new Interval(1, 3),
				new Interval(2, 6),
				new Interval(8, 10),
				new Interval(9, 12)
		};

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {

				if (arr[j].start > arr[j + 1].start) {
		0			Interval temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		Stack<Interval> st = new Stack<>();

		for (Interval curr : arr) {

			if (st.isEmpty()) {
				st.push(curr);
			}
			else {
				Interval top = st.peek();

				if (curr.start <= top.end) {

					st.pop();

					st.push(new Interval(
							top.start,
							Math.max(top.end, curr.end)
					));

				}
				else {
					st.push(curr);
				}
			}
		}

		System.out.println("Merged Intervals:");

		for (Interval in : st) {
			System.out.println(
					"[" + in.start + ", " + in.end + "]"
			);
		}
	}
}