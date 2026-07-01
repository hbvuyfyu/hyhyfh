package V0;

import L.E;
import L.G;
import L.S;
import M0.m;
import T0.g;
import T0.k;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xver.app.R;
import java.util.WeakHashMap;
import w0.AbstractC0368a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends FrameLayout {
    public static final b i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f799c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f802g;
    public PorterDuff.Mode h;

    public c(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(Y0.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC0368a.f4133B);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = S.f299a;
            G.s(this, dimensionPixelSize);
        }
        this.f798b = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f797a = k.b(context2, attributeSet, 0, 0).a();
        }
        this.f799c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(i.x(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(m.i(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f800e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f801f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(i);
        setFocusable(true);
        if (getBackground() == null) {
            int iL = i.L(i.u(this, R.attr.colorSurface), i.u(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha());
            k kVar = this.f797a;
            if (kVar != null) {
                int i2 = d.f803a;
                g gVar = new g(kVar);
                gVar.j(ColorStateList.valueOf(iL));
                drawable = gVar;
            } else {
                Resources resources = getResources();
                int i3 = d.f803a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iL);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f802g;
            if (colorStateList != null) {
                E.a.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = S.f299a;
            setBackground(drawable);
        }
    }

    private void setBaseTransientBottomBar(d dVar) {
    }

    public float getActionTextColorAlpha() {
        return this.d;
    }

    public int getAnimationMode() {
        return this.f798b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f799c;
    }

    public int getMaxInlineActionWidth() {
        return this.f801f;
    }

    public int getMaxWidth() {
        return this.f800e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = S.f299a;
        E.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = this.f800e;
        if (i4 <= 0 || getMeasuredWidth() <= i4) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
    }

    public void setAnimationMode(int i2) {
        this.f798b = i2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f802g != null) {
            drawable = drawable.mutate();
            E.a.h(drawable, this.f802g);
            E.a.i(drawable, this.h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f802g = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            E.a.h(drawableMutate, colorStateList);
            E.a.i(drawableMutate, this.h);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.h = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            E.a.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : i);
        super.setOnClickListener(onClickListener);
    }
}
