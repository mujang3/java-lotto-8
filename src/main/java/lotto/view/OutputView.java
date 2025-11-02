package lotto.view;

import lotto.Lotto;
import java.util.List;

public final class OutputView {
    private OutputView() {}

    public static void printBought(int count, List<Lotto> tickets) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
        for (Lotto t : tickets) System.out.println(t);
        System.out.println();
    }
}