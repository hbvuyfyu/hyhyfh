package L;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends q0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u0 f370q = u0.f(null, WindowInsets.CONSUMED);

    public r0(u0 u0Var, WindowInsets windowInsets) {
        super(u0Var, windowInsets);
    }

    @Override // L.n0, L.s0
    public final void d(View view) {
    }

    @Override // L.n0, L.s0
    public D.c f(int i) {
        return D.c.c(this.f360c.getInsets(t0.a(i)));
    }
}
