package core;

import states.BlueLightState;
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

    // Ahora recibe específicamente un BlueLightState como prototipo para obtener su sonido
    public void next(BlueLightState blue) {
        if (currentState == null) return;

        boolean coinHeads = Math.random() < 0.5; // true = cara (transición normal), false = cruz (ir a azul)

        if (coinHeads) {
            // Transición normal
            setState(currentState.getNextState());
        } else {
            // Ir a azul: creamos un BlueLightState que guarda el estado objetivo (el siguiente del actual)
            String blueSound = (blue != null) ? blue.getSoundEffectRoute() : null;
            TrafficLightState targetAfterBlue = currentState.getNextState();
            setState(new BlueLightState(targetAfterBlue, blueSound));
        }
    }

}
