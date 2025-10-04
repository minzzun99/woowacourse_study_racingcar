package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validation.InputValidation;
import java.util.Arrays;
import java.util.List;

public class InputView {
    public static List<String> inputCarName() {
        String input = Console.readLine();
        InputValidation.validateCarName(input);
        String[] inputNames = input.split(",");

        return Arrays.asList(inputNames);
    }

    public static int inputCounts() {
        String input = Console.readLine();
        InputValidation.validateCounts(input);
        return Integer.parseInt(input);
    }
}
