package L;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a */
    public final u0 f351a;

    /* JADX INFO: renamed from: b */
    public D.c[] f352b;

    public m0() {
        this(new u0());
    }

    public final void a() {
        D.c[] cVarArr = this.f352b;
        if (cVarArr != null) {
            D.c cVarF = cVarArr[0];
            D.c cVarF2 = cVarArr[1];
            u0 u0Var = this.f351a;
            if (cVarF2 == null) {
                cVarF2 = u0Var.f377a.f(2);
            }
            if (cVarF == null) {
                cVarF = u0Var.f377a.f(1);
            }
            f(D.c.a(cVarF, cVarF2));
            D.c cVar = this.f352b[Z0.i.G(16)];
            if (cVar != null) {
                e(cVar);
            }
            D.c cVar2 = this.f352b[Z0.i.G(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            D.c cVar3 = this.f352b[Z0.i.G(64)];
            if (cVar3 != null) {
                g(cVar3);
            }
        }
    }

    public abstract u0 b();

    public void c(int i, D.c cVar) {
        if (this.f352b == null) {
            this.f352b = new D.c[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.f352b[Z0.i.G(i2)] = cVar;
            }
        }
    }

    public abstract void d(D.c cVar);

    public abstract void e(D.c cVar);

    public abstract void f(D.c cVar);

    public abstract void g(D.c cVar);

    public m0(u0 u0Var) {
        this.f351a = u0Var;
    }
}
