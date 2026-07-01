package androidx.recyclerview.widget;

import U.f;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import l.AbstractC0266z;
import n0.C0285m;
import n0.C0290s;
import n0.C0291t;
import n0.C0292u;
import n0.C0293v;
import n0.G;
import n0.H;
import n0.I;
import n0.N;
import n0.S;
import n0.T;
import n0.r;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends H implements S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final r f1610A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0290s f1611B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f1612C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int[] f1613D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0291t f1615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f1616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1623y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0292u f1624z;

    public LinearLayoutManager(int i) {
        this.f1614p = 1;
        this.f1618t = false;
        this.f1619u = false;
        this.f1620v = false;
        this.f1621w = true;
        this.f1622x = -1;
        this.f1623y = Integer.MIN_VALUE;
        this.f1624z = null;
        this.f1610A = new r();
        this.f1611B = new C0290s();
        this.f1612C = 2;
        this.f1613D = new int[2];
        Z0(i);
        c(null);
        if (this.f1618t) {
            this.f1618t = false;
            l0();
        }
    }

    public void A0(T t2, int[] iArr) {
        int i;
        int iL = t2.f3267a != -1 ? this.f1616r.l() : 0;
        if (this.f1615q.f3436f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void B0(T t2, C0291t c0291t, C0285m c0285m) {
        int i = c0291t.d;
        if (i < 0 || i >= t2.b()) {
            return;
        }
        c0285m.a(i, Math.max(0, c0291t.f3437g));
    }

    public final int C0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1616r;
        boolean z2 = !this.f1621w;
        return AbstractC0266z.d(t2, fVar, J0(z2), I0(z2), this, this.f1621w);
    }

    public final int D0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1616r;
        boolean z2 = !this.f1621w;
        return AbstractC0266z.e(t2, fVar, J0(z2), I0(z2), this, this.f1621w, this.f1619u);
    }

    public final int E0(T t2) {
        if (v() == 0) {
            return 0;
        }
        G0();
        f fVar = this.f1616r;
        boolean z2 = !this.f1621w;
        return AbstractC0266z.f(t2, fVar, J0(z2), I0(z2), this, this.f1621w);
    }

    public final int F0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f1614p == 1) ? 1 : Integer.MIN_VALUE : this.f1614p == 0 ? 1 : Integer.MIN_VALUE : this.f1614p == 1 ? -1 : Integer.MIN_VALUE : this.f1614p == 0 ? -1 : Integer.MIN_VALUE : (this.f1614p != 1 && S0()) ? -1 : 1 : (this.f1614p != 1 && S0()) ? 1 : -1;
    }

    public final void G0() {
        if (this.f1615q == null) {
            C0291t c0291t = new C0291t();
            c0291t.f3432a = true;
            c0291t.h = 0;
            c0291t.i = 0;
            c0291t.f3439k = null;
            this.f1615q = c0291t;
        }
    }

    public final int H0(N n2, C0291t c0291t, T t2, boolean z2) {
        int i;
        int i2 = c0291t.f3434c;
        int i3 = c0291t.f3437g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                c0291t.f3437g = i3 + i2;
            }
            V0(n2, c0291t);
        }
        int i4 = c0291t.f3434c + c0291t.h;
        while (true) {
            if ((!c0291t.f3440l && i4 <= 0) || (i = c0291t.d) < 0 || i >= t2.b()) {
                break;
            }
            C0290s c0290s = this.f1611B;
            c0290s.f3429a = 0;
            c0290s.f3430b = false;
            c0290s.f3431c = false;
            c0290s.d = false;
            T0(n2, t2, c0291t, c0290s);
            if (!c0290s.f3430b) {
                int i5 = c0291t.f3433b;
                int i6 = c0290s.f3429a;
                c0291t.f3433b = (c0291t.f3436f * i6) + i5;
                if (!c0290s.f3431c || c0291t.f3439k != null || !t2.f3272g) {
                    c0291t.f3434c -= i6;
                    i4 -= i6;
                }
                int i7 = c0291t.f3437g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    c0291t.f3437g = i8;
                    int i9 = c0291t.f3434c;
                    if (i9 < 0) {
                        c0291t.f3437g = i8 + i9;
                    }
                    V0(n2, c0291t);
                }
                if (z2 && c0290s.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - c0291t.f3434c;
    }

    public final View I0(boolean z2) {
        return this.f1619u ? M0(0, v(), z2) : M0(v() - 1, -1, z2);
    }

    public final View J0(boolean z2) {
        return this.f1619u ? M0(v() - 1, -1, z2) : M0(0, v(), z2);
    }

    public final int K0() {
        View viewM0 = M0(v() - 1, -1, false);
        if (viewM0 == null) {
            return -1;
        }
        return H.H(viewM0);
    }

    @Override // n0.H
    public final boolean L() {
        return true;
    }

    public final View L0(int i, int i2) {
        int i3;
        int i4;
        G0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.f1616r.e(u(i)) < this.f1616r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.f1614p == 0 ? this.f3236c.t(i, i2, i3, i4) : this.d.t(i, i2, i3, i4);
    }

    public final View M0(int i, int i2, boolean z2) {
        G0();
        int i3 = z2 ? 24579 : 320;
        return this.f1614p == 0 ? this.f3236c.t(i, i2, i3, 320) : this.d.t(i, i2, i3, 320);
    }

    public View N0(N n2, T t2, int i, int i2, int i3) {
        G0();
        int iK = this.f1616r.k();
        int iG = this.f1616r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iH = H.H(viewU);
            if (iH >= 0 && iH < i3) {
                if (((I) viewU.getLayoutParams()).f3246a.h()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1616r.e(viewU) < iG && this.f1616r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int O0(int i, N n2, T t2, boolean z2) {
        int iG;
        int iG2 = this.f1616r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -Y0(-iG2, n2, t2);
        int i3 = i + i2;
        if (!z2 || (iG = this.f1616r.g() - i3) <= 0) {
            return i2;
        }
        this.f1616r.o(iG);
        return iG + i2;
    }

    public final int P0(int i, N n2, T t2, boolean z2) {
        int iK;
        int iK2 = i - this.f1616r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -Y0(iK2, n2, t2);
        int i3 = i + i2;
        if (!z2 || (iK = i3 - this.f1616r.k()) <= 0) {
            return i2;
        }
        this.f1616r.o(-iK);
        return i2 - iK;
    }

    public final View Q0() {
        return u(this.f1619u ? 0 : v() - 1);
    }

    @Override // n0.H
    public final void R(RecyclerView recyclerView) {
    }

    public final View R0() {
        return u(this.f1619u ? v() - 1 : 0);
    }

    @Override // n0.H
    public View S(View view, int i, N n2, T t2) {
        int iF0;
        X0();
        if (v() != 0 && (iF0 = F0(i)) != Integer.MIN_VALUE) {
            G0();
            b1(iF0, (int) (this.f1616r.l() * 0.33333334f), false, t2);
            C0291t c0291t = this.f1615q;
            c0291t.f3437g = Integer.MIN_VALUE;
            c0291t.f3432a = false;
            H0(n2, c0291t, t2, true);
            View viewL0 = iF0 == -1 ? this.f1619u ? L0(v() - 1, -1) : L0(0, v()) : this.f1619u ? L0(0, v()) : L0(v() - 1, -1);
            View viewR0 = iF0 == -1 ? R0() : Q0();
            if (!viewR0.hasFocusable()) {
                return viewL0;
            }
            if (viewL0 != null) {
                return viewR0;
            }
        }
        return null;
    }

    public final boolean S0() {
        return C() == 1;
    }

    @Override // n0.H
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View viewM0 = M0(0, v(), false);
            accessibilityEvent.setFromIndex(viewM0 == null ? -1 : H.H(viewM0));
            accessibilityEvent.setToIndex(K0());
        }
    }

    public void T0(N n2, T t2, C0291t c0291t, C0290s c0290s) {
        int iG;
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = c0291t.b(n2);
        if (viewB == null) {
            c0290s.f3430b = true;
            return;
        }
        I i3 = (I) viewB.getLayoutParams();
        if (c0291t.f3439k == null) {
            if (this.f1619u == (c0291t.f3436f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f1619u == (c0291t.f3436f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        I i4 = (I) viewB.getLayoutParams();
        Rect rectJ = this.f3235b.J(viewB);
        int i5 = rectJ.left + rectJ.right;
        int i6 = rectJ.top + rectJ.bottom;
        int iW = H.w(d(), this.f3244n, this.f3242l, F() + E() + ((ViewGroup.MarginLayoutParams) i4).leftMargin + ((ViewGroup.MarginLayoutParams) i4).rightMargin + i5, ((ViewGroup.MarginLayoutParams) i4).width);
        int iW2 = H.w(e(), this.f3245o, this.f3243m, D() + G() + ((ViewGroup.MarginLayoutParams) i4).topMargin + ((ViewGroup.MarginLayoutParams) i4).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) i4).height);
        if (u0(viewB, iW, iW2, i4)) {
            viewB.measure(iW, iW2);
        }
        c0290s.f3429a = this.f1616r.c(viewB);
        if (this.f1614p == 1) {
            if (S0()) {
                iD = this.f3244n - F();
                iD2 = iD - this.f1616r.d(viewB);
            } else {
                int iE = E();
                iD = this.f1616r.d(viewB) + iE;
                iD2 = iE;
            }
            if (c0291t.f3436f == -1) {
                i2 = c0291t.f3433b;
                iG = i2 - c0290s.f3429a;
            } else {
                iG = c0291t.f3433b;
                i2 = c0290s.f3429a + iG;
            }
        } else {
            iG = G();
            int iD3 = this.f1616r.d(viewB) + iG;
            if (c0291t.f3436f == -1) {
                iD = c0291t.f3433b;
                i = iD - c0290s.f3429a;
            } else {
                i = c0291t.f3433b;
                iD = c0290s.f3429a + i;
            }
            int i7 = i;
            i2 = iD3;
            iD2 = i7;
        }
        H.N(viewB, iD2, iG, iD, i2);
        if (i3.f3246a.h() || i3.f3246a.k()) {
            c0290s.f3431c = true;
        }
        c0290s.d = viewB.hasFocusable();
    }

    public void U0(N n2, T t2, r rVar, int i) {
    }

    public final void V0(N n2, C0291t c0291t) {
        if (!c0291t.f3432a || c0291t.f3440l) {
            return;
        }
        int i = c0291t.f3437g;
        int i2 = c0291t.i;
        if (c0291t.f3436f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.f1616r.f() - i) + i2;
            if (this.f1619u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.f1616r.e(viewU) < iF || this.f1616r.n(viewU) < iF) {
                        W0(n2, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.f1616r.e(viewU2) < iF || this.f1616r.n(viewU2) < iF) {
                    W0(n2, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.f1619u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.f1616r.b(viewU3) > i6 || this.f1616r.m(viewU3) > i6) {
                    W0(n2, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.f1616r.b(viewU4) > i6 || this.f1616r.m(viewU4) > i6) {
                W0(n2, i8, i9);
                return;
            }
        }
    }

    public final void W0(N n2, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                j0(i);
                n2.f(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            j0(i3);
            n2.f(viewU2);
        }
    }

    public final void X0() {
        if (this.f1614p == 1 || !S0()) {
            this.f1619u = this.f1618t;
        } else {
            this.f1619u = !this.f1618t;
        }
    }

    public final int Y0(int i, N n2, T t2) {
        if (v() != 0 && i != 0) {
            G0();
            this.f1615q.f3432a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            b1(i2, iAbs, true, t2);
            C0291t c0291t = this.f1615q;
            int iH0 = H0(n2, c0291t, t2, false) + c0291t.f3437g;
            if (iH0 >= 0) {
                if (iAbs > iH0) {
                    i = i2 * iH0;
                }
                this.f1616r.o(-i);
                this.f1615q.f3438j = i;
                return i;
            }
        }
        return 0;
    }

    public final void Z0(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(D.f.b("invalid orientation:", i));
        }
        c(null);
        if (i != this.f1614p || this.f1616r == null) {
            f fVarA = f.a(this, i);
            this.f1616r = fVarA;
            this.f1610A.f3425a = fVarA;
            this.f1614p = i;
            l0();
        }
    }

    @Override // n0.S
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < H.H(u(0))) != this.f1619u ? -1 : 1;
        return this.f1614p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public void a1(boolean z2) {
        c(null);
        if (this.f1620v == z2) {
            return;
        }
        this.f1620v = z2;
        l0();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    @Override // n0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b0(n0.N r18, n0.T r19) {
        /*
            Method dump skipped, instruction units count: 1173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.b0(n0.N, n0.T):void");
    }

    public final void b1(int i, int i2, boolean z2, T t2) {
        int iK;
        this.f1615q.f3440l = this.f1616r.i() == 0 && this.f1616r.f() == 0;
        this.f1615q.f3436f = i;
        int[] iArr = this.f1613D;
        iArr[0] = 0;
        iArr[1] = 0;
        A0(t2, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z3 = i == 1;
        C0291t c0291t = this.f1615q;
        int i3 = z3 ? iMax2 : iMax;
        c0291t.h = i3;
        if (!z3) {
            iMax = iMax2;
        }
        c0291t.i = iMax;
        if (z3) {
            c0291t.h = this.f1616r.h() + i3;
            View viewQ0 = Q0();
            C0291t c0291t2 = this.f1615q;
            c0291t2.f3435e = this.f1619u ? -1 : 1;
            int iH = H.H(viewQ0);
            C0291t c0291t3 = this.f1615q;
            c0291t2.d = iH + c0291t3.f3435e;
            c0291t3.f3433b = this.f1616r.b(viewQ0);
            iK = this.f1616r.b(viewQ0) - this.f1616r.g();
        } else {
            View viewR0 = R0();
            C0291t c0291t4 = this.f1615q;
            c0291t4.h = this.f1616r.k() + c0291t4.h;
            C0291t c0291t5 = this.f1615q;
            c0291t5.f3435e = this.f1619u ? 1 : -1;
            int iH2 = H.H(viewR0);
            C0291t c0291t6 = this.f1615q;
            c0291t5.d = iH2 + c0291t6.f3435e;
            c0291t6.f3433b = this.f1616r.e(viewR0);
            iK = (-this.f1616r.e(viewR0)) + this.f1616r.k();
        }
        C0291t c0291t7 = this.f1615q;
        c0291t7.f3434c = i2;
        if (z2) {
            c0291t7.f3434c = i2 - iK;
        }
        c0291t7.f3437g = iK;
    }

    @Override // n0.H
    public final void c(String str) {
        if (this.f1624z == null) {
            super.c(str);
        }
    }

    @Override // n0.H
    public void c0(T t2) {
        this.f1624z = null;
        this.f1622x = -1;
        this.f1623y = Integer.MIN_VALUE;
        this.f1610A.d();
    }

    public final void c1(int i, int i2) {
        this.f1615q.f3434c = this.f1616r.g() - i2;
        C0291t c0291t = this.f1615q;
        c0291t.f3435e = this.f1619u ? -1 : 1;
        c0291t.d = i;
        c0291t.f3436f = 1;
        c0291t.f3433b = i2;
        c0291t.f3437g = Integer.MIN_VALUE;
    }

    @Override // n0.H
    public final boolean d() {
        return this.f1614p == 0;
    }

    @Override // n0.H
    public final void d0(Parcelable parcelable) {
        if (parcelable instanceof C0292u) {
            this.f1624z = (C0292u) parcelable;
            l0();
        }
    }

    public final void d1(int i, int i2) {
        this.f1615q.f3434c = i2 - this.f1616r.k();
        C0291t c0291t = this.f1615q;
        c0291t.d = i;
        c0291t.f3435e = this.f1619u ? 1 : -1;
        c0291t.f3436f = -1;
        c0291t.f3433b = i2;
        c0291t.f3437g = Integer.MIN_VALUE;
    }

    @Override // n0.H
    public final boolean e() {
        return this.f1614p == 1;
    }

    @Override // n0.H
    public final Parcelable e0() {
        C0292u c0292u = this.f1624z;
        if (c0292u != null) {
            C0292u c0292u2 = new C0292u();
            c0292u2.f3441a = c0292u.f3441a;
            c0292u2.f3442b = c0292u.f3442b;
            c0292u2.f3443c = c0292u.f3443c;
            return c0292u2;
        }
        C0292u c0292u3 = new C0292u();
        if (v() <= 0) {
            c0292u3.f3441a = -1;
            return c0292u3;
        }
        G0();
        boolean z2 = this.f1617s ^ this.f1619u;
        c0292u3.f3443c = z2;
        if (z2) {
            View viewQ0 = Q0();
            c0292u3.f3442b = this.f1616r.g() - this.f1616r.b(viewQ0);
            c0292u3.f3441a = H.H(viewQ0);
            return c0292u3;
        }
        View viewR0 = R0();
        c0292u3.f3441a = H.H(viewR0);
        c0292u3.f3442b = this.f1616r.e(viewR0) - this.f1616r.k();
        return c0292u3;
    }

    @Override // n0.H
    public final void h(int i, int i2, T t2, C0285m c0285m) {
        if (this.f1614p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        G0();
        b1(i > 0 ? 1 : -1, Math.abs(i), true, t2);
        B0(t2, this.f1615q, c0285m);
    }

    @Override // n0.H
    public final void i(int i, C0285m c0285m) {
        boolean z2;
        int i2;
        C0292u c0292u = this.f1624z;
        if (c0292u == null || (i2 = c0292u.f3441a) < 0) {
            X0();
            z2 = this.f1619u;
            i2 = this.f1622x;
            if (i2 == -1) {
                i2 = z2 ? i - 1 : 0;
            }
        } else {
            z2 = c0292u.f3443c;
        }
        int i3 = z2 ? -1 : 1;
        for (int i4 = 0; i4 < this.f1612C && i2 >= 0 && i2 < i; i4++) {
            c0285m.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // n0.H
    public final int j(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public int k(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public int l(T t2) {
        return E0(t2);
    }

    @Override // n0.H
    public final int m(T t2) {
        return C0(t2);
    }

    @Override // n0.H
    public int m0(int i, N n2, T t2) {
        if (this.f1614p == 1) {
            return 0;
        }
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public int n(T t2) {
        return D0(t2);
    }

    @Override // n0.H
    public final void n0(int i) {
        this.f1622x = i;
        this.f1623y = Integer.MIN_VALUE;
        C0292u c0292u = this.f1624z;
        if (c0292u != null) {
            c0292u.f3441a = -1;
        }
        l0();
    }

    @Override // n0.H
    public int o(T t2) {
        return E0(t2);
    }

    @Override // n0.H
    public int o0(int i, N n2, T t2) {
        if (this.f1614p == 0) {
            return 0;
        }
        return Y0(i, n2, t2);
    }

    @Override // n0.H
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iH = i - H.H(u(0));
        if (iH >= 0 && iH < iV) {
            View viewU = u(iH);
            if (H.H(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // n0.H
    public I r() {
        return new I(-2, -2);
    }

    @Override // n0.H
    public final boolean v0() {
        if (this.f3243m != 1073741824 && this.f3242l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n0.H
    public void x0(RecyclerView recyclerView, int i) {
        C0293v c0293v = new C0293v(recyclerView.getContext());
        c0293v.f3444a = i;
        y0(c0293v);
    }

    @Override // n0.H
    public boolean z0() {
        return this.f1624z == null && this.f1617s == this.f1620v;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1614p = 1;
        this.f1618t = false;
        this.f1619u = false;
        this.f1620v = false;
        this.f1621w = true;
        this.f1622x = -1;
        this.f1623y = Integer.MIN_VALUE;
        this.f1624z = null;
        this.f1610A = new r();
        this.f1611B = new C0290s();
        this.f1612C = 2;
        this.f1613D = new int[2];
        G gI = H.I(context, attributeSet, i, i2);
        Z0(gI.f3231a);
        boolean z2 = gI.f3233c;
        c(null);
        if (z2 != this.f1618t) {
            this.f1618t = z2;
            l0();
        }
        a1(gI.d);
    }
}
