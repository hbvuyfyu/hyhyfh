package a;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: a.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0069p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0069p f1281a = new C0069p();

    public final OnBackInvokedCallback a(p1.a aVar) {
        q1.d.e(aVar, "onBackInvoked");
        return new C0068o(0, aVar);
    }

    public final void b(Object obj, int i, Object obj2) {
        q1.d.e(obj, "dispatcher");
        q1.d.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        q1.d.e(obj, "dispatcher");
        q1.d.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
