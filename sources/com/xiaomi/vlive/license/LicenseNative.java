package com.xiaomi.vlive.license;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class LicenseNative {
    static {
        System.loadLibrary("verifus_license");
    }

    public static native int evaluateLicense(Context context, int i);

    public static native boolean expectedPackageOk(String str);

    public static native String getHubAuthority();

    public static native String getHubLicenseStateUri();

    public static native String getHubPackage();

    public static native String getServerBaseUrl();

    public static native boolean signingSha256Ok(byte[] bArr);

    public static native String vaultXorDecode(String str, String str2);

    public static native String vaultXorEncode(String str, String str2);

    public static native boolean verifyResponseJson(String str);
}
