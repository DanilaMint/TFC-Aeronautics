package ru.tfc_aeronautics.axle;

import java.util.WeakHashMap;

import com.simibubi.create.content.kinetics.KineticNetwork;

/**
 * Rate-limits overload breaks to one per kinetic network per game tick.
 *
 * <p>Without this guard, after one axle is removed the remaining axles in the same tick could
 * pick a new victim and break several axles at once. Keys are {@link KineticNetwork} object
 * identities (it does not override equals/hashCode); only touched from the server thread.
 */
final class WoodenAxleStressHandler {

    private static final WeakHashMap<KineticNetwork, Long> LAST_BREAK_TICK = new WeakHashMap<>();

    private WoodenAxleStressHandler() {}

    static boolean claim(KineticNetwork network, long gameTime) {
        Long last = LAST_BREAK_TICK.get(network);
        if (last != null && last == gameTime) {
            return false;
        }
        LAST_BREAK_TICK.put(network, gameTime);
        return true;
    }
}
