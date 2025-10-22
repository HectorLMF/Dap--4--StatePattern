package states;

import core.TrafficLightContext;

public class GreenEndingState extends TrafficLightState {
    public GreenEndingState(TrafficLightState next, String soundEffectRoute) {
        super(3, 1, 2, soundEffectRoute, next);
    }

    @Override
    public void onNext(TrafficLightContext context) {
        context.setState(getNextState());
    }
}
