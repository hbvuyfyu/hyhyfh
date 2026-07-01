package n0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: n0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0282j extends K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0284l f3375a;

    public C0282j(C0284l c0284l) {
        this.f3375a = c0284l;
    }

    @Override // n0.K
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0284l c0284l = this.f3375a;
        int iComputeVerticalScrollRange = c0284l.f3397s.computeVerticalScrollRange();
        int i3 = c0284l.f3396r;
        int i4 = iComputeVerticalScrollRange - i3;
        int i5 = c0284l.f3382a;
        c0284l.f3398t = i4 > 0 && i3 >= i5;
        int iComputeHorizontalScrollRange = c0284l.f3397s.computeHorizontalScrollRange();
        int i6 = c0284l.f3395q;
        boolean z2 = iComputeHorizontalScrollRange - i6 > 0 && i6 >= i5;
        c0284l.f3399u = z2;
        boolean z3 = c0284l.f3398t;
        if (!z3 && !z2) {
            if (c0284l.f3400v != 0) {
                c0284l.f(0);
                return;
            }
            return;
        }
        if (z3) {
            float f2 = i3;
            c0284l.f3390l = (int) ((((f2 / 2.0f) + iComputeVerticalScrollOffset) * f2) / iComputeVerticalScrollRange);
            c0284l.f3389k = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (c0284l.f3399u) {
            float f3 = iComputeHorizontalScrollOffset;
            float f4 = i6;
            c0284l.f3393o = (int) ((((f4 / 2.0f) + f3) * f4) / iComputeHorizontalScrollRange);
            c0284l.f3392n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
        }
        int i7 = c0284l.f3400v;
        if (i7 == 0 || i7 == 1) {
            c0284l.f(1);
        }
    }
}
