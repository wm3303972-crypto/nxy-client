package de.nxy.client;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleState {
    private static final Map<String, Boolean> ENABLED = new LinkedHashMap<>();
    private ModuleState() {}
    public static boolean isEnabled(String name) { return ENABLED.getOrDefault(name, false); }
    public static void toggle(String name) { ENABLED.put(name, !isEnabled(name)); }
}
