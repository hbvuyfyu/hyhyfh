package g;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.xver.app.R;
import f.AbstractC0112a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: g.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0137e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC0138f f2499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f2500c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AlertController$RecycleListView f2501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Button f2502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Button f2503g;
    public Button h;
    public NestedScrollView i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f2505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f2506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f2507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f2508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ListAdapter f2509o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f2515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HandlerC0135c f2516v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2510p = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final O0.e f2517w = new O0.e(2, this);

    public C0137e(Context context, DialogInterfaceC0138f dialogInterfaceC0138f, Window window) {
        this.f2498a = context;
        this.f2499b = dialogInterfaceC0138f;
        this.f2500c = window;
        HandlerC0135c handlerC0135c = new HandlerC0135c();
        handlerC0135c.f2497a = new WeakReference(dialogInterfaceC0138f);
        this.f2516v = handlerC0135c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0112a.f2226e, R.attr.alertDialogStyle, 0);
        this.f2511q = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f2512r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f2513s = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f2514t = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f2515u = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC0138f.e().f(1);
    }

    public static ViewGroup a(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
