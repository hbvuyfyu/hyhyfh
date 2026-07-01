package com.xiaomi.vlive.license;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class SharedLicenseProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("license_prefs", 0);
        String string = sharedPreferences.getString("stable_device_token", null);
        String string2 = sharedPreferences.getString("license_key", null);
        String strValueOf = String.valueOf(sharedPreferences.getLong("expires_at_millis", 0L));
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"install_token", "bound_key", "expires_ms"});
        if (string != null && !string.isEmpty()) {
            Object[] objArr = new Object[3];
            objArr[0] = string;
            if (string2 == null) {
                string2 = "";
            }
            objArr[1] = string2;
            objArr[2] = strValueOf;
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
