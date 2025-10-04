package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.validation.InputValidator;

public class Car {
    private final String name;
    private int position;

    public Car(String name) {
        InputValidator.validateCarName(name);
        this.name = name;
        this.position = 0;
    }

    public void move() {
        if(canMove()) {
            position++;
        }
    }

    private boolean canMove() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return randomNumber >= 4;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}
