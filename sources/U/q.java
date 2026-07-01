package U;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f762a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f764c;
    public u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f766f;

    public q(u uVar) {
        this.f763b = uVar;
        this.f764c = uVar;
    }

    public final void a() {
        this.f762a = 1;
        this.f764c = this.f763b;
        this.f766f = 0;
    }

    public final boolean b() {
        V.a aVarB = this.f764c.f777b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.d).get(iA + aVarB.f292a) == 0) || this.f765e == 65039;
    }
}
