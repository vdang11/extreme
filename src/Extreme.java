
public class Extreme {
	public static int Solution(int[] A) {
		if (A == null || A.length == 0) {
			return -1;
		}
		long sum = 0;
		for (int x : A) {
			sum += x;
		}
		double avg = (double) sum / A.length;
		double maxDeviation = -1;
		int index = -1;
		for (int i = 0; i < A.length; i++) {
			double currentDeviation = Math.abs(A[i] - avg);
			if (currentDeviation > maxDeviation) {
				maxDeviation = currentDeviation;
				index = i;
			}

		}
		return index;
	}

	public static void main(String[] args) {
		int[] A = { 9, 4, -3, -10 };
		System.out.println(Solution(A));

	}
}
