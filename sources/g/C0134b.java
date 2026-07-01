package g;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: renamed from: g.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0134b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContextThemeWrapper f2490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f2491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f2492c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k.n f2494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2495g;
    public DialogInterface.OnClickListener h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2496j = -1;

    public C0134b(ContextThemeWrapper contextThemeWrapper) {
        this.f2490a = contextThemeWrapper;
        this.f2491b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
