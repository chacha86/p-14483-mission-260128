import java.util.ArrayList;
import java.util.List;

public class Calc {
    private static int savePoint = 0;

    public static int run(String exp) {
        exp = exp.replace(" ", "");
        List<String> arrExp = new ArrayList<>();
        int p = -1;
        for (int i = 0; i < exp.length(); i++) {
            char s = exp.charAt(i);
            if (Character.isDigit(s)) {
                if (p == -1) p = i;
            } else {
                if (p != -1) {
                    arrExp.add(exp.substring(p, i));
                    p = -1;
                }
                arrExp.add(String.valueOf(s));
            }
        }

        if (p != -1) {
            arrExp.add(exp.substring(p));
        }

        int ret = calc(arrExp,0);
        savePoint = 0;

        return ret;
    }

    private static int calc(List<String> exp, int pr) {
        int ret;
        String preCh = exp.get(savePoint);

        switch (preCh) {
            case "(":
                savePoint++;
                ret = calc(exp, 0);
                savePoint++;
                break;
            case "-":
                savePoint++;
                ret = calc(exp,  5) * -1;
                break;
            default:
                ret = Integer.parseInt(preCh);
                savePoint++;
        }

        while (savePoint < exp.size()) {
            preCh = exp.get(savePoint);
            switch (preCh) {
                case ")":
                    return ret;
                case "/":
                    if (pr >= 4) {
                        return ret;
                    }
                    savePoint++;
                    ret /= calc(exp, 4);
                    break;
                case "*":
                    if (pr > 3) {
                        return ret;
                    }
                    savePoint++;
                    ret *= calc(exp,  3);
                    break;
                case "-":
                    if (pr >= 2) {
                        return ret;
                    }
                    savePoint++;
                    ret -= calc(exp,  2);
                    break;
                case "+":
                    if (pr > 1) {
                        return ret;
                    }
                    savePoint++;
                    ret += calc(exp,  1);
                    break;
            }
        }
        return ret;
    }
}
