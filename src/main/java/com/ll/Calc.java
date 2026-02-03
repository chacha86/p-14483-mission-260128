package com.ll;

public class Calc {
    public static int run(String expr) {

        //공백제거
        expr = expr.trim();

        //expr이 숫자로만 구성될 경우 - 형변환
        if (!expr.contains(" ")) {
            return Integer.parseInt(expr);
        }

        //괄호 밖의 연산자 찾기
        int index = findIndex(expr, "+-");
        if (index == -1) {
            index = findIndex(expr, "*/");
        }

        //연산자 찾은 경우 계산
        if (index != -1) {
            String s1 = expr.substring(0, index);
            String s2 = expr.substring(index + 3);
            char op = expr.charAt(index + 1);

            return switch (op) {
                case '+' -> run(s1) + run(s2);
                case '-' -> run(s1) - run(s2);
                case '*' -> run(s1) * run(s2);
                case '/' -> run(s1) / run(s2);
                default -> 0;
            };
        }

        //연산자 찾기 못했으나 괄호로 시작하고 끝나는경우 괄호 제거
        if (expr.startsWith("(") && expr.endsWith(")")) {
            return run(expr.substring(1, expr.length() - 1));
        }

        //연산자 찾지 못했으나 -로 시작하는 경우 단항 마이너스 처리
        if (expr.startsWith("-")) {
            return -1 * run(expr.substring(1));
        }

        return 0;
    }

    private static int findIndex(String expr, String op) {
        int depth = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);

            if (c == '(') depth++;
            else if (c == ')') depth--;

            if (depth == 0 && i > 0 && i < expr.length() - 1) {
                if (expr.charAt(i - 1) == ' ' && expr.charAt(i + 1) == ' ') {
                    if (op.indexOf(c) != -1) {
                        return i - 1;
                    }
                }
            }

        }
        return -1;

    }
}