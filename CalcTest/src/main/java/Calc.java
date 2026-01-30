public class Calc {
	static int index;

	public static int run(String input) {
		index = 0;
		String[] line = input.split(" ");

		int acc = Integer.parseInt(line[index]);
		index = 1;

		return calculate(line, acc);
	}

	static int calculate(String[] line, int acc) {
		if (index >= line.length) {
			return acc;
		}

		String op = line[index];
		int num = Integer.parseInt(line[index + 1]);
		index += 2;

		if(op.equals("+")) return calculate(line, acc + num);
		else if(op.equals("-")) return calculate(line, acc - num);
		else if(op.equals("*")) return calculate(line, acc * num);

		throw new IllegalArgumentException("Unknown operator " + op);
	}

}
