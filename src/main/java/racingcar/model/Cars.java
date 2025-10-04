package racingcar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>();
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> getWinner() {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition()) {
                winners.add(car.getName());
            }
        }

        return winners;
    }

    private int maxPosition() {
        List<Car> sortedCars = new ArrayList<>(cars);
        Collections.sort(sortedCars, (o1, o2) -> o2.getPosition() - o1.getPosition());
        return sortedCars.get(0).getPosition();
    }
}
