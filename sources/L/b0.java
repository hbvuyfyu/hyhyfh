package L;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f311c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f312e;

    public b0(i0 i0Var, u0 u0Var, u0 u0Var2, int i, View view) {
        this.f309a = i0Var;
        this.f310b = u0Var;
        this.f311c = u0Var2;
        this.d = i;
        this.f312e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f2;
        int i;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        i0 i0Var = this.f309a;
        i0Var.f341a.d(animatedFraction);
        float fB = i0Var.f341a.b();
        PathInterpolator pathInterpolator = e0.f323e;
        int i2 = Build.VERSION.SDK_INT;
        u0 u0Var = this.f310b;
        m0 l0Var = i2 >= 30 ? new l0(u0Var) : new k0(u0Var);
        int i3 = 1;
        while (i3 <= 256) {
            int i4 = this.d & i3;
            s0 s0Var = u0Var.f377a;
            if (i4 == 0) {
                l0Var.c(i3, s0Var.f(i3));
                f2 = fB;
                i = 1;
            } else {
                D.c cVarF = s0Var.f(i3);
                D.c cVarF2 = this.f311c.f377a.f(i3);
                float f3 = 1.0f - fB;
                int i5 = (int) (((double) ((cVarF.f80a - cVarF2.f80a) * f3)) + 0.5d);
                int i6 = (int) (((double) ((cVarF.f81b - cVarF2.f81b) * f3)) + 0.5d);
                f2 = fB;
                i = 1;
                int i7 = (int) (((double) ((cVarF.f82c - cVarF2.f82c) * f3)) + 0.5d);
                int i8 = (int) (((double) ((cVarF.d - cVarF2.d) * f3)) + 0.5d);
                int iMax = Math.max(0, cVarF.f80a - i5);
                int iMax2 = Math.max(0, cVarF.f81b - i6);
                int iMax3 = Math.max(0, cVarF.f82c - i7);
                int iMax4 = Math.max(0, cVarF.d - i8);
                if (iMax != i5 || iMax2 != i6 || iMax3 != i7 || iMax4 != i8) {
                    cVarF = D.c.b(iMax, iMax2, iMax3, iMax4);
                }
                l0Var.c(i3, cVarF);
            }
            i3 <<= i;
            fB = f2;
        }
        e0.g(this.f312e, l0Var.b(), Collections.singletonList(i0Var));
    }
}
