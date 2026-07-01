package com.xiaomi.vlive.license;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaDrm;
import android.os.Build;
import android.provider.Settings;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class LicenseChecker {
    private static final String KEY_EXPIRES = "expires_at_millis";
    private static final String KEY_LICENSE = "license_key";
    private static final String PREFS_NAME = "license_prefs";
    private static final String SERVER_URL = null;
    private Context context;
    private String deviceId;
    private SharedPreferences prefs;

    public LicenseChecker(Context context) {
        this.context = context;
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
        LicenseVault.tryRestoreFromExternal(context);
        SharedLicenseSync.tryImportFromHub(context);
        this.deviceId = resolveStableDeviceId(this.prefs, sha256(Settings.Secure.getString(context.getContentResolver(), "android_id") + "|" + getMediaDrmId(context) + "|" + Build.FINGERPRINT + "|" + Build.HARDWARE + "|" + Build.BOARD + "|" + Build.BOOTLOADER + "|" + Build.DEVICE + "|" + Build.PRODUCT));
        LicenseVault.syncFromPrefs(context);
    }

    public static String doHttpGet(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            int responseCode = httpURLConnection.getResponseCode();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((responseCode < 200 || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    httpURLConnection.disconnect();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String doHttpPost(String str, String str2) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(str2.getBytes("UTF-8"));
            outputStream.flush();
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((responseCode < 200 || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    httpURLConnection.disconnect();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String formatRemaining(int i) {
        return i <= 0 ? "00d 00:00" : String.format("%dd %02d:%02d", Integer.valueOf(i / 86400), Integer.valueOf((i % 86400) / 3600), Integer.valueOf((i % 3600) / 60));
    }

    public static String getMediaDrmId(Context context) {
        try {
            MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            mediaDrm.close();
            if (propertyByteArray == null) {
                return "no_drm";
            }
            StringBuilder sb = new StringBuilder();
            for (byte b2 : propertyByteArray) {
                sb.append(String.format("%02x", Integer.valueOf(b2 & 255)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "no_drm";
        }
    }

    public static String getServerUrl() {
        return LicenseNative.getServerBaseUrl();
    }

    private static String resolveStableDeviceId(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString("stable_device_token", null);
        if (string == null || string.isEmpty()) {
            String string2 = sharedPreferences.getString(KEY_LICENSE, null);
            if (string2 == null || string2.isEmpty()) {
                sharedPreferences.edit().putString("stable_device_token", UUID.randomUUID().toString()).apply();
            } else {
                sharedPreferences.edit().putString("stable_device_token", str).apply();
            }
        }
        String string3 = sharedPreferences.getString("stable_device_token", null);
        return string3 != null ? string3.length() == 64 ? string3 : sha256(string3) : str;
    }

    public static String sha256(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                str = null;
                sb.append(String.format("%02x", Integer.valueOf(b2 & 255)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public void clearLicense() {
        LicenseVault.wipe(this.context);
        this.prefs.edit().remove(KEY_LICENSE).remove(KEY_EXPIRES).apply();
    }

    public String doDeviceCheck() {
        return doHttpPost(getServerUrl() + "/api/device-check", "{\"device_hash\":\"" + this.deviceId + "\"}");
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getRemainingSeconds() {
        int i = (int) ((this.prefs.getLong(KEY_EXPIRES, 0L) - System.currentTimeMillis()) / 1000);
        if (i <= 0) {
            return 0;
        }
        return i;
    }

    public String getSavedKey() {
        return this.prefs.getString(KEY_LICENSE, null);
    }

    public boolean hasSavedLicense() {
        return LicenseNative.evaluateLicense(this.context, 0) == 0;
    }

    public boolean isLicenseTimeExpired() {
        return LicenseNative.evaluateLicense(this.context, 1) != 0;
    }

    public void saveLicense(String str, int i) {
        this.prefs.edit().putString(KEY_LICENSE, str).putLong(KEY_EXPIRES, System.currentTimeMillis() + (((long) i) * 1000)).apply();
        LicenseVault.syncFromPrefs(this.context);
    }
}
