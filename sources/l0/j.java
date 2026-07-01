package l0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a */
    public static final q.h f3201a = new q.h();

    /* JADX INFO: renamed from: b */
    public static final Object f3202b = new Object();

    /* JADX INFO: renamed from: c */
    public static Z0.f f3203c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? h.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static Z0.f b() {
        Z0.f fVar = new Z0.f();
        f3203c = fVar;
        q.h hVar = f3201a;
        hVar.getClass();
        if (q.g.f3515f.b(hVar, null, fVar)) {
            q.g.b(hVar);
        }
        return f3203c;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0047 A[Catch: all -> 0x0013, TryCatch #2 {, blocks: (B:125:0x000d, B:127:0x0011, B:132:0x001a, B:138:0x002f, B:149:0x0041, B:151:0x0047, B:152:0x004a, B:154:0x004d, B:160:0x0070, B:166:0x0093, B:167:0x0097, B:169:0x00a8, B:177:0x00b6, B:179:0x00bc, B:194:0x00d8, B:197:0x00de, B:200:0x00e5, B:202:0x00ee, B:205:0x00f7, B:206:0x00fa, B:204:0x00f4, B:171:0x00ad, B:172:0x00b0, B:208:0x00fc, B:209:0x00ff, B:147:0x003f, B:146:0x003c), top: B:218:0x000d, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x004d A[Catch: all -> 0x0013, TryCatch #2 {, blocks: (B:125:0x000d, B:127:0x0011, B:132:0x001a, B:138:0x002f, B:149:0x0041, B:151:0x0047, B:152:0x004a, B:154:0x004d, B:160:0x0070, B:166:0x0093, B:167:0x0097, B:169:0x00a8, B:177:0x00b6, B:179:0x00bc, B:194:0x00d8, B:197:0x00de, B:200:0x00e5, B:202:0x00ee, B:205:0x00f7, B:206:0x00fa, B:204:0x00f4, B:171:0x00ad, B:172:0x00b0, B:208:0x00fc, B:209:0x00ff, B:147:0x003f, B:146:0x003c), top: B:218:0x000d, inners: #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.j.c(android.content.Context, boolean):void");
    }
}
