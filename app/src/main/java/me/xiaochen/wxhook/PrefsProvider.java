package me.xiaochen.wxhook;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;

/**
 * Read-only bridge so the hooked WeChat process can read this module's switches.
 * Writes go through the module's own settings Activity into SharedPreferences.
 */
public final class PrefsProvider extends ContentProvider {

    public static final String AUTHORITY = "me.xiaochen.wxhook.prefs";
    public static final Uri CONFIG_URI = Uri.parse("content://" + AUTHORITY + "/config");

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        String caller = getCallingPackage();
        if (caller == null || (!caller.equals(BuildConfig.APPLICATION_ID)
                && !caller.equals(HookEntry.TARGET_PACKAGE))) {
            return null;
        }
        if (!CONFIG_URI.equals(uri)) {
            return null;
        }
        MatrixCursor cursor = new MatrixCursor(new String[]{"config"});
        cursor.addRow(new Object[]{Prefs.loadFromSelf(getContext())});
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return "text/plain";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
