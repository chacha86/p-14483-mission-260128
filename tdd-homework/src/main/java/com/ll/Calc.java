package com.ll;

public class Calc {
    public static int run(String inputStr) {
        inputStr = inputStr.trim();

        // 괄호 제거
        if (inputStr.startsWith("(") && inputStr.endsWith(")")) {
            int level = 0;
            boolean isWrapped = true;

            for (int i = 0; i < inputStr.length() - 1; i++) {
                char operator = inputStr.charAt(i);
                if (operator == '(') level++;
                else if (operator == ')') level--;

                if (level == 0) {
                    isWrapped = false;
                    break;
                }
            }

            if (isWrapped) {
                return run(inputStr.substring(1, inputStr.length() - 1));
            }
        }

        // 더하기 빼기 구현
        int splitIdx = -1;
        int level2 = 0;
        for (int i = inputStr.length() - 1; i >= 0; i--) {
            char operator = inputStr.charAt(i);
            if (operator == ')') level2++;
            else if (operator == '(') level2--;
            else if (level2 == 0 && (operator == '+' || operator == '-')) {
                // 연산자 앞뒤 공백 확인
                if (i > 0 && i < inputStr.length() - 1 && inputStr.charAt(i - 1) == ' ' && inputStr.charAt(i + 1) == ' ') {
                    splitIdx = i;
                    break;
                }
            }
        }

        if (splitIdx != -1) {
            String left = inputStr.substring(0, splitIdx).trim();
            String right = inputStr.substring(splitIdx + 1).trim();
            if (inputStr.charAt(splitIdx) == '+') return run(left) + run(right);
            return run(left) - run(right);
        }

        // 곱하기 나누기 구현
        int level3 = 0;
        for (int i = inputStr.length() - 1; i >= 0; i--) {
            char operator = inputStr.charAt(i);
            if (operator == ')') level3++;
            else if (operator == '(') level3--;
            else if (level3 == 0 && (operator == '*' || operator == '/')) {
                if (i > 0 && i < inputStr.length() - 1 && inputStr.charAt(i - 1) == ' ' && inputStr.charAt(i + 1) == ' ') {
                    splitIdx = i;
                    break;
                }
            }
        }

        if (splitIdx != -1) {
            String left = inputStr.substring(0, splitIdx).trim();
            String right = inputStr.substring(splitIdx + 1).trim();
            if (inputStr.charAt(splitIdx) == '*') return run(left) * run(right);
            return run(left) / run(right);
        }

        // 단항 마이너스 처리
        if (inputStr.startsWith("-")) {
            return -1 * run(inputStr.substring(1).trim());
        }

        // 숫자 반환
        return Integer.parseInt(inputStr.replace(" ", ""));
    }
}