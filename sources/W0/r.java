package W0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import l.C0219b0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f890c;
    public final /* synthetic */ TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f891e;

    public r(t tVar, int i, TextView textView, int i2, TextView textView2) {
        this.f891e = tVar;
        this.f888a = i;
        this.f889b = textView;
        this.f890c = i2;
        this.d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C0219b0 c0219b0;
        int i = this.f888a;
        t tVar = this.f891e;
        tVar.f905n = i;
        tVar.f903l = null;
        TextView textView = this.f889b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f890c == 1 && (c0219b0 = tVar.f909r) != null) {
                c0219b0.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
