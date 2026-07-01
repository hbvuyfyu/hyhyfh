package L0;

import Z0.i;
import android.content.Context;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f386f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f389c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f390e;

    public a(Context context) {
        boolean zA0 = i.a0(context, R.attr.elevationOverlayEnabled, false);
        int iT = i.t(context, R.attr.elevationOverlayColor, 0);
        int iT2 = i.t(context, R.attr.elevationOverlayAccentColor, 0);
        int iT3 = i.t(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f387a = zA0;
        this.f388b = iT;
        this.f389c = iT2;
        this.d = iT3;
        this.f390e = f2;
    }
}
