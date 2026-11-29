package net.bitbylogic.commodities.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.model.TpaRequest;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class TpaManager {

    private final CommoditiesPlugin plugin;
    private final Map<UUID, LinkedHashMap<UUID, TpaRequest>> requests = new HashMap<>();

    public TpaManager(CommoditiesPlugin plugin) {
        this.plugin = plugin;
    }

    public long getLifetimeSeconds() {
        long seconds = plugin.getConfig().getLong("Tpa-Lifetime-Seconds", 50);

        if (seconds < 1) {
            plugin.getLogger().warning("Tpa-Lifetime-Seconds must be at least 1, using 1 instead.");
            return 1;
        }

        return seconds;
    }

    public void createRequest(Player requester, Player target) {
        TpaRequest request = new TpaRequest(requester.getUniqueId(), target.getUniqueId());
        LinkedHashMap<UUID, TpaRequest> targetRequests = requests.computeIfAbsent(request.target(), ignored -> new LinkedHashMap<>());

        targetRequests.remove(request.requester());
        targetRequests.put(request.requester(), request);

        Bukkit.getScheduler().runTaskLater(plugin, () -> expireRequest(request), getLifetimeSeconds() * 20);
    }

    public TpaRequest takeRequest(UUID target, UUID requester) {
        LinkedHashMap<UUID, TpaRequest> targetRequests = requests.get(target);

        if (targetRequests == null) {
            return null;
        }

        TpaRequest request = targetRequests.remove(requester);

        if (targetRequests.isEmpty()) {
            requests.remove(target);
        }

        return request;
    }

    public TpaRequest takeLatestRequest(UUID target) {
        LinkedHashMap<UUID, TpaRequest> targetRequests = requests.get(target);

        if (targetRequests == null) {
            return null;
        }

        Map.Entry<UUID, TpaRequest> entry = targetRequests.pollLastEntry();

        if (targetRequests.isEmpty()) {
            requests.remove(target);
        }

        if (entry == null) {
            return null;
        }

        return entry.getValue();
    }

    public List<String> getRequesterNames(UUID target) {
        List<String> names = new ArrayList<>();
        LinkedHashMap<UUID, TpaRequest> targetRequests = requests.get(target);

        if (targetRequests == null) {
            return names;
        }

        for (UUID requester : targetRequests.keySet()) {
            names.add(getName(requester));
        }

        return names;
    }

    public String getName(UUID uuid) {
        OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
        String name = player.getName();

        if (name == null) {
            return uuid.toString();
        }

        return name;
    }

    private void expireRequest(TpaRequest request) {
        LinkedHashMap<UUID, TpaRequest> targetRequests = requests.get(request.target());

        if (targetRequests == null) {
            return;
        }

        if (targetRequests.get(request.requester()) != request) {
            return;
        }

        takeRequest(request.target(), request.requester());

        Player requester = Bukkit.getPlayer(request.requester());
        Player target = Bukkit.getPlayer(request.target());

        if (requester != null) {
            plugin.getMessageManager().send(requester, "Tpa-Request-Expired-Requester", "{player}", getName(request.target()));
        }

        if (target != null) {
            plugin.getMessageManager().send(target, "Tpa-Request-Expired-Target", "{player}", getName(request.requester()));
        }
    }
}
