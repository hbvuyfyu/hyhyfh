package t;

import java.util.ArrayList;
import r.AbstractC0314e;
import r.C0311b;
import r.C0312c;
import r.C0315f;

/* JADX INFO: loaded from: classes.dex */
public final class h extends C0321d {

    /* JADX INFO: renamed from: q0 */
    public float f3806q0 = -1.0f;
    public int r0 = -1;

    /* JADX INFO: renamed from: s0 */
    public int f3807s0 = -1;

    /* JADX INFO: renamed from: t0 */
    public C0320c f3808t0 = this.f3685J;

    /* JADX INFO: renamed from: u0 */
    public int f3809u0 = 0;
    public boolean v0;

    public h() {
        this.f3693R.clear();
        this.f3693R.add(this.f3808t0);
        int length = this.f3692Q.length;
        for (int i = 0; i < length; i++) {
            this.f3692Q[i] = this.f3808t0;
        }
    }

    @Override // t.C0321d
    public final boolean A() {
        return this.v0;
    }

    @Override // t.C0321d
    public final boolean B() {
        return this.v0;
    }

    @Override // t.C0321d
    public final void Q(C0312c c0312c, boolean z2) {
        if (this.f3695T == null) {
            return;
        }
        C0320c c0320c = this.f3808t0;
        c0312c.getClass();
        int iN = C0312c.n(c0320c);
        if (this.f3809u0 == 1) {
            this.f3700Y = iN;
            this.f3701Z = 0;
            L(this.f3695T.k());
            O(0);
            return;
        }
        this.f3700Y = 0;
        this.f3701Z = iN;
        O(this.f3695T.q());
        L(0);
    }

    public final void R(int i) {
        this.f3808t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.f3809u0 == i) {
            return;
        }
        this.f3809u0 = i;
        ArrayList arrayList = this.f3693R;
        arrayList.clear();
        if (this.f3809u0 == 1) {
            this.f3808t0 = this.f3684I;
        } else {
            this.f3808t0 = this.f3685J;
        }
        arrayList.add(this.f3808t0);
        C0320c[] c0320cArr = this.f3692Q;
        int length = c0320cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c0320cArr[i2] = this.f3808t0;
        }
    }

    @Override // t.C0321d
    public final void b(C0312c c0312c, boolean z2) {
        C0322e c0322e = (C0322e) this.f3695T;
        if (c0322e == null) {
            return;
        }
        Object objI = c0322e.i(2);
        Object objI2 = c0322e.i(4);
        C0321d c0321d = this.f3695T;
        boolean z3 = c0321d != null && c0321d.f3729p0[0] == 2;
        if (this.f3809u0 == 0) {
            objI = c0322e.i(3);
            objI2 = c0322e.i(5);
            C0321d c0321d2 = this.f3695T;
            z3 = c0321d2 != null && c0321d2.f3729p0[1] == 2;
        }
        if (this.v0) {
            C0320c c0320c = this.f3808t0;
            if (c0320c.f3673c) {
                C0315f c0315fK = c0312c.k(c0320c);
                c0312c.d(c0315fK, this.f3808t0.d());
                if (this.r0 != -1) {
                    if (z3) {
                        c0312c.f(c0312c.k(objI2), c0315fK, 0, 5);
                    }
                } else if (this.f3807s0 != -1 && z3) {
                    C0315f c0315fK2 = c0312c.k(objI2);
                    c0312c.f(c0315fK, c0312c.k(objI), 0, 5);
                    c0312c.f(c0315fK2, c0315fK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            C0315f c0315fK3 = c0312c.k(this.f3808t0);
            c0312c.e(c0315fK3, c0312c.k(objI), this.r0, 8);
            if (z3) {
                c0312c.f(c0312c.k(objI2), c0315fK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f3807s0 != -1) {
            C0315f c0315fK4 = c0312c.k(this.f3808t0);
            C0315f c0315fK5 = c0312c.k(objI2);
            c0312c.e(c0315fK4, c0315fK5, -this.f3807s0, 8);
            if (z3) {
                c0312c.f(c0315fK4, c0312c.k(objI), 0, 5);
                c0312c.f(c0315fK5, c0315fK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f3806q0 != -1.0f) {
            C0315f c0315fK6 = c0312c.k(this.f3808t0);
            C0315f c0315fK7 = c0312c.k(objI2);
            float f2 = this.f3806q0;
            C0311b c0311bL = c0312c.l();
            c0311bL.d.g(c0315fK6, -1.0f);
            c0311bL.d.g(c0315fK7, f2);
            c0312c.c(c0311bL);
        }
    }

    @Override // t.C0321d
    public final boolean c() {
        return true;
    }

    @Override // t.C0321d
    public final C0320c i(int i) {
        int iA = AbstractC0314e.a(i);
        if (iA != 1) {
            if (iA != 2) {
                if (iA != 3) {
                    if (iA != 4) {
                        return null;
                    }
                }
            }
            if (this.f3809u0 == 0) {
                return this.f3808t0;
            }
            return null;
        }
        if (this.f3809u0 == 1) {
            return this.f3808t0;
        }
        return null;
    }
}
