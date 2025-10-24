package states;

import core.TrafficLightContext;

public class AmberLightState extends TrafficLightState {
    public AmberLightState(TrafficLightState next, String soundEffectRoute) {
        super(5, 1, 1, soundEffectRoute, next);
    }

    @Override
    public void onNext(TrafficLightContext context) {
        context.setState(getNextState());
    }
}
