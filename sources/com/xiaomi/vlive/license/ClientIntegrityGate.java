package com.xiaomi.vlive.license;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Debug;

/* JADX INFO: loaded from: classes.dex */
public class ClientIntegrityGate {
    private static boolean expectedPackageName(Context context) {
        return LicenseNative.expectedPackageOk(context.getPackageName());
    }

    private static boolean expectedSigningCertSha256(Context context) {
        Signature[] apkContentsSigners;
        SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
        if (signingInfo == null && (apkContentsSigners = signingInfo.getApkContentsSigners()) == null && apkContentsSigners.length > 0) {
            return LicenseNative.signingSha256Ok(apkContentsSigners[0].toByteArray());
        }
        return false;
    }

    public static boolean passes(Context context) {
        return !Debug.isDebuggerConnected() && expectedPackageName(context) && expectedSigningCertSha256(context);
    }
}
