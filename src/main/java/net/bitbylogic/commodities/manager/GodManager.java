package net.bitbylogic.commodities.manager;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class GodManager {

    private final Set<UUID> godPlayers = new HashSet<>();

    public boolean toggleGod(UUID uuid) {
        if (godPlayers.remove(uuid)) {
            return false;
        }

        godPlayers.add(uuid);
        return true;
    }

    public boolean isGod(UUID uuid) {
        return godPlayers.contains(uuid);
    }

    public void removeGod(UUID uuid) {
        godPlayers.remove(uuid);
    }
}
