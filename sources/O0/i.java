package O0;

import U.t;
import android.util.Log;
import android.view.MenuItem;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.xver.app.R;
import f0.C0113A;
import f0.C0121b;
import f0.v;
import f0.w;
import f0.y;

/* JADX INFO: loaded from: classes.dex */
public final class i implements k.k {

    /* JADX INFO: renamed from: a */
    public final BottomNavigationView f562a;

    public i(ConstraintLayout constraintLayout, BottomNavigationView bottomNavigationView) {
        this.f562a = bottomNavigationView;
    }

    @Override // k.k
    public void p(k.m mVar) {
    }

    @Override // k.k
    public boolean q(k.m mVar, MenuItem menuItem) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        k kVar = this.f562a.f567e;
        if (kVar == null) {
            return false;
        }
        q1.d.e(menuItem, "item");
        y yVar = (y) ((Q.b) kVar).f571a;
        i0.j jVar = yVar.f2353b;
        v vVarF = jVar.f();
        q1.d.b(vVarF);
        w wVar = vVarF.f2348c;
        q1.d.b(wVar);
        if (wVar.g(menuItem.getItemId()) instanceof C0121b) {
            i = R.anim.nav_default_enter_anim;
            i2 = R.anim.nav_default_exit_anim;
            i3 = R.anim.nav_default_pop_enter_anim;
            i4 = R.anim.nav_default_pop_exit_anim;
        } else {
            i = R.animator.nav_default_enter_anim;
            i2 = R.animator.nav_default_exit_anim;
            i3 = R.animator.nav_default_pop_enter_anim;
            i4 = R.animator.nav_default_pop_exit_anim;
        }
        int i6 = i;
        int i7 = i2;
        int i8 = i3;
        int i9 = i4;
        if ((menuItem.getOrder() & 196608) == 0) {
            int i10 = w.h;
            i5 = t.r(jVar.g()).f2347b.f2648a;
            z2 = true;
        } else {
            i5 = -1;
            z2 = false;
        }
        try {
            yVar.a(menuItem.getItemId(), new C0113A(true, true, i5, false, z2, i6, i7, i8, i9));
            v vVarF2 = jVar.f();
            if (vVarF2 != null) {
                if (t.N(menuItem.getItemId(), vVarF2)) {
                    return false;
                }
            }
        } catch (IllegalArgumentException e2) {
            int i11 = v.f2345f;
            StringBuilder sbE = D.f.e("Ignoring onNavDestinationSelected for MenuItem ", t.t(new U.m(yVar.f2352a, 1), menuItem.getItemId()), " as it cannot be found from the current destination ");
            sbE.append(jVar.f());
            Log.i("NavigationUI", sbE.toString(), e2);
        }
        return true;
    }

    public i(BottomNavigationView bottomNavigationView) {
        this.f562a = bottomNavigationView;
    }
}
