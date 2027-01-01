package me.xiaochen.wxhook;

import android.content.Context;
import android.database.Cursor;

import java.util.HashMap;
import java.util.Map;

/** Switch storage shared between the settings Activity and the hooked WeChat process. */
public final class Prefs {

    private static final String PREF_NAME = "mywxhook_config";
    private static final String KEY_CONFIG = "config_text";
    private static volatile String cached = null;

    private Prefs() {
    }

    static String loadFromSelf(Context context) {
        if (context == null) return "";
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_CONFIG, "");
    }

    public static void save(Context context, String configText) {
        cached = configText;
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_CONFIG, configText)
                .apply();
    }

    public static String load(Context context) {
        if (context == null) return "";
        if (BuildConfig.APPLICATION_ID.equals(context.getPackageName())) {
            return loadFromSelf(context);
        }
        if (cached != null) return cached;
        try (Cursor c = context.getContentResolver().query(
                PrefsProvider.CONFIG_URI, null, null, null, null)) {
            if (c != null && c.moveToFirst()) {
                cached = c.getString(0);
                return cached;
            }
        } catch (Throwable ignored) {
        }
        cached = "";
        return cached;
    }

    public static boolean isEnabled(Context context, String key) {
        String text = load(context);
        if (text == null || text.length() == 0) return false;
        String line = "\n" + key + "=";
        int at = text.indexOf(line);
        if (at < 0) return false;
        int start = at + line.length();
        int end = text.indexOf('\n', start);
        if (end < 0) end = text.length();
        return "true".equals(text.substring(start, end).trim());
    }

    public static Map<String, String> parse(String configText) {
        Map<String, String> map = new HashMap<>();
        if (configText == null) return map;
        for (String line : configText.split("\n")) {
            int eq = line.indexOf('=');
            if (eq > 0) {
                map.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
            }
        }
        return map;
    }

    public static String build(Map<String, Boolean> states) {
        StringBuilder sb = new StringBuilder();
        for (FeatureCatalog.Group g : FeatureCatalog.GROUPS) {
            for (FeatureCatalog.Item item : g.items) {
                Boolean on = states.get(item.key);
                sb.append(item.key).append('=').append(Boolean.TRUE.equals(on)).append('\n');
            }
        }
        return sb.toString();
    }

    public static String defaultConfig() {
        return build(new HashMap<String, Boolean>());
    }
}
