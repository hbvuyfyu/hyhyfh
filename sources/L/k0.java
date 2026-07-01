package L;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f346c;

    public k0() {
        this.f346c = new WindowInsets.Builder();
    }

    @Override // L.m0
    public u0 b() {
        a();
        u0 u0VarF = u0.f(null, this.f346c.build());
        u0VarF.f377a.o(this.f352b);
        return u0VarF;
    }

    @Override // L.m0
    public void d(D.c cVar) {
        this.f346c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // L.m0
    public void e(D.c cVar) {
        this.f346c.setSystemGestureInsets(cVar.d());
    }

    @Override // L.m0
    public void f(D.c cVar) {
        this.f346c.setSystemWindowInsets(cVar.d());
    }

    @Override // L.m0
    public void g(D.c cVar) {
        this.f346c.setTappableElementInsets(cVar.d());
    }

    public void h(D.c cVar) {
        this.f346c.setStableInsets(cVar.d());
    }

    public k0(u0 u0Var) {
        WindowInsets.Builder builder;
        super(u0Var);
        WindowInsets windowInsetsE = u0Var.e();
        if (windowInsetsE != null) {
            builder = new WindowInsets.Builder(windowInsetsE);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f346c = builder;
    }
}
