package I;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n0.e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f258a = new e0(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f260c;
    public static final o.j d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new k());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f259b = threadPoolExecutor;
        f260c = new Object();
        d = new o.j(0);
    }

    public static g a(String str, Context context, d dVar, int i) {
        e0 e0Var = f258a;
        Typeface typeface = (Typeface) e0Var.f(str);
        if (typeface != null) {
            return new g(typeface);
        }
        try {
            D0.f fVarA = c.a(context, dVar);
            int i2 = 1;
            i[] iVarArr = (i[]) fVarA.f98b;
            int i3 = fVarA.f97a;
            if (i3 != 0) {
                i2 = i3 != 1 ? -3 : -2;
            } else if (iVarArr != null && iVarArr.length != 0) {
                int length = iVarArr.length;
                i2 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    int i5 = iVarArr[i4].f264e;
                    if (i5 == 0) {
                        i4++;
                    } else if (i5 >= 0) {
                        i2 = i5;
                    }
                }
            }
            if (i2 != 0) {
                return new g(i2);
            }
            Typeface typefaceA = D.h.a(context, iVarArr, i);
            if (typefaceA == null) {
                return new g(-3);
            }
            e0Var.j(str, typefaceA);
            return new g(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(-1);
        }
    }
}
