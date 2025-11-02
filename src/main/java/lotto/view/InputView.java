package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Money;
import lotto.util.Parser;

public final class InputView {
    private InputView() {}

    public static Money readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        int amount = Parser.parsePositiveInt(Console.readLine());
        return Money.of(amount);
    }
}