package L;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f331e;

    public g0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f331e = windowInsetsAnimation;
    }

    @Override // L.h0
    public final long a() {
        return this.f331e.getDurationMillis();
    }

    @Override // L.h0
    public final float b() {
        return this.f331e.getInterpolatedFraction();
    }

    @Override // L.h0
    public final int c() {
        return this.f331e.getTypeMask();
    }

    @Override // L.h0
    public final void d(float f2) {
        this.f331e.setFraction(f2);
    }
}
