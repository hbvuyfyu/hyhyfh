package n0;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: n0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0291t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3434c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3437g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f3439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3440l;

    public final void a(View view) {
        int iB;
        int size = this.f3439k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((W) this.f3439k.get(i2)).f3285a;
            I i3 = (I) view3.getLayoutParams();
            if (view3 != view && !i3.f3246a.h() && (iB = (i3.f3246a.b() - this.d) * this.f3435e) >= 0 && iB < i) {
                view2 = view3;
                if (iB == 0) {
                    break;
                } else {
                    i = iB;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((I) view2.getLayoutParams()).f3246a.b();
        }
    }

    public final View b(N n2) {
        List list = this.f3439k;
        if (list == null) {
            View view = n2.i(this.d, Long.MAX_VALUE).f3285a;
            this.d += this.f3435e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((W) this.f3439k.get(i)).f3285a;
            I i2 = (I) view2.getLayoutParams();
            if (!i2.f3246a.h() && this.d == i2.f3246a.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
