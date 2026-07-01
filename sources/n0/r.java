package n0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public U.f f3425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3427c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3428e;

    public r() {
        d();
    }

    public final void a() {
        this.f3427c = this.d ? this.f3425a.g() : this.f3425a.k();
    }

    public final void b(View view, int i) {
        if (this.d) {
            int iB = this.f3425a.b(view);
            U.f fVar = this.f3425a;
            this.f3427c = (Integer.MIN_VALUE == fVar.f743a ? 0 : fVar.l() - fVar.f743a) + iB;
        } else {
            this.f3427c = this.f3425a.e(view);
        }
        this.f3426b = i;
    }

    public final void c(View view, int i) {
        U.f fVar = this.f3425a;
        int iL = Integer.MIN_VALUE == fVar.f743a ? 0 : fVar.l() - fVar.f743a;
        if (iL >= 0) {
            b(view, i);
            return;
        }
        this.f3426b = i;
        if (!this.d) {
            int iE = this.f3425a.e(view);
            int iK = iE - this.f3425a.k();
            this.f3427c = iE;
            if (iK > 0) {
                int iG = (this.f3425a.g() - Math.min(0, (this.f3425a.g() - iL) - this.f3425a.b(view))) - (this.f3425a.c(view) + iE);
                if (iG < 0) {
                    this.f3427c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f3425a.g() - iL) - this.f3425a.b(view);
        this.f3427c = this.f3425a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.f3427c - this.f3425a.c(view);
            int iK2 = this.f3425a.k();
            int iMin = iC - (Math.min(this.f3425a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.f3427c = Math.min(iG2, -iMin) + this.f3427c;
            }
        }
    }

    public final void d() {
        this.f3426b = -1;
        this.f3427c = Integer.MIN_VALUE;
        this.d = false;
        this.f3428e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f3426b + ", mCoordinate=" + this.f3427c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.f3428e + '}';
    }
}
