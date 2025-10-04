package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private Cars cars;
    private int racingCounts;

    public void startRacing() {
        initRacing();
        progressRacing();
        finishRacing();
    }

    private void initRacing() {
        OutputView.printInputCarName();
        initCars(InputView.inputCarName());

        OutputView.printInputCounts();
        racingCounts = InputView.inputCounts();
    }

    private void initCars(List<String> carNames) {
        List<Car> inputCars = new ArrayList<>();
        for (String carName : carNames) {
            inputCars.add(new Car(carName));
        }
        cars = new Cars(inputCars);
    }

    private void progressRacing() {
        OutputView.printResultMessage();
        for (int i = 0; i < racingCounts; i++) {
            moveCars();
            OutputView.printResult(cars.getCars());
        }
    }

    private void moveCars() {
        for(Car car : cars.getCars()) {
            car.move();
        }
    }

    private void finishRacing() {
        OutputView.printWinner(cars.getWinner());
    }
}
