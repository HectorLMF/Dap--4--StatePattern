package states;

import core.TrafficLightContext;

public class RedLightState extends TrafficLightState {
    public RedLightState(TrafficLightState next, String soundEffectRoute) {
        super(10, 10, 0, soundEffectRoute, next);
    }

    @Override
    public void onNext(TrafficLightContext context) {
        context.setState(getNextState());
    }
}
