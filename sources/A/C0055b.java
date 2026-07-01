package a;

import android.window.BackEvent;

/* JADX INFO: renamed from: a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0055b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1240c;
    public final int d;

    public C0055b(BackEvent backEvent) {
        C0054a c0054a = C0054a.f1237a;
        float fD = c0054a.d(backEvent);
        float fE = c0054a.e(backEvent);
        float fB = c0054a.b(backEvent);
        int iC = c0054a.c(backEvent);
        this.f1238a = fD;
        this.f1239b = fE;
        this.f1240c = fB;
        this.d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f1238a + ", touchY=" + this.f1239b + ", progress=" + this.f1240c + ", swipeEdge=" + this.d + '}';
    }
}
