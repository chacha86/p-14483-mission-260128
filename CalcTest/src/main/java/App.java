import java.util.Scanner;

public class App {
	public void run() {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.print("다항식 입력: ");
			String input = sc.nextLine();
			if (input.equals("exit")) {break;}

			int result = Calc.run(input);
			System.out.println("= " + result);
		}
	}
}
