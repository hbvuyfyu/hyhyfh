package n0;

import L.C0011l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m0.AbstractC0271a;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0011l f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f3235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C.j f3236c;
    public final C.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0293v f3237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3239g;
    public final boolean h;
    public final boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3241k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3242l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3245o;

    public H() {
        F f2 = new F(this, 0);
        F f3 = new F(this, 1);
        this.f3236c = new C.j(f2);
        this.d = new C.j(f3);
        this.f3238f = false;
        this.f3239g = false;
        this.h = true;
        this.i = true;
    }

    public static int A(View view) {
        Rect rect = ((I) view.getLayoutParams()).f3247b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int H(View view) {
        return ((I) view.getLayoutParams()).f3246a.b();
    }

    public static G I(Context context, AttributeSet attributeSet, int i, int i2) {
        G g2 = new G();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0271a.f3209a, i, i2);
        g2.f3231a = typedArrayObtainStyledAttributes.getInt(0, 1);
        g2.f3232b = typedArrayObtainStyledAttributes.getInt(10, 1);
        g2.f3233c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        g2.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return g2;
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        I i5 = (I) view.getLayoutParams();
        Rect rect = i5.f3247b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) i5).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) i5).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) i5).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) i5).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int w(boolean r4, int r5, int r6, int r7, int r8) {
        /*
            int r5 = r5 - r7
            r7 = 0
            int r5 = java.lang.Math.max(r7, r5)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L1d
            if (r8 < 0) goto L12
        L10:
            r6 = r3
            goto L30
        L12:
            if (r8 != r1) goto L1a
            if (r6 == r2) goto L22
            if (r6 == 0) goto L1a
            if (r6 == r3) goto L22
        L1a:
            r6 = r7
            r8 = r6
            goto L30
        L1d:
            if (r8 < 0) goto L20
            goto L10
        L20:
            if (r8 != r1) goto L24
        L22:
            r8 = r5
            goto L30
        L24:
            if (r8 != r0) goto L1a
            if (r6 == r2) goto L2e
            if (r6 != r3) goto L2b
            goto L2e
        L2b:
            r8 = r5
            r6 = r7
            goto L30
        L2e:
            r8 = r5
            r6 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.H.w(boolean, int, int, int, int):int");
    }

    public static int z(View view) {
        Rect rect = ((I) view.getLayoutParams()).f3247b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int B() {
        RecyclerView recyclerView = this.f3235b;
        AbstractC0297z adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.f3235b;
        WeakHashMap weakHashMap = L.S.f299a;
        return recyclerView.getLayoutDirection();
    }

    public final int D() {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int J(N n2, T t2) {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView == null || recyclerView.f1666k == null || !e()) {
            return 1;
        }
        return this.f3235b.f1666k.a();
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((I) view.getLayoutParams()).f3247b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f3235b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f3235b.f1664j;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean L();

    public void O(int i) {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            int iF = recyclerView.f1656e.f();
            for (int i2 = 0; i2 < iF; i2++) {
                recyclerView.f1656e.e(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void P(int i) {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            int iF = recyclerView.f1656e.f();
            for (int i2 = 0; i2 < iF; i2++) {
                recyclerView.f1656e.e(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void Q(RecyclerView recyclerView) {
    }

    public abstract void R(RecyclerView recyclerView);

    public abstract View S(View view, int i, N n2, T t2);

    public void T(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f3235b;
        N n2 = recyclerView.f1652b;
        T t2 = recyclerView.f1654c0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z2 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f3235b.canScrollVertically(-1) && !this.f3235b.canScrollHorizontally(-1) && !this.f3235b.canScrollHorizontally(1)) {
            z2 = false;
        }
        accessibilityEvent.setScrollable(z2);
        AbstractC0297z abstractC0297z = this.f3235b.f1666k;
        if (abstractC0297z != null) {
            accessibilityEvent.setItemCount(abstractC0297z.a());
        }
    }

    public final void U(View view, M.k kVar) {
        W wI = RecyclerView.I(view);
        if (wI == null || wI.h() || ((ArrayList) this.f3234a.d).contains(wI.f3285a)) {
            return;
        }
        RecyclerView recyclerView = this.f3235b;
        V(recyclerView.f1652b, recyclerView.f1654c0, view, kVar);
    }

    public void V(N n2, T t2, View view, M.k kVar) {
        kVar.h(M.j.a(false, e() ? H(view) : 0, 1, d() ? H(view) : 0, 1));
    }

    public void W(int i, int i2) {
    }

    public void X() {
    }

    public void Y(int i, int i2) {
    }

    public void Z(int i, int i2) {
    }

    public void a0(int i, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.view.View r8, int r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.H.b(android.view.View, int, boolean):void");
    }

    public abstract void b0(N n2, T t2);

    public void c(String str) {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public abstract void c0(T t2);

    public abstract boolean d();

    public void d0(Parcelable parcelable) {
    }

    public abstract boolean e();

    public Parcelable e0() {
        return null;
    }

    public boolean f(I i) {
        return i != null;
    }

    public void f0(int i) {
    }

    public final void g0(N n2) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.I(u(iV)).o()) {
                View viewU = u(iV);
                j0(iV);
                n2.f(viewU);
            }
        }
    }

    public void h(int i, int i2, T t2, C0285m c0285m) {
    }

    public final void h0(N n2) {
        ArrayList arrayList;
        int size = n2.f3254a.size();
        int i = size - 1;
        while (true) {
            arrayList = n2.f3254a;
            if (i < 0) {
                break;
            }
            View view = ((W) arrayList.get(i)).f3285a;
            W wI = RecyclerView.I(view);
            if (!wI.o()) {
                wI.n(false);
                if (wI.j()) {
                    this.f3235b.removeDetachedView(view, false);
                }
                D d = this.f3235b.f1634H;
                if (d != null) {
                    d.d(wI);
                }
                wI.n(true);
                W wI2 = RecyclerView.I(view);
                wI2.f3295n = null;
                wI2.f3296o = false;
                wI2.f3291j &= -33;
                n2.g(wI2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = n2.f3255b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f3235b.invalidate();
        }
    }

    public void i(int i, C0285m c0285m) {
    }

    public final void i0(View view, N n2) {
        C0011l c0011l = this.f3234a;
        C0296y c0296y = (C0296y) c0011l.f349b;
        int iIndexOfChild = c0296y.f3460a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((C0274b) c0011l.f350c).f(iIndexOfChild)) {
                c0011l.w(view);
            }
            c0296y.h(iIndexOfChild);
        }
        n2.f(view);
    }

    public abstract int j(T t2);

    public final void j0(int i) {
        if (u(i) != null) {
            C0011l c0011l = this.f3234a;
            int iK = c0011l.k(i);
            C0296y c0296y = (C0296y) c0011l.f349b;
            View childAt = c0296y.f3460a.getChildAt(iK);
            if (childAt == null) {
                return;
            }
            if (((C0274b) c0011l.f350c).f(iK)) {
                c0011l.w(childAt);
            }
            c0296y.h(iK);
        }
    }

    public abstract int k(T t2);

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.E()
            int r1 = r8.G()
            int r2 = r8.f3244n
            int r3 = r8.F()
            int r2 = r2 - r3
            int r3 = r8.f3245o
            int r4 = r8.D()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.C()
            r7 = 1
            if (r3 != r7) goto L5c
            if (r2 == 0) goto L57
            goto L64
        L57:
            int r2 = java.lang.Math.max(r6, r10)
            goto L64
        L5c:
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r6 = java.lang.Math.min(r4, r2)
        L63:
            r2 = r6
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            int r1 = java.lang.Math.min(r5, r11)
        L6b:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lae
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7c
            goto Lb3
        L7c:
            int r1 = r8.E()
            int r2 = r8.G()
            int r3 = r8.f3244n
            int r4 = r8.F()
            int r3 = r3 - r4
            int r4 = r8.f3245o
            int r5 = r8.D()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.f3235b
            android.graphics.Rect r5 = r5.h
            r8.y(r13, r5)
            int r8 = r5.left
            int r8 = r8 - r11
            if (r8 >= r3) goto Lb3
            int r8 = r5.right
            int r8 = r8 - r11
            if (r8 <= r1) goto Lb3
            int r8 = r5.top
            int r8 = r8 - r10
            if (r8 >= r4) goto Lb3
            int r8 = r5.bottom
            int r8 = r8 - r10
            if (r8 > r2) goto Lae
            goto Lb3
        Lae:
            if (r11 != 0) goto Lb4
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            if (r12 == 0) goto Lba
            r9.scrollBy(r11, r10)
            return r7
        Lba:
            r9.Z(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.H.k0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int l(T t2);

    public final void l0() {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int m(T t2);

    public abstract int m0(int i, N n2, T t2);

    public abstract int n(T t2);

    public abstract void n0(int i);

    public abstract int o(T t2);

    public abstract int o0(int i, N n2, T t2);

    public final void p(N n2) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            W wI = RecyclerView.I(viewU);
            if (!wI.o()) {
                if (!wI.f() || wI.h() || this.f3235b.f1666k.f3462b) {
                    u(iV);
                    this.f3234a.d(iV);
                    n2.h(viewU);
                    this.f3235b.f1658f.J(wI);
                } else {
                    j0(iV);
                    n2.g(wI);
                }
            }
        }
    }

    public final void p0(RecyclerView recyclerView) {
        q0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public View q(int i) {
        int iV = v();
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = u(i2);
            W wI = RecyclerView.I(viewU);
            if (wI != null && wI.b() == i && !wI.o() && (this.f3235b.f1654c0.f3272g || !wI.h())) {
                return viewU;
            }
        }
        return null;
    }

    public final void q0(int i, int i2) {
        this.f3244n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.f3242l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.f1625s0;
        }
        this.f3245o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.f3243m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.f1625s0;
        }
    }

    public abstract I r();

    public void r0(Rect rect, int i, int i2) {
        int iF = F() + E() + rect.width();
        int iD = D() + G() + rect.height();
        RecyclerView recyclerView = this.f3235b;
        WeakHashMap weakHashMap = L.S.f299a;
        this.f3235b.setMeasuredDimension(g(i, iF, recyclerView.getMinimumWidth()), g(i2, iD, this.f3235b.getMinimumHeight()));
    }

    public I s(Context context, AttributeSet attributeSet) {
        return new I(context, attributeSet);
    }

    public final void s0(int i, int i2) {
        int iV = v();
        if (iV == 0) {
            this.f3235b.n(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iV; i7++) {
            View viewU = u(i7);
            Rect rect = this.f3235b.h;
            y(viewU, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.f3235b.h.set(i6, i4, i3, i5);
        r0(this.f3235b.h, i, i2);
    }

    public I t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof I ? new I((I) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new I((ViewGroup.MarginLayoutParams) layoutParams) : new I(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f3235b = null;
            this.f3234a = null;
            this.f3244n = 0;
            this.f3245o = 0;
        } else {
            this.f3235b = recyclerView;
            this.f3234a = recyclerView.f1656e;
            this.f3244n = recyclerView.getWidth();
            this.f3245o = recyclerView.getHeight();
        }
        this.f3242l = 1073741824;
        this.f3243m = 1073741824;
    }

    public final View u(int i) {
        C0011l c0011l = this.f3234a;
        if (c0011l != null) {
            return c0011l.e(i);
        }
        return null;
    }

    public final boolean u0(View view, int i, int i2, I i3) {
        return (!view.isLayoutRequested() && this.h && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) i3).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) i3).height)) ? false : true;
    }

    public final int v() {
        C0011l c0011l = this.f3234a;
        if (c0011l != null) {
            return c0011l.f();
        }
        return 0;
    }

    public boolean v0() {
        return false;
    }

    public final boolean w0(View view, int i, int i2, I i3) {
        return (this.h && M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) i3).width) && M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) i3).height)) ? false : true;
    }

    public int x(N n2, T t2) {
        RecyclerView recyclerView = this.f3235b;
        if (recyclerView == null || recyclerView.f1666k == null || !d()) {
            return 1;
        }
        return this.f3235b.f1666k.a();
    }

    public abstract void x0(RecyclerView recyclerView, int i);

    public void y(View view, Rect rect) {
        int[] iArr = RecyclerView.f1625s0;
        I i = (I) view.getLayoutParams();
        Rect rect2 = i.f3247b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) i).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) i).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) i).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) i).bottomMargin);
    }

    public final void y0(C0293v c0293v) {
        C0293v c0293v2 = this.f3237e;
        if (c0293v2 != null && c0293v != c0293v2 && c0293v2.f3447e) {
            c0293v2.i();
        }
        this.f3237e = c0293v;
        RecyclerView recyclerView = this.f3235b;
        V v2 = recyclerView.f1649W;
        v2.f3283g.removeCallbacks(v2);
        v2.f3280c.abortAnimation();
        if (c0293v.h) {
            Log.w("RecyclerView", "An instance of " + c0293v.getClass().getSimpleName() + " was started more than once. Each instance of" + c0293v.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        c0293v.f3445b = recyclerView;
        c0293v.f3446c = this;
        int i = c0293v.f3444a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f1654c0.f3267a = i;
        c0293v.f3447e = true;
        c0293v.d = true;
        c0293v.f3448f = recyclerView.f1668l.q(i);
        c0293v.f3445b.f1649W.a();
        c0293v.h = true;
    }

    public boolean z0() {
        return false;
    }
}
