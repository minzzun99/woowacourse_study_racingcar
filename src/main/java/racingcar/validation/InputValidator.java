package racingcar.validation;

public class InputValidator {
    public static void validateCarName(String input) {
        if (validateNullOrEmpty(input.trim())) {
            throw new IllegalArgumentException("다시 입력해주세요.");
        }

        if (validateLength(input.trim())) {
            throw new IllegalArgumentException("자동차의 이름은 5자 이하로 작성해주세요.");
        }
    }

    public static void validateCounts(String input) {
        if (validateNullOrEmpty(input.trim())) {
            throw new IllegalArgumentException("다시 입력해주세요.");
        }

        if(validateNegativeNumber(Integer.parseInt(input.trim()))) {
            throw new IllegalArgumentException("양수를 입력해주세요.");
        }
    }

    private static boolean validateNegativeNumber(int number) {
        return number < 1;
    }

    private static boolean validateNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }

    private static boolean validateLength(String input) {
        return input.length() > 5;
    }
}
