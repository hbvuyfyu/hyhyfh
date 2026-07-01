package L;

import a0.C0071a;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.xver.app.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f323e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0071a f324f = new C0071a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f325g = new DecelerateInterpolator();

    public static void e(View view) {
        C0003d c0003dJ = j(view);
        if (c0003dJ != null) {
            ((View) c0003dJ.f319e).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z2) {
        C0003d c0003dJ = j(view);
        if (c0003dJ != null) {
            c0003dJ.f317b = windowInsets;
            if (!z2) {
                View view2 = (View) c0003dJ.f319e;
                int[] iArr = (int[]) c0003dJ.f320f;
                view2.getLocationOnScreen(iArr);
                z2 = true;
                c0003dJ.f318c = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), windowInsets, z2);
            }
        }
    }

    public static void g(View view, u0 u0Var, List list) {
        C0003d c0003dJ = j(view);
        if (c0003dJ != null) {
            c0003dJ.b(u0Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), u0Var, list);
            }
        }
    }

    public static void h(View view, C.j jVar) {
        C0003d c0003dJ = j(view);
        if (c0003dJ != null) {
            View view2 = (View) c0003dJ.f319e;
            int[] iArr = (int[]) c0003dJ.f320f;
            view2.getLocationOnScreen(iArr);
            int i = c0003dJ.f318c - iArr[1];
            c0003dJ.d = i;
            view2.setTranslationY(i);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), jVar);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static C0003d j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof d0) {
            return ((d0) tag).f321a;
        }
        return null;
    }
}
