package com.xiaomi.vlive.license;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class LicenseVault {
    private static final String VAULT_FILE = ".vf_license_vault";

    private static String decryptXorFromPackage(String str, String str2) {
        return LicenseNative.vaultXorDecode(str, str2);
    }

    private static File externalVaultFile(Context context) {
        return new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "Verifus"), VAULT_FILE);
    }

    public static void persistVaultDual(Context context, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), VAULT_FILE));
            fileOutputStream.write(str.getBytes("UTF-8"));
            fileOutputStream.close();
            File fileExternalVaultFile = externalVaultFile(context);
            File parentFile = fileExternalVaultFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileExternalVaultFile);
            fileOutputStream2.write(str.getBytes("UTF-8"));
            fileOutputStream2.close();
        } catch (Exception unused) {
        }
    }

    public static void syncFromPrefs(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("license_prefs", 0);
            String string = sharedPreferences.getString("stable_device_token", null);
            String string2 = sharedPreferences.getString("license_key", null);
            long j2 = sharedPreferences.getLong("expires_at_millis", 0L);
            if (string == null || string.isEmpty() || string2 == null || string2.isEmpty()) {
                wipe(context);
                return;
            }
            persistVaultDual(context, xorWithSeed(string + "\n" + string2 + "\n" + String.valueOf(j2), context.getPackageName()));
        } catch (Exception unused) {
        }
    }

    public static void tryRestoreFromExternal(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("license_prefs", 0);
            String string = sharedPreferences.getString("license_key", null);
            if (string == null || string.isEmpty()) {
                File fileExternalVaultFile = externalVaultFile(context);
                if (!fileExternalVaultFile.exists()) {
                    fileExternalVaultFile = new File(context.getFilesDir(), VAULT_FILE);
                    if (fileExternalVaultFile.exists()) {
                        return;
                    }
                }
                FileInputStream fileInputStream = new FileInputStream(fileExternalVaultFile);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                String strTrim = new String(bArr, "UTF-8").trim();
                if (strTrim.isEmpty()) {
                    String[] strArrSplit = decryptXorFromPackage(strTrim, context.getPackageName()).split("\n");
                    if (strArrSplit.length >= 3) {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        long j2 = Long.parseLong(strArrSplit[2]);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString("stable_device_token", str);
                        editorEdit.putString("license_key", str2);
                        editorEdit.putLong("expires_at_millis", j2);
                        editorEdit.apply();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void wipe(Context context) {
        try {
            new File(context.getFilesDir(), VAULT_FILE).delete();
            externalVaultFile(context).delete();
        } catch (Exception unused) {
        }
    }

    private static String xorWithSeed(String str, String str2) {
        return LicenseNative.vaultXorEncode(str, str2);
    }
}
