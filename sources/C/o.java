package C;

import U.t;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f56b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f57c;

    public /* synthetic */ o(Object obj, int i, Object obj2) {
        this.f55a = i;
        this.f56b = obj;
        this.f57c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55a) {
            case 0:
                ((b) this.f56b).h((Typeface) this.f57c);
                return;
            case 1:
                final ControllerFragment controllerFragment = (ControllerFragment) this.f56b;
                final boolean zBooleanValue = t.a0((String) this.f57c, 2).booleanValue();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: f1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ControllerFragment controllerFragment2 = controllerFragment;
                        controllerFragment2.getClass();
                        if (zBooleanValue) {
                            t.g("Saved");
                        } else {
                            t.g("Switch error");
                        }
                        controllerFragment2.f2123W.f2195r.c();
                        controllerFragment2.f2123W.f2195r.setEnabled(true);
                    }
                });
                return;
            default:
                Runnable runnable = (Runnable) this.f57c;
                g.n nVar = (g.n) this.f56b;
                nVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    nVar.a();
                }
        }
    }
}
