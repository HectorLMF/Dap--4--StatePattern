package states;

import core.TrafficLightContext;

public class BlueLightState extends TrafficLightState {
    // Guarda el estado objetivo al que debe ir después de los 7s de azul
    private final TrafficLightState targetAfterBlue;

    public BlueLightState(TrafficLightState targetAfterBlue, String soundEffectRoute) {
        super(7, 7, 3, soundEffectRoute, targetAfterBlue);
        this.targetAfterBlue = targetAfterBlue;
    }

    @Override
    public void onNext(TrafficLightContext context) {
        // Tras el periodo azul, ir al estado objetivo que se había guardado
        context.setState(targetAfterBlue);
    }
}
