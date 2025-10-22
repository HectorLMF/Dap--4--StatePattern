package core;

import states.TrafficLightState;

public class TrafficLightContext {
    private TrafficLightState currentState;

    public TrafficLightContext(TrafficLightState initialState) {
        this.currentState = initialState;
    }

    public void setState(TrafficLightState state) {
        this.currentState = state;
    }

    public TrafficLightState getState() {
        return currentState;
    }

    public void next() {
        currentState.onNext(this);
    }
}
