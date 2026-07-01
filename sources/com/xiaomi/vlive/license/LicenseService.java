package com.xiaomi.vlive.license;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class LicenseService extends Service {
    public LicenseChecker checker;
    public boolean running;

    public class CheckThread extends Thread {
        public LicenseService service;

        public CheckThread(LicenseService licenseService) {
            this.service = licenseService;
            setDaemon(true);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0000 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r11 = this;
            L0:
                com.xiaomi.vlive.license.LicenseService r0 = r11.service
                boolean r1 = r0.running
                if (r1 == 0) goto Laa
                r1 = 3600000(0x36ee80, double:1.7786363E-317)
                java.lang.Thread.sleep(r1)     // Catch: java.lang.InterruptedException -> Ld
                goto L13
            Ld:
                com.xiaomi.vlive.license.LicenseService r0 = r11.service
                boolean r1 = r0.running
                if (r1 == 0) goto Laa
            L13:
                com.xiaomi.vlive.license.LicenseService r0 = r11.service
                com.xiaomi.vlive.license.LicenseChecker r1 = r0.checker
                java.lang.String r2 = r1.getSavedKey()
                if (r2 == 0) goto L8a
                java.lang.String r3 = com.xiaomi.vlive.license.LicenseChecker.getServerUrl()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>(r3)
                java.lang.String r3 = "/api/check"
                r4.append(r3)
                java.lang.String r3 = r4.toString()
                java.lang.String r5 = r1.getDeviceId()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "{\"key\":\""
                r6.<init>(r7)
                r6.append(r2)
                java.lang.String r7 = "\",\"device_hash\":\""
                r6.append(r7)
                r6.append(r5)
                java.lang.String r7 = "\"}"
                r6.append(r7)
                java.lang.String r6 = r6.toString()
                java.lang.String r4 = com.xiaomi.vlive.license.LicenseChecker.doHttpPost(r3, r6)
                if (r4 == 0) goto L84
                org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84
                r5.<init>(r4)     // Catch: java.lang.Exception -> L84
                java.lang.String r6 = "valid"
                boolean r7 = r5.has(r6)     // Catch: java.lang.Exception -> L84
                if (r7 == 0) goto L80
                boolean r7 = r5.getBoolean(r6)     // Catch: java.lang.Exception -> L84
                if (r7 == 0) goto L8a
                java.lang.String r6 = "remaining_ms"
                long r6 = r5.getLong(r6)     // Catch: java.lang.Exception -> L84
                boolean r9 = com.xiaomi.vlive.license.LicenseNative.verifyResponseJson(r4)     // Catch: java.lang.Exception -> L84
                if (r9 != 0) goto L77
                r1.clearLicense()     // Catch: java.lang.Exception -> L84
                goto L8a
            L77:
                r8 = 1000(0x3e8, double:4.94E-321)
                long r6 = r6 / r8
                int r6 = (int) r6     // Catch: java.lang.Exception -> L84
                r1.saveLicense(r2, r6)     // Catch: java.lang.Exception -> L84
                goto L0
            L80:
                r1.clearLicense()     // Catch: java.lang.Exception -> L84
                goto L8a
            L84:
                boolean r3 = r1.hasSavedLicense()
                if (r3 != 0) goto L0
            L8a:
                com.xiaomi.vlive.license.LicenseService r0 = r11.service
                com.xiaomi.vlive.license.LicenseChecker r1 = r0.checker
                r1.clearLicense()
                android.content.Intent r1 = new android.content.Intent
                java.lang.Class<com.xiaomi.vlive.license.LicenseActivity> r2 = com.xiaomi.vlive.license.LicenseActivity.class
                r1.<init>(r0, r2)
                java.lang.String r2 = "key_expired"
                r3 = 1
                r1.putExtra(r2, r3)
                r2 = 268468224(0x10008000, float:2.5342157E-29)
                r1.setFlags(r2)
                r0.startActivity(r1)
                r0.stopSelf()
            Laa:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.vlive.license.LicenseService.CheckThread.run():void");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.running = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.checker = new LicenseChecker(this);
        this.running = true;
        new CheckThread(this).start();
        return 1;
    }
}
