package com.google.android.material.bottomsheet;

import D0.b;
import D0.c;
import D0.d;
import D0.f;
import D0.h;
import D0.j;
import L.C0000a;
import L.C0001b;
import L.C0003d;
import L.G;
import L.M;
import L.S;
import L.d0;
import L.e0;
import L.f0;
import M0.m;
import N.a;
import T.e;
import T0.g;
import T0.k;
import Z0.i;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.xver.app.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import w0.AbstractC0368a;
import y.AbstractC0371a;
import y.C0374d;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC0371a {

    /* JADX INFO: renamed from: A */
    public final j f1768A;

    /* JADX INFO: renamed from: B */
    public final ValueAnimator f1769B;

    /* JADX INFO: renamed from: C */
    public final int f1770C;

    /* JADX INFO: renamed from: D */
    public int f1771D;

    /* JADX INFO: renamed from: E */
    public int f1772E;

    /* JADX INFO: renamed from: F */
    public final float f1773F;
    public int G;

    /* JADX INFO: renamed from: H */
    public final float f1774H;

    /* JADX INFO: renamed from: I */
    public boolean f1775I;

    /* JADX INFO: renamed from: J */
    public boolean f1776J;

    /* JADX INFO: renamed from: K */
    public final boolean f1777K;

    /* JADX INFO: renamed from: L */
    public int f1778L;

    /* JADX INFO: renamed from: M */
    public e f1779M;

    /* JADX INFO: renamed from: N */
    public boolean f1780N;

    /* JADX INFO: renamed from: O */
    public int f1781O;

    /* JADX INFO: renamed from: P */
    public boolean f1782P;

    /* JADX INFO: renamed from: Q */
    public final float f1783Q;

    /* JADX INFO: renamed from: R */
    public int f1784R;

    /* JADX INFO: renamed from: S */
    public int f1785S;

    /* JADX INFO: renamed from: T */
    public int f1786T;

    /* JADX INFO: renamed from: U */
    public WeakReference f1787U;

    /* JADX INFO: renamed from: V */
    public WeakReference f1788V;

    /* JADX INFO: renamed from: W */
    public final ArrayList f1789W;

    /* JADX INFO: renamed from: X */
    public VelocityTracker f1790X;

    /* JADX INFO: renamed from: Y */
    public int f1791Y;

    /* JADX INFO: renamed from: Z */
    public int f1792Z;

    /* JADX INFO: renamed from: a */
    public final int f1793a;

    /* JADX INFO: renamed from: a0 */
    public boolean f1794a0;

    /* JADX INFO: renamed from: b */
    public boolean f1795b;
    public HashMap b0;

    /* JADX INFO: renamed from: c */
    public final float f1796c;

    /* JADX INFO: renamed from: c0 */
    public final SparseIntArray f1797c0;
    public final int d;

    /* JADX INFO: renamed from: d0 */
    public final D0.e f1798d0;

    /* JADX INFO: renamed from: e */
    public int f1799e;

    /* JADX INFO: renamed from: f */
    public boolean f1800f;

    /* JADX INFO: renamed from: g */
    public int f1801g;
    public final int h;
    public final g i;

    /* JADX INFO: renamed from: j */
    public final ColorStateList f1802j;

    /* JADX INFO: renamed from: k */
    public final int f1803k;

    /* JADX INFO: renamed from: l */
    public final int f1804l;

    /* JADX INFO: renamed from: m */
    public int f1805m;

    /* JADX INFO: renamed from: n */
    public final boolean f1806n;

    /* JADX INFO: renamed from: o */
    public final boolean f1807o;

    /* JADX INFO: renamed from: p */
    public final boolean f1808p;

    /* JADX INFO: renamed from: q */
    public final boolean f1809q;

    /* JADX INFO: renamed from: r */
    public final boolean f1810r;

    /* JADX INFO: renamed from: s */
    public final boolean f1811s;

    /* JADX INFO: renamed from: t */
    public final boolean f1812t;

    /* JADX INFO: renamed from: u */
    public final boolean f1813u;

    /* JADX INFO: renamed from: v */
    public int f1814v;

    /* JADX INFO: renamed from: w */
    public int f1815w;

    /* JADX INFO: renamed from: x */
    public final boolean f1816x;

    /* JADX INFO: renamed from: y */
    public final k f1817y;

    /* JADX INFO: renamed from: z */
    public boolean f1818z;

    public BottomSheetBehavior() {
        this.f1793a = 0;
        this.f1795b = true;
        this.f1803k = -1;
        this.f1804l = -1;
        this.f1768A = new j(this);
        this.f1773F = 0.5f;
        this.f1774H = -1.0f;
        this.f1777K = true;
        this.f1778L = 4;
        this.f1783Q = 0.1f;
        this.f1789W = new ArrayList();
        this.f1792Z = -1;
        this.f1797c0 = new SparseIntArray();
        this.f1798d0 = new D0.e(this, 0);
    }

    public static View v(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = S.f299a;
        if (G.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewV = v(viewGroup.getChildAt(i));
            if (viewV != null) {
                return viewV;
            }
        }
        return null;
    }

    public static int w(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final void A(int i) {
        if (i == -1) {
            if (this.f1800f) {
                return;
            } else {
                this.f1800f = true;
            }
        } else {
            if (!this.f1800f && this.f1799e == i) {
                return;
            }
            this.f1800f = false;
            this.f1799e = Math.max(0, i);
        }
        I();
    }

    public final void B(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f1775I && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.f1795b && y(i) <= this.f1771D) ? 3 : i;
        WeakReference weakReference = this.f1787U;
        if (weakReference == null || weakReference.get() == null) {
            C(i);
            return;
        }
        View view = (View) this.f1787U.get();
        b bVar = new b(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = S.f299a;
            if (view.isAttachedToWindow()) {
                view.post(bVar);
                return;
            }
        }
        bVar.run();
    }

    public final void C(int i) {
        if (this.f1778L == i) {
            return;
        }
        this.f1778L = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z2 = this.f1775I;
        }
        WeakReference weakReference = this.f1787U;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            H(true);
        } else if (i == 6 || i == 5 || i == 4) {
            H(false);
        }
        G(i, true);
        ArrayList arrayList = this.f1789W;
        if (arrayList.size() <= 0) {
            F();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final boolean D(View view, float f2) {
        if (this.f1776J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f2 * this.f1783Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0030, code lost:
    
        if (r3 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0032, code lost:
    
        C(2);
        G(r4, true);
        r2.f1768A.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r0 = r2.y(r4)
            T.e r1 = r2.f1779M
            if (r1 == 0) goto L40
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.o(r3, r0)
            if (r3 == 0) goto L40
            goto L32
        L15:
            int r5 = r3.getLeft()
            r1.f647r = r3
            r3 = -1
            r1.f635c = r3
            r3 = 0
            boolean r3 = r1.h(r5, r0, r3, r3)
            if (r3 != 0) goto L30
            int r5 = r1.f633a
            if (r5 != 0) goto L30
            android.view.View r5 = r1.f647r
            if (r5 == 0) goto L30
            r5 = 0
            r1.f647r = r5
        L30:
            if (r3 == 0) goto L40
        L32:
            r3 = 2
            r2.C(r3)
            r3 = 1
            r2.G(r4, r3)
            D0.j r2 = r2.f1768A
            r2.a(r4)
            return
        L40:
            r2.C(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.E(android.view.View, int, boolean):void");
    }

    public final void F() {
        View view;
        int iA;
        WeakReference weakReference = this.f1787U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        S.f(view, 524288);
        S.d(view, 0);
        S.f(view, 262144);
        S.d(view, 0);
        S.f(view, 1048576);
        S.d(view, 0);
        SparseIntArray sparseIntArray = this.f1797c0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            S.f(view, i);
            S.d(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f1795b && this.f1778L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            f fVar = new f(this, 6);
            ArrayList arrayListB = S.b(view);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayListB.size()) {
                    int i3 = -1;
                    for (int i4 = 0; i4 < 32 && i3 == -1; i4++) {
                        int i5 = S.f300b[i4];
                        boolean z2 = true;
                        for (int i6 = 0; i6 < arrayListB.size(); i6++) {
                            z2 &= ((M.f) arrayListB.get(i6)).a() != i5;
                        }
                        if (z2) {
                            i3 = i5;
                        }
                    }
                    iA = i3;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((M.f) arrayListB.get(i2)).f401a).getLabel())) {
                        iA = ((M.f) arrayListB.get(i2)).a();
                        break;
                    }
                    i2++;
                }
            }
            if (iA != -1) {
                M.f fVar2 = new M.f(null, iA, string, fVar, null);
                View.AccessibilityDelegate accessibilityDelegateA = M.a(view);
                C0001b c0001b = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof C0000a ? ((C0000a) accessibilityDelegateA).f305a : new C0001b(accessibilityDelegateA);
                if (c0001b == null) {
                    c0001b = new C0001b();
                }
                S.h(view, c0001b);
                S.f(view, fVar2.a());
                S.b(view).add(fVar2);
                S.d(view, 0);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f1775I && this.f1778L != 5) {
            S.g(view, M.f.f398j, new f(this, 5));
        }
        int i7 = this.f1778L;
        if (i7 == 3) {
            S.g(view, M.f.i, new f(this, this.f1795b ? 4 : 6));
            return;
        }
        if (i7 == 4) {
            S.g(view, M.f.h, new f(this, this.f1795b ? 3 : 6));
        } else {
            if (i7 != 6) {
                return;
            }
            S.g(view, M.f.i, new f(this, 4));
            S.g(view, M.f.h, new f(this, 3));
        }
    }

    public final void G(int i, boolean z2) {
        g gVar = this.i;
        ValueAnimator valueAnimator = this.f1769B;
        if (i == 2) {
            return;
        }
        boolean z3 = this.f1778L == 3 && (this.f1816x || z());
        if (this.f1818z == z3 || gVar == null) {
            return;
        }
        this.f1818z = z3;
        if (z2 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(gVar.f671a.i, z3 ? s() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fS = this.f1818z ? s() : 1.0f;
        T0.f fVar = gVar.f671a;
        if (fVar.i != fS) {
            fVar.i = fS;
            gVar.f674e = true;
            gVar.invalidateSelf();
        }
    }

    public final void H(boolean z2) {
        WeakReference weakReference = this.f1787U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                if (this.b0 != null) {
                    return;
                } else {
                    this.b0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f1787U.get() && z2) {
                    this.b0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z2) {
                return;
            }
            this.b0 = null;
        }
    }

    public final void I() {
        View view;
        if (this.f1787U != null) {
            r();
            if (this.f1778L != 4 || (view = (View) this.f1787U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // y.AbstractC0371a
    public final void c(C0374d c0374d) {
        this.f1787U = null;
        this.f1779M = null;
    }

    @Override // y.AbstractC0371a
    public final void e() {
        this.f1787U = null;
        this.f1779M = null;
    }

    @Override // y.AbstractC0371a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        e eVar;
        if (!view.isShown() || !this.f1777K) {
            this.f1780N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1791Y = -1;
            this.f1792Z = -1;
            VelocityTracker velocityTracker = this.f1790X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1790X = null;
            }
        }
        if (this.f1790X == null) {
            this.f1790X = VelocityTracker.obtain();
        }
        this.f1790X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            this.f1792Z = (int) motionEvent.getY();
            if (this.f1778L != 2) {
                WeakReference weakReference = this.f1788V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x2, this.f1792Z)) {
                    this.f1791Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f1794a0 = true;
                }
            }
            this.f1780N = this.f1791Y == -1 && !coordinatorLayout.o(view, x2, this.f1792Z);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1794a0 = false;
            this.f1791Y = -1;
            if (this.f1780N) {
                this.f1780N = false;
                return false;
            }
        }
        if (this.f1780N || (eVar = this.f1779M) == null || !eVar.p(motionEvent)) {
            WeakReference weakReference2 = this.f1788V;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f1780N || this.f1778L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f1779M == null || (i = this.f1792Z) == -1 || Math.abs(i - motionEvent.getY()) <= this.f1779M.f634b) {
                return false;
            }
        }
        return true;
    }

    @Override // y.AbstractC0371a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2 = this.f1804l;
        g gVar = this.i;
        WeakHashMap weakHashMap = S.f299a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f1787U == null) {
            this.f1801g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z2 = (this.f1806n || this.f1800f) ? false : true;
            if (this.f1807o || this.f1808p || this.f1809q || this.f1811s || this.f1812t || this.f1813u || z2) {
                m.d(view, new d(this, z2));
            }
            C0003d c0003d = new C0003d(view);
            if (Build.VERSION.SDK_INT >= 30) {
                view.setWindowInsetsAnimationCallback(new f0(c0003d));
            } else {
                PathInterpolator pathInterpolator = e0.f323e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener d0Var = new d0(view, c0003d);
                view.setTag(R.id.tag_window_insets_animation_callback, d0Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(d0Var);
                }
            }
            this.f1787U = new WeakReference(view);
            Context context = view.getContext();
            i.c0(context, R.attr.motionEasingStandardDecelerateInterpolator, a.b(0.0f, 0.0f, 0.0f, 1.0f));
            i.b0(context, R.attr.motionDurationMedium2, 300);
            i.b0(context, R.attr.motionDurationShort3, 150);
            i.b0(context, R.attr.motionDurationShort2, 100);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
            if (gVar != null) {
                view.setBackground(gVar);
                float fI = this.f1774H;
                if (fI == -1.0f) {
                    fI = G.i(view);
                }
                gVar.i(fI);
            } else {
                ColorStateList colorStateList = this.f1802j;
                if (colorStateList != null) {
                    G.q(view, colorStateList);
                }
            }
            F();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f1779M == null) {
            this.f1779M = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f1798d0);
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i);
        this.f1785S = coordinatorLayout.getWidth();
        this.f1786T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f1784R = height;
        int iMin = this.f1786T;
        int i3 = iMin - height;
        int i4 = this.f1815w;
        if (i3 < i4) {
            if (this.f1810r) {
                if (i2 != -1) {
                    iMin = Math.min(iMin, i2);
                }
                this.f1784R = iMin;
            } else {
                int iMin2 = iMin - i4;
                if (i2 != -1) {
                    iMin2 = Math.min(iMin2, i2);
                }
                this.f1784R = iMin2;
            }
        }
        this.f1771D = Math.max(0, this.f1786T - this.f1784R);
        this.f1772E = (int) ((1.0f - this.f1773F) * this.f1786T);
        r();
        int i5 = this.f1778L;
        if (i5 == 3) {
            view.offsetTopAndBottom(x());
        } else if (i5 == 6) {
            view.offsetTopAndBottom(this.f1772E);
        } else if (this.f1775I && i5 == 5) {
            view.offsetTopAndBottom(this.f1786T);
        } else if (i5 == 4) {
            view.offsetTopAndBottom(this.G);
        } else if (i5 == 1 || i5 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        G(this.f1778L, false);
        this.f1788V = new WeakReference(v(view));
        ArrayList arrayList = this.f1789W;
        if (arrayList.size() <= 0) {
            return true;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // y.AbstractC0371a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(w(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.f1803k, marginLayoutParams.width), w(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f1804l, marginLayoutParams.height));
        return true;
    }

    @Override // y.AbstractC0371a
    public final boolean i(View view) {
        WeakReference weakReference = this.f1788V;
        return (weakReference == null || view != weakReference.get() || this.f1778L == 3) ? false : true;
    }

    @Override // y.AbstractC0371a
    public final void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean z2 = this.f1777K;
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.f1788V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < x()) {
                int iX = top - x();
                iArr[1] = iX;
                WeakHashMap weakHashMap = S.f299a;
                view.offsetTopAndBottom(-iX);
                C(3);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = S.f299a;
                view.offsetTopAndBottom(-i2);
                C(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i5 = this.G;
            if (i4 > i5 && !this.f1775I) {
                int i6 = top - i5;
                iArr[1] = i6;
                WeakHashMap weakHashMap3 = S.f299a;
                view.offsetTopAndBottom(-i6);
                C(4);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap4 = S.f299a;
                view.offsetTopAndBottom(-i2);
                C(1);
            }
        }
        u(view.getTop());
        this.f1781O = i2;
        this.f1782P = true;
    }

    @Override // y.AbstractC0371a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    @Override // y.AbstractC0371a
    public final void m(View view, Parcelable parcelable) {
        h hVar = (h) parcelable;
        int i = this.f1793a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f1799e = hVar.d;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f1795b = hVar.f101e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.f1775I = hVar.f102f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.f1776J = hVar.f103g;
            }
        }
        int i2 = hVar.f100c;
        if (i2 == 1 || i2 == 2) {
            this.f1778L = 4;
        } else {
            this.f1778L = i2;
        }
    }

    @Override // y.AbstractC0371a
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new h(this);
    }

    @Override // y.AbstractC0371a
    public final boolean o(View view, int i, int i2) {
        this.f1781O = 0;
        this.f1782P = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0055  */
    @Override // y.AbstractC0371a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(android.view.View r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            int r6 = r4.getTop()
            int r0 = r3.x()
            r1 = 3
            if (r6 != r0) goto Lf
            r3.C(r1)
            return
        Lf:
            java.lang.ref.WeakReference r6 = r3.f1788V
            if (r6 == 0) goto Lb5
            java.lang.Object r6 = r6.get()
            if (r5 != r6) goto Lb5
            boolean r5 = r3.f1782P
            if (r5 != 0) goto L1f
            goto Lb5
        L1f:
            int r5 = r3.f1781O
            r6 = 6
            if (r5 <= 0) goto L34
            boolean r5 = r3.f1795b
            if (r5 == 0) goto L2a
            goto Laf
        L2a:
            int r5 = r4.getTop()
            int r0 = r3.f1772E
            if (r5 <= r0) goto Laf
            goto Lae
        L34:
            boolean r5 = r3.f1775I
            if (r5 == 0) goto L55
            android.view.VelocityTracker r5 = r3.f1790X
            if (r5 != 0) goto L3e
            r5 = 0
            goto L4d
        L3e:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r2 = r3.f1796c
            r5.computeCurrentVelocity(r0, r2)
            android.view.VelocityTracker r5 = r3.f1790X
            int r0 = r3.f1791Y
            float r5 = r5.getYVelocity(r0)
        L4d:
            boolean r5 = r3.D(r4, r5)
            if (r5 == 0) goto L55
            r1 = 5
            goto Laf
        L55:
            int r5 = r3.f1781O
            r0 = 4
            if (r5 != 0) goto L93
            int r5 = r4.getTop()
            boolean r2 = r3.f1795b
            if (r2 == 0) goto L74
            int r6 = r3.f1771D
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r6 >= r5) goto L97
            goto Laf
        L74:
            int r2 = r3.f1772E
            if (r5 >= r2) goto L83
            int r0 = r3.G
            int r0 = r5 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r5 >= r0) goto Lae
            goto Laf
        L83:
            int r1 = r5 - r2
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
            goto Lae
        L93:
            boolean r5 = r3.f1795b
            if (r5 == 0) goto L99
        L97:
            r1 = r0
            goto Laf
        L99:
            int r5 = r4.getTop()
            int r1 = r3.f1772E
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.G
            int r5 = r5 - r2
            int r5 = java.lang.Math.abs(r5)
            if (r1 >= r5) goto L97
        Lae:
            r1 = r6
        Laf:
            r5 = 0
            r3.E(r4, r1, r5)
            r3.f1782P = r5
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.p(android.view.View, android.view.View, int):void");
    }

    @Override // y.AbstractC0371a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f1778L;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        e eVar = this.f1779M;
        if (eVar != null && (this.f1777K || i == 1)) {
            eVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f1791Y = -1;
            this.f1792Z = -1;
            VelocityTracker velocityTracker = this.f1790X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1790X = null;
            }
        }
        if (this.f1790X == null) {
            this.f1790X = VelocityTracker.obtain();
        }
        this.f1790X.addMovement(motionEvent);
        if (this.f1779M != null && ((this.f1777K || this.f1778L == 1) && actionMasked == 2 && !this.f1780N)) {
            float fAbs = Math.abs(this.f1792Z - motionEvent.getY());
            e eVar2 = this.f1779M;
            if (fAbs > eVar2.f634b) {
                eVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f1780N;
    }

    public final void r() {
        int iT = t();
        if (this.f1795b) {
            this.G = Math.max(this.f1786T - iT, this.f1771D);
        } else {
            this.G = this.f1786T - iT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float s() {
        /*
            r5 = this;
            T0.g r0 = r5.i
            r1 = 0
            if (r0 == 0) goto L79
            java.lang.ref.WeakReference r0 = r5.f1787U
            if (r0 == 0) goto L79
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L79
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L79
            java.lang.ref.WeakReference r0 = r5.f1787U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.z()
            if (r2 == 0) goto L79
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L79
            T0.g r2 = r5.i
            T0.f r3 = r2.f671a
            T0.k r3 = r3.f657a
            T0.c r3 = r3.f701e
            android.graphics.RectF r2 = r2.f()
            float r2 = r3.a(r2)
            android.view.RoundedCorner r3 = D0.a.h(r0)
            if (r3 == 0) goto L4e
            int r3 = D0.a.c(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            float r3 = r3 / r2
            goto L4f
        L4e:
            r3 = r1
        L4f:
            T0.g r5 = r5.i
            T0.f r2 = r5.f671a
            T0.k r2 = r2.f657a
            T0.c r2 = r2.f702f
            android.graphics.RectF r5 = r5.f()
            float r5 = r2.a(r5)
            android.view.RoundedCorner r0 = D0.a.m(r0)
            if (r0 == 0) goto L74
            int r0 = D0.a.c(r0)
            float r0 = (float) r0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L74
            int r2 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r2 <= 0) goto L74
            float r1 = r0 / r5
        L74:
            float r5 = java.lang.Math.max(r3, r1)
            return r5
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.s():float");
    }

    public final int t() {
        int iMin;
        int i;
        int i2;
        if (this.f1800f) {
            iMin = Math.min(Math.max(this.f1801g, this.f1786T - ((this.f1785S * 9) / 16)), this.f1784R);
            i = this.f1814v;
        } else {
            if (!this.f1806n && !this.f1807o && (i2 = this.f1805m) > 0) {
                return Math.max(this.f1799e, i2 + this.h);
            }
            iMin = this.f1799e;
            i = this.f1814v;
        }
        return iMin + i;
    }

    public final void u(int i) {
        if (((View) this.f1787U.get()) != null) {
            ArrayList arrayList = this.f1789W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.G;
            if (i <= i2 && i2 != x()) {
                x();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final int x() {
        if (this.f1795b) {
            return this.f1771D;
        }
        return Math.max(this.f1770C, this.f1810r ? 0 : this.f1815w);
    }

    public final int y(int i) {
        if (i == 3) {
            return x();
        }
        if (i == 4) {
            return this.G;
        }
        if (i == 5) {
            return this.f1786T;
        }
        if (i == 6) {
            return this.f1772E;
        }
        throw new IllegalArgumentException(D.f.b("Invalid state to get top offset: ", i));
    }

    public final boolean z() {
        WeakReference weakReference = this.f1787U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f1787U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.f1793a = 0;
        this.f1795b = true;
        this.f1803k = -1;
        this.f1804l = -1;
        this.f1768A = new j(this);
        this.f1773F = 0.5f;
        this.f1774H = -1.0f;
        this.f1777K = true;
        this.f1778L = 4;
        this.f1783Q = 0.1f;
        this.f1789W = new ArrayList();
        this.f1792Z = -1;
        this.f1797c0 = new SparseIntArray();
        this.f1798d0 = new D0.e(this, 0);
        this.h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0368a.f4140c);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f1802j = i.x(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f1817y = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f1817y;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.i = gVar;
            gVar.h(context);
            ColorStateList colorStateList = this.f1802j;
            if (colorStateList != null) {
                this.i.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(s(), 1.0f);
        this.f1769B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f1769B.addUpdateListener(new c(0, this));
        this.f1774H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f1803k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f1804l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            A(i);
        } else {
            A(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.f1775I != z2) {
            this.f1775I = z2;
            if (!z2 && this.f1778L == 5) {
                B(4);
            }
            F();
        }
        this.f1806n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f1795b != z3) {
            this.f1795b = z3;
            if (this.f1787U != null) {
                r();
            }
            C((this.f1795b && this.f1778L == 6) ? 3 : this.f1778L);
            G(this.f1778L, true);
            F();
        }
        this.f1776J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f1777K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f1793a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f2 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f2 > 0.0f && f2 < 1.0f) {
            this.f1773F = f2;
            if (this.f1787U != null) {
                this.f1772E = (int) ((1.0f - f2) * this.f1786T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i2 = typedValuePeekValue2.data;
                if (i2 >= 0) {
                    this.f1770C = i2;
                    G(this.f1778L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f1770C = dimensionPixelOffset;
                    G(this.f1778L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f1807o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f1808p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f1809q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f1810r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f1811s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f1812t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f1813u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f1816x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f1796c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
