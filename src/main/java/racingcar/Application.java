package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import domain.Car;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final int MIN_PICK_NUMBER = 0;
    private static final int MAX_PICK_NUMBER = 9;
    private static final int MOVE_CONDITION_NUMBER = 4;

    private static final String EXCEPTION_CAR_NAME_LENGTH = "자동차 이름은 " + MAX_CAR_NAME_LENGTH + "자 이하만 가능합니다.";
    private static final String EXCEPTION_TRY_NUM_TYPE = "시도 횟수 입력 시 정수만 입력 가능합니다.";
    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String FINAL_WINNER_MESSAGE = "최종 우승자 : ";

    private static final String INPUT_CAR_NAME_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_NUMBER_MESSAGE = "시도할 회수는 몇회인가요?";

    public static void doOneTurn(List<Car> cars) {
        for (Car car: cars) {
            if (shouldMove()) car.updatePosition();
        }
    }

    public static boolean shouldMove() {
        int randomNum = Randoms.pickNumberInRange(MIN_PICK_NUMBER, MAX_PICK_NUMBER);
        return randomNum >= MOVE_CONDITION_NUMBER;
    }

    public static void printCars(List<Car> cars) {
        for (Car car: cars) {
            System.out.println(printCarMoves(car.getName(), car.getPosition()));
        }
        System.out.println();
    }

    public static String printCarMoves(String carName, int carPosition) {
        StringBuilder sb = new StringBuilder();

        sb.append(carName).append(" : ");
        sb.append("-".repeat(carPosition));

        return sb.toString();
    }

    public static String getWinners(List<Car> cars) {
        List<String> resultList = new ArrayList<>();
        String resultString;
        int maxPosition = getMaxPosition(cars);

        for (Car car: cars) {
            if (maxPosition == car.getPosition()) {
                resultList.add(car.getName());
            }
        }

        resultString = String.join(", ", resultList);
        return resultString;
    }

    public static int getMaxPosition(List<Car> cars) {
        int max = 0;
        for (Car car: cars) {
            if (car.getPosition() > max) max = car.getPosition();
        }
        return max;
    }

    public static void validateCarNameLength(List<String> carNames) {
      for (String carName : carNames) {
        if (carName.length() > MAX_CAR_NAME_LENGTH) {
          throw new IllegalArgumentException(EXCEPTION_CAR_NAME_LENGTH);
        }
      }
    }

    public static List<String> parseCarNames() {
      List<String> carNames = Arrays.asList(Console.readLine().split(","));
      validateCarNameLength(carNames);
      return carNames;
    }

    public static int parseTryNum() {
      int tryNum;
      try {
        tryNum = Integer.parseInt(Console.readLine());
      } catch (NumberFormatException e) {
          throw new IllegalArgumentException(EXCEPTION_TRY_NUM_TYPE);
      }
      return tryNum;
    }

    public static List<Car> getCars(List<String> carNames) {
        return createCars(carNames);
    }

    public static List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName: carNames) {
            Car car = Car.of(carName);
            cars.add(car);
        }
        return cars;
    }

    private static void run() {
        List<Car> cars;
        List<String> carNames;
        int tryNum;

        System.out.println(INPUT_CAR_NAME_MESSAGE);
        carNames = parseCarNames();
        cars = getCars(carNames);

        System.out.println(INPUT_TRY_NUMBER_MESSAGE);
        tryNum = parseTryNum();

        System.out.println(EXECUTION_RESULT_MESSAGE);
        for (int i = 0; i < tryNum; i++) {
            doOneTurn(cars);
            printCars(cars);
        }

        System.out.print(FINAL_WINNER_MESSAGE);
        System.out.println(getWinners(cars));
    }

    public static void main(String[] args) {
        Application.run();
    }
}
