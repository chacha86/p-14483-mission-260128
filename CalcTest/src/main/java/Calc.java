public class Calc {
	static int index;

	public static int run(String input) {
		index = 0;
		// -(10 + 5) == -15
		String[] line = input
			.replace("(", " ( ")
			.replace(")", " ) ")
			.trim()
			.split("\\s+");
		int result = plusAndMinus(line);

		return result;
	}

	public static int plusAndMinus(String[] line) {
		int acc = multiplyAndDivide(line);

		while (index < line.length) {
			String op = line[index]; // index 증가로 operator 상태
			if (!op.equals("+") && !op.equals("-")) {
				break; // 덧셈 뺄셈이 아니면 바로 리턴
			}

			index++; // 연산자 소비, operand 상태
			int secondOperand = multiplyAndDivide(line);

			if (op.equals("+")) {
				acc += secondOperand;
			} else {
				acc -= secondOperand;
			}
		}

		return acc;
	}

	public static int multiplyAndDivide(String[] line) {
		int acc = isDigitAndEnd(line);

		while (index < line.length) {
			String op = line[index]; // index 증가로 operator 상태
			if (!op.equals("*") && !op.equals("/")) {
				break; // 곱셈 나눗셈이 아니면 바로 리턴
			}

			index++; // 연산자 소비, operand 상태
			int secondOperand = isDigitAndEnd(line);

			if (op.equals("*")) {
				acc *= secondOperand;
			} else {
				acc /= secondOperand;
			}
		}
		return acc;
	}

	public static int isDigitAndEnd(String[] line) {
		if (index >= line.length) {
			throw new IllegalArgumentException("end");
		}

		if (line[index].equals("-")) { // 빼기 부호 처리
			index++; // - 연산자 소비, ( 혹은 숫자 operator 상태
			return -isDigitAndEnd(line);
		}

		if (line[index].equals("(")) { // 괄호 처리
			index++; // 열린 괄호 소비, operator 상태
			int value = plusAndMinus(line); // 사칙 연산 함수들 호출

			if (index >= line.length || !line[index].equals(")")) {
				throw new IllegalArgumentException("miss ')'");
			}

			index++; // 닫힌 괄호 소비, operator 상태
			return value;
		}
		try {
			return Integer.parseInt(line[index++]);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("not Number");
		}
	}

}
