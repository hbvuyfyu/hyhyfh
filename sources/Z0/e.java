package Z0;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final Handler h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f1217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1218c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f1220f = new d(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f1221g = new d(this, 1);

    public e(ContextWrapper contextWrapper, b bVar) {
        this.f1216a = bVar;
        this.f1218c = contextWrapper.getPackageName();
    }

    public static void a(e eVar, View view) {
        AccessibilityEvent accessibilityEventObtain;
        eVar.getClass();
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (Build.VERSION.SDK_INT >= 30) {
                accessibilityEventObtain = M.c.a();
                accessibilityEventObtain.setEventType(64);
            } else {
                accessibilityEventObtain = AccessibilityEvent.obtain(64);
            }
            accessibilityEventObtain.setClassName(Toast.class.getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            view.dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public final void b() {
        if (this.d) {
            Handler handler = h;
            handler.removeCallbacks(this.f1220f);
            boolean z2 = Looper.myLooper() == Looper.getMainLooper();
            d dVar = this.f1221g;
            if (z2) {
                dVar.run();
            } else {
                handler.removeCallbacks(dVar);
                handler.post(dVar);
            }
        }
    }
}
