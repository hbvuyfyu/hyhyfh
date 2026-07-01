package n0;

import android.util.Log;
import android.view.animation.BaseInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a */
    public int f3261a;

    /* JADX INFO: renamed from: b */
    public int f3262b;

    /* JADX INFO: renamed from: c */
    public int f3263c;
    public int d;

    /* JADX INFO: renamed from: e */
    public BaseInterpolator f3264e;

    /* JADX INFO: renamed from: f */
    public boolean f3265f;

    /* JADX INFO: renamed from: g */
    public int f3266g;

    public final void a(RecyclerView recyclerView) {
        int i = this.d;
        if (i >= 0) {
            this.d = -1;
            recyclerView.M(i);
            this.f3265f = false;
            return;
        }
        if (!this.f3265f) {
            this.f3266g = 0;
            return;
        }
        BaseInterpolator baseInterpolator = this.f3264e;
        if (baseInterpolator != null && this.f3263c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i2 = this.f3263c;
        if (i2 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f1649W.b(this.f3261a, this.f3262b, i2, baseInterpolator);
        int i3 = this.f3266g + 1;
        this.f3266g = i3;
        if (i3 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f3265f = false;
    }
}
