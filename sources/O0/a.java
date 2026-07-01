package O0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f492b;

    public a(c cVar, float f2) {
        this.f492b = cVar;
        this.f491a = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f492b.e(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f491a);
    }
}
