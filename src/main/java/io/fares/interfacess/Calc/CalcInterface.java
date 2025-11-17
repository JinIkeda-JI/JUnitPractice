package io.fares.interfacess.Calc;

import io.fares.domain.FareDetail;

public interface CalcInterface {
    public abstract int calc(double inputedDistance);

    public abstract FareDetail storeValues(double inputedDistance, int totalMoney);
}
