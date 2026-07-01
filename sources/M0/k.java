package M0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import s0.s;

/* JADX INFO: loaded from: classes.dex */
public final class k extends s0.l {
    @Override // s0.l
    public final void d(s sVar) {
        View view = sVar.f3635b;
        if (view instanceof TextView) {
            sVar.f3634a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // s0.l
    public final void g(s sVar) {
        View view = sVar.f3635b;
        if (view instanceof TextView) {
            sVar.f3634a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // s0.l
    public final Animator k(ViewGroup viewGroup, s sVar, s sVar2) {
        if (sVar == null || sVar2 == null || !(sVar.f3635b instanceof TextView)) {
            return null;
        }
        View view = sVar2.f3635b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = sVar.f3634a;
        HashMap map2 = sVar2.f3634a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new D0.c(1, textView));
        return valueAnimatorOfFloat;
    }
}
