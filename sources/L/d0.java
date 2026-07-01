package L;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final C0003d f321a;

    /* JADX INFO: renamed from: b */
    public u0 f322b;

    public d0(View view, C0003d c0003d) {
        u0 u0VarB;
        this.f321a = c0003d;
        WeakHashMap weakHashMap = S.f299a;
        u0 u0VarA = H.a(view);
        if (u0VarA != null) {
            u0VarB = (Build.VERSION.SDK_INT >= 30 ? new l0(u0VarA) : new k0(u0VarA)).b();
        } else {
            u0VarB = null;
        }
        this.f322b = u0VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        s0 s0Var;
        if (!view.isLaidOut()) {
            this.f322b = u0.f(view, windowInsets);
            return e0.i(view, windowInsets);
        }
        u0 u0VarF = u0.f(view, windowInsets);
        if (this.f322b == null) {
            WeakHashMap weakHashMap = S.f299a;
            this.f322b = H.a(view);
        }
        if (this.f322b == null) {
            this.f322b = u0VarF;
            return e0.i(view, windowInsets);
        }
        C0003d c0003dJ = e0.j(view);
        if (c0003dJ != null && Objects.equals((WindowInsets) c0003dJ.f317b, windowInsets)) {
            return e0.i(view, windowInsets);
        }
        u0 u0Var = this.f322b;
        int i = 1;
        int i2 = 0;
        while (true) {
            s0Var = u0VarF.f377a;
            if (i > 256) {
                break;
            }
            if (!s0Var.f(i).equals(u0Var.f377a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return e0.i(view, windowInsets);
        }
        u0 u0Var2 = this.f322b;
        i0 i0Var = new i0(i2, (i2 & 8) != 0 ? s0Var.f(8).d > u0Var2.f377a.f(8).d ? e0.f323e : e0.f324f : e0.f325g, 160L);
        i0Var.f341a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i0Var.f341a.a());
        D.c cVarF = s0Var.f(i2);
        D.c cVarF2 = u0Var2.f377a.f(i2);
        int iMin = Math.min(cVarF.f80a, cVarF2.f80a);
        int i3 = cVarF.f81b;
        int i4 = cVarF2.f81b;
        int iMin2 = Math.min(i3, i4);
        int i5 = cVarF.f82c;
        int i6 = cVarF2.f82c;
        int iMin3 = Math.min(i5, i6);
        int i7 = cVarF.d;
        int i8 = cVarF2.d;
        C.j jVar = new C.j(D.c.b(iMin, iMin2, iMin3, Math.min(i7, i8)), 2, D.c.b(Math.max(cVarF.f80a, cVarF2.f80a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i8)));
        e0.f(view, windowInsets, false);
        duration.addUpdateListener(new b0(i0Var, u0VarF, u0Var2, i2, view));
        duration.addListener(new c0(i0Var, view));
        ViewTreeObserverOnPreDrawListenerC0019u.a(view, new I.l(view, i0Var, jVar, duration));
        this.f322b = u0VarF;
        return e0.i(view, windowInsets);
    }
}
