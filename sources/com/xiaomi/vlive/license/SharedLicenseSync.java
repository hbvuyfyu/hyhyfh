package com.xiaomi.vlive.license;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class SharedLicenseSync {
    public static String HUB_PACKAGE = LicenseNative.getHubPackage();
    public static String HUB_AUTHORITY = LicenseNative.getHubAuthority();

    public static void tryImportFromHub(Context context) {
        try {
            if (context.getPackageName().equals(LicenseNative.getHubPackage())) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("license_prefs", 0);
            String string = sharedPreferences.getString("stable_device_token", null);
            boolean z2 = string == null || string.isEmpty();
            String string2 = sharedPreferences.getString("license_key", null);
            boolean z3 = string2 == null || string2.isEmpty();
            if (z2 || z3) {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse(LicenseNative.getHubLicenseStateUri()), null, null, null, null);
                if (cursorQuery == null) {
                    return;
                }
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                String string3 = cursorQuery.getString(0);
                String string4 = cursorQuery.getString(1);
                String string5 = cursorQuery.getString(2);
                cursorQuery.close();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (z2 && string3 != null && !string3.isEmpty()) {
                    editorEdit = editorEdit.putString("stable_device_token", string3);
                }
                if (z3 && string4 != null && !string4.isEmpty()) {
                    editorEdit = editorEdit.putString("license_key", string4);
                    try {
                        editorEdit = editorEdit.putLong("expires_at_millis", Long.parseLong(string5));
                    } catch (Exception unused) {
                    }
                }
                editorEdit.apply();
            }
        } catch (Exception unused2) {
        }
    }
}
