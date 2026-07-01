package L;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f341a;

    public i0(int i, Interpolator interpolator, long j2) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f341a = new g0(K0.b.i(i, interpolator, j2));
        } else {
            this.f341a = new e0(i, interpolator, j2);
        }
    }
}
