package states;

import core.TrafficLightContext;

public class GreenLightState extends TrafficLightState {
    public GreenLightState(TrafficLightState next, String soundEffectRoute) {
        super(7, 7, 2, soundEffectRoute, next);
    }

    @Override
    public void onNext(TrafficLightContext context) {
        context.setState(getNextState());
    }
}
