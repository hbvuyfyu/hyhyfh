package g;

import L.S;
import L.k0;
import L.l0;
import L.m0;
import L.u0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.xver.app.R;
import java.util.WeakHashMap;
import l.InterfaceC0231h0;
import l.f1;

/* JADX INFO: loaded from: classes.dex */
public final class r implements L.r, InterfaceC0231h0, k.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f2543b;

    public /* synthetic */ r(B b2, int i) {
        this.f2542a = i;
        this.f2543b = b2;
    }

    @Override // k.x
    public void b(k.m mVar, boolean z2) {
        A a2;
        switch (this.f2542a) {
            case 2:
                this.f2543b.o(mVar);
                break;
            default:
                k.m mVarK = mVar.k();
                int i = 0;
                boolean z3 = mVarK != mVar;
                if (z3) {
                    mVar = mVarK;
                }
                B b2 = this.f2543b;
                A[] aArr = b2.f2406L;
                int length = aArr != null ? aArr.length : 0;
                while (true) {
                    if (i >= length) {
                        a2 = null;
                    } else {
                        a2 = aArr[i];
                        if (a2 == null || a2.h != mVar) {
                            i++;
                        }
                    }
                }
                if (a2 != null) {
                    if (!z3) {
                        b2.r(a2, z2);
                    } else {
                        b2.n(a2.f2380a, a2, mVarK);
                        b2.r(a2, true);
                    }
                }
                break;
        }
    }

    @Override // k.x
    public boolean g(k.m mVar) {
        Window.Callback callback;
        switch (this.f2542a) {
            case 2:
                Window.Callback callback2 = this.f2543b.f2429l.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, mVar);
                }
                break;
            default:
                if (mVar == mVar.k()) {
                    B b2 = this.f2543b;
                    if (b2.f2401F && (callback = b2.f2429l.getCallback()) != null && !b2.f2411Q) {
                        callback.onMenuOpened(108, mVar);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // L.r
    public u0 v(View view, u0 u0Var) {
        boolean z2;
        boolean z3;
        u0 u0VarB = u0Var;
        int iD = u0VarB.d();
        B b2 = this.f2543b;
        b2.getClass();
        int iD2 = u0VarB.d();
        ActionBarContextView actionBarContextView = b2.f2439v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) b2.f2439v.getLayoutParams();
            if (b2.f2439v.isShown()) {
                if (b2.f2422c0 == null) {
                    b2.f2422c0 = new Rect();
                    b2.f2423d0 = new Rect();
                }
                Rect rect = b2.f2422c0;
                Rect rect2 = b2.f2423d0;
                rect.set(u0VarB.b(), u0VarB.d(), u0VarB.c(), u0VarB.a());
                f1.a(b2.f2396A, rect, rect2);
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup = b2.f2396A;
                WeakHashMap weakHashMap = S.f299a;
                u0 u0VarA = L.H.a(viewGroup);
                int iB = u0VarA == null ? 0 : u0VarA.b();
                int iC = u0VarA == null ? 0 : u0VarA.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z3 = true;
                }
                Context context = b2.f2428k;
                if (i <= 0 || b2.f2398C != null) {
                    View view2 = b2.f2398C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            b2.f2398C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    b2.f2398C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    b2.f2396A.addView(b2.f2398C, -1, layoutParams);
                }
                View view4 = b2.f2398C;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = b2.f2398C;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? B.b.a(context, R.color.abc_decor_view_status_guard_light) : B.b.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!b2.f2402H && z) {
                    iD2 = 0;
                }
                z2 = z;
                z = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z) {
                b2.f2439v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = b2.f2398C;
        if (view6 != null) {
            view6.setVisibility(z2 ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = u0VarB.b();
            int iC2 = u0VarB.c();
            int iA = u0VarB.a();
            m0 l0Var = Build.VERSION.SDK_INT >= 30 ? new l0(u0VarB) : new k0(u0VarB);
            l0Var.f(D.c.b(iB2, iD2, iC2, iA));
            u0VarB = l0Var.b();
        }
        WeakHashMap weakHashMap2 = S.f299a;
        WindowInsets windowInsetsE = u0VarB.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsB = L.E.b(view, windowInsetsE);
            if (!windowInsetsB.equals(windowInsetsE)) {
                return u0.f(view, windowInsetsB);
            }
        }
        return u0VarB;
    }
}
