package lotto.util;

public final class Parser {
    private Parser() {}
    public static int parsePositiveInt(String s) {
        try {
            int v = Integer.parseInt(s.trim());
            if (v <= 0) throw new NumberFormatException();
            return v;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 유효한 양의 정수를 입력해 주세요.");
        }
    }
}