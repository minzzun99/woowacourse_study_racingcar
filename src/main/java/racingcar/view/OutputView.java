package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    public static void printInputCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
    }

    public static void printInputCounts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void printResultMessage() {
        System.out.println("\n실행 결과");
    }

    public static void printResult(List<Car> cars) {
        for (Car car : cars) {
            String carName = car.getName();
            String nowPosition = printPosition(car.getPosition());

            System.out.println(carName + " : " + nowPosition);
        }
        System.out.println();
    }

    private static String printPosition(int position) {
        StringBuilder positionMessage = new StringBuilder();
        for (int i = 0; i < position; i++) {
            positionMessage.append("-");
        }
        return positionMessage.toString();
    }

    public static void printWinner(List<String> winners) {
        String winner = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winner);
    }
}
