package com.google.android.material.textfield;

import D0.c;
import D0.d;
import L.C0006g;
import L.C0011l;
import L.J;
import L.S;
import M0.b;
import M0.m;
import T0.e;
import T0.f;
import T0.g;
import T0.j;
import T0.k;
import W0.A;
import W0.B;
import W0.C;
import W0.h;
import W0.p;
import W0.s;
import W0.t;
import W0.w;
import W0.y;
import W0.z;
import Y0.a;
import Z0.i;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import l.AbstractC0237k0;
import l.C0219b0;
import l.C0258v;
import w0.AbstractC0368a;
import x0.AbstractC0370a;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: C0 */
    public static final int[][] f1982C0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    public ColorStateList f1983A;

    /* JADX INFO: renamed from: A0 */
    public boolean f1984A0;

    /* JADX INFO: renamed from: B */
    public ColorStateList f1985B;

    /* JADX INFO: renamed from: B0 */
    public boolean f1986B0;

    /* JADX INFO: renamed from: C */
    public boolean f1987C;

    /* JADX INFO: renamed from: D */
    public CharSequence f1988D;

    /* JADX INFO: renamed from: E */
    public boolean f1989E;

    /* JADX INFO: renamed from: F */
    public g f1990F;
    public g G;

    /* JADX INFO: renamed from: H */
    public StateListDrawable f1991H;

    /* JADX INFO: renamed from: I */
    public boolean f1992I;

    /* JADX INFO: renamed from: J */
    public g f1993J;

    /* JADX INFO: renamed from: K */
    public g f1994K;

    /* JADX INFO: renamed from: L */
    public k f1995L;

    /* JADX INFO: renamed from: M */
    public boolean f1996M;

    /* JADX INFO: renamed from: N */
    public final int f1997N;

    /* JADX INFO: renamed from: O */
    public int f1998O;

    /* JADX INFO: renamed from: P */
    public int f1999P;

    /* JADX INFO: renamed from: Q */
    public int f2000Q;

    /* JADX INFO: renamed from: R */
    public int f2001R;

    /* JADX INFO: renamed from: S */
    public int f2002S;

    /* JADX INFO: renamed from: T */
    public int f2003T;

    /* JADX INFO: renamed from: U */
    public int f2004U;

    /* JADX INFO: renamed from: V */
    public final Rect f2005V;

    /* JADX INFO: renamed from: W */
    public final Rect f2006W;

    /* JADX INFO: renamed from: a */
    public final FrameLayout f2007a;

    /* JADX INFO: renamed from: a0 */
    public final RectF f2008a0;

    /* JADX INFO: renamed from: b */
    public final y f2009b;
    public Typeface b0;

    /* JADX INFO: renamed from: c */
    public final p f2010c;

    /* JADX INFO: renamed from: c0 */
    public ColorDrawable f2011c0;
    public EditText d;

    /* JADX INFO: renamed from: d0 */
    public int f2012d0;

    /* JADX INFO: renamed from: e */
    public CharSequence f2013e;

    /* JADX INFO: renamed from: e0 */
    public final LinkedHashSet f2014e0;

    /* JADX INFO: renamed from: f */
    public int f2015f;

    /* JADX INFO: renamed from: f0 */
    public ColorDrawable f2016f0;

    /* JADX INFO: renamed from: g */
    public int f2017g;

    /* JADX INFO: renamed from: g0 */
    public int f2018g0;
    public int h;

    /* JADX INFO: renamed from: h0 */
    public Drawable f2019h0;
    public int i;

    /* JADX INFO: renamed from: i0 */
    public ColorStateList f2020i0;

    /* JADX INFO: renamed from: j */
    public final t f2021j;

    /* JADX INFO: renamed from: j0 */
    public ColorStateList f2022j0;

    /* JADX INFO: renamed from: k */
    public boolean f2023k;

    /* JADX INFO: renamed from: k0 */
    public int f2024k0;

    /* JADX INFO: renamed from: l */
    public int f2025l;

    /* JADX INFO: renamed from: l0 */
    public int f2026l0;

    /* JADX INFO: renamed from: m */
    public boolean f2027m;

    /* JADX INFO: renamed from: m0 */
    public int f2028m0;

    /* JADX INFO: renamed from: n */
    public B f2029n;

    /* JADX INFO: renamed from: n0 */
    public ColorStateList f2030n0;

    /* JADX INFO: renamed from: o */
    public C0219b0 f2031o;

    /* JADX INFO: renamed from: o0 */
    public int f2032o0;

    /* JADX INFO: renamed from: p */
    public int f2033p;

    /* JADX INFO: renamed from: p0 */
    public int f2034p0;

    /* JADX INFO: renamed from: q */
    public int f2035q;

    /* JADX INFO: renamed from: q0 */
    public int f2036q0;

    /* JADX INFO: renamed from: r */
    public CharSequence f2037r;
    public int r0;

    /* JADX INFO: renamed from: s */
    public boolean f2038s;

    /* JADX INFO: renamed from: s0 */
    public int f2039s0;

    /* JADX INFO: renamed from: t */
    public C0219b0 f2040t;

    /* JADX INFO: renamed from: t0 */
    public int f2041t0;

    /* JADX INFO: renamed from: u */
    public ColorStateList f2042u;

    /* JADX INFO: renamed from: u0 */
    public boolean f2043u0;

    /* JADX INFO: renamed from: v */
    public int f2044v;
    public final b v0;

    /* JADX INFO: renamed from: w */
    public s0.g f2045w;

    /* JADX INFO: renamed from: w0 */
    public boolean f2046w0;

    /* JADX INFO: renamed from: x */
    public s0.g f2047x;

    /* JADX INFO: renamed from: x0 */
    public boolean f2048x0;

    /* JADX INFO: renamed from: y */
    public ColorStateList f2049y;

    /* JADX INFO: renamed from: y0 */
    public ValueAnimator f2050y0;

    /* JADX INFO: renamed from: z */
    public ColorStateList f2051z;

    /* JADX INFO: renamed from: z0 */
    public boolean f2052z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, com.xver.app.R.attr.textInputStyle, com.xver.app.R.style.Widget_Design_TextInputLayout), attributeSet, com.xver.app.R.attr.textInputStyle);
        this.f2015f = -1;
        this.f2017g = -1;
        this.h = -1;
        this.i = -1;
        this.f2021j = new t(this);
        this.f2029n = new C0006g(2);
        this.f2005V = new Rect();
        this.f2006W = new Rect();
        this.f2008a0 = new RectF();
        this.f2014e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.v0 = bVar;
        this.f1986B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2007a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC0370a.f4177a;
        bVar.f424Q = linearInterpolator;
        bVar.h(false);
        bVar.f423P = linearInterpolator;
        bVar.h(false);
        if (bVar.f444g != 8388659) {
            bVar.f444g = 8388659;
            bVar.h(false);
        }
        C0011l c0011lH = m.h(context2, attributeSet, AbstractC0368a.f4136E, com.xver.app.R.attr.textInputStyle, com.xver.app.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        y yVar = new y(this, c0011lH);
        this.f2009b = yVar;
        TypedArray typedArray = (TypedArray) c0011lH.f350c;
        this.f1987C = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f2048x0 = typedArray.getBoolean(47, true);
        this.f2046w0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f1995L = k.b(context2, attributeSet, com.xver.app.R.attr.textInputStyle, com.xver.app.R.style.Widget_Design_TextInputLayout).a();
        this.f1997N = context2.getResources().getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f1999P = typedArray.getDimensionPixelOffset(9, 0);
        this.f2001R = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.xver.app.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f2002S = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.xver.app.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f2000Q = this.f2001R;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        j jVarE = this.f1995L.e();
        if (dimension >= 0.0f) {
            jVarE.f692e = new T0.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            jVarE.f693f = new T0.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            jVarE.f694g = new T0.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            jVarE.h = new T0.a(dimension4);
        }
        this.f1995L = jVarE.a();
        ColorStateList colorStateListW = i.w(context2, c0011lH, 7);
        if (colorStateListW != null) {
            int defaultColor = colorStateListW.getDefaultColor();
            this.f2032o0 = defaultColor;
            this.f2004U = defaultColor;
            if (colorStateListW.isStateful()) {
                this.f2034p0 = colorStateListW.getColorForState(new int[]{-16842910}, -1);
                this.f2036q0 = colorStateListW.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.r0 = colorStateListW.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f2036q0 = this.f2032o0;
                ColorStateList colorStateListV = i.v(context2, com.xver.app.R.color.mtrl_filled_background_color);
                this.f2034p0 = colorStateListV.getColorForState(new int[]{-16842910}, -1);
                this.r0 = colorStateListV.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f2004U = 0;
            this.f2032o0 = 0;
            this.f2034p0 = 0;
            this.f2036q0 = 0;
            this.r0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListG = c0011lH.g(1);
            this.f2022j0 = colorStateListG;
            this.f2020i0 = colorStateListG;
        }
        ColorStateList colorStateListW2 = i.w(context2, c0011lH, 14);
        this.f2028m0 = typedArray.getColor(14, 0);
        this.f2024k0 = B.b.a(context2, com.xver.app.R.color.mtrl_textinput_default_box_stroke_color);
        this.f2039s0 = B.b.a(context2, com.xver.app.R.color.mtrl_textinput_disabled_color);
        this.f2026l0 = B.b.a(context2, com.xver.app.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListW2 != null) {
            setBoxStrokeColorStateList(colorStateListW2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(i.w(context2, c0011lH, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f1983A = c0011lH.g(24);
        this.f1985B = c0011lH.g(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i = typedArray.getInt(34, 1);
        boolean z2 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z3 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z4 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f2035q = typedArray.getResourceId(22, 0);
        this.f2033p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.f2033p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f2035q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(c0011lH.g(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(c0011lH.g(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(c0011lH.g(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(c0011lH.g(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(c0011lH.g(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(c0011lH.g(58));
        }
        p pVar = new p(this, c0011lH);
        this.f2010c = pVar;
        boolean z5 = typedArray.getBoolean(0, true);
        c0011lH.u();
        WeakHashMap weakHashMap = S.f299a;
        setImportantForAccessibility(2);
        J.m(this, 1);
        frameLayout.addView(yVar);
        frameLayout.addView(pVar);
        addView(frameLayout);
        setEnabled(z5);
        setHelperTextEnabled(z3);
        setErrorEnabled(z2);
        setCounterEnabled(z4);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.d;
        if (!(editText instanceof AutoCompleteTextView) || U.t.H(editText)) {
            return this.f1990F;
        }
        int iU = i.u(this.d, com.xver.app.R.attr.colorControlHighlight);
        int i = this.f1998O;
        int[][] iArr = f1982C0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            g gVar = this.f1990F;
            int i2 = this.f2004U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{i.L(iU, i2, 0.1f), i2}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f1990F;
        TypedValue typedValueD0 = i.d0(com.xver.app.R.attr.colorSurface, context, "TextInputLayout");
        int i3 = typedValueD0.resourceId;
        int iA = i3 != 0 ? B.b.a(context, i3) : typedValueD0.data;
        g gVar3 = new g(gVar2.f671a.f657a);
        int iL = i.L(iU, iA, 0.1f);
        gVar3.j(new ColorStateList(iArr, new int[]{iL, 0}));
        gVar3.setTint(iA);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iL, iA});
        g gVar4 = new g(gVar2.f671a.f657a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f1991H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f1991H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f1991H.addState(new int[0], f(false));
        }
        return this.f1991H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.G == null) {
            this.G = f(true);
        }
        return this.G;
    }

    public static void k(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z2);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.d = editText;
        int i = this.f2015f;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.h);
        }
        int i2 = this.f2017g;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.i);
        }
        this.f1992I = false;
        i();
        setTextInputAccessibilityDelegate(new A(this));
        Typeface typeface = this.d.getTypeface();
        b bVar = this.v0;
        bVar.m(typeface);
        float textSize = this.d.getTextSize();
        if (bVar.h != textSize) {
            bVar.h = textSize;
            bVar.h(false);
        }
        float letterSpacing = this.d.getLetterSpacing();
        if (bVar.f430W != letterSpacing) {
            bVar.f430W = letterSpacing;
            bVar.h(false);
        }
        int gravity = this.d.getGravity();
        int i3 = (gravity & (-113)) | 48;
        if (bVar.f444g != i3) {
            bVar.f444g = i3;
            bVar.h(false);
        }
        if (bVar.f442f != gravity) {
            bVar.f442f = gravity;
            bVar.h(false);
        }
        WeakHashMap weakHashMap = S.f299a;
        this.f2041t0 = editText.getMinimumHeight();
        this.d.addTextChangedListener(new z(this, editText));
        if (this.f2020i0 == null) {
            this.f2020i0 = this.d.getHintTextColors();
        }
        if (this.f1987C) {
            if (TextUtils.isEmpty(this.f1988D)) {
                CharSequence hint = this.d.getHint();
                this.f2013e = hint;
                setHint(hint);
                this.d.setHint((CharSequence) null);
            }
            this.f1989E = true;
        }
        p();
        if (this.f2031o != null) {
            n(this.d.getText());
        }
        r();
        this.f2021j.b();
        this.f2009b.bringToFront();
        p pVar = this.f2010c;
        pVar.bringToFront();
        Iterator it = this.f2014e0.iterator();
        while (it.hasNext()) {
            ((W0.m) it.next()).a(this);
        }
        pVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f1988D)) {
            return;
        }
        this.f1988D = charSequence;
        b bVar = this.v0;
        if (charSequence == null || !TextUtils.equals(bVar.f409A, charSequence)) {
            bVar.f409A = charSequence;
            bVar.f410B = null;
            Bitmap bitmap = bVar.f413E;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f413E = null;
            }
            bVar.h(false);
        }
        if (this.f2043u0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.f2038s == z2) {
            return;
        }
        if (z2) {
            C0219b0 c0219b0 = this.f2040t;
            if (c0219b0 != null) {
                this.f2007a.addView(c0219b0);
                this.f2040t.setVisibility(0);
            }
        } else {
            C0219b0 c0219b02 = this.f2040t;
            if (c0219b02 != null) {
                c0219b02.setVisibility(8);
            }
            this.f2040t = null;
        }
        this.f2038s = z2;
    }

    public final void a(float f2) {
        b bVar = this.v0;
        if (bVar.f436b == f2) {
            return;
        }
        if (this.f2050y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f2050y0 = valueAnimator;
            valueAnimator.setInterpolator(i.c0(getContext(), com.xver.app.R.attr.motionEasingEmphasizedInterpolator, AbstractC0370a.f4178b));
            this.f2050y0.setDuration(i.b0(getContext(), com.xver.app.R.attr.motionDurationMedium4, 167));
            this.f2050y0.addUpdateListener(new c(2, this));
        }
        this.f2050y0.setFloatValues(bVar.f436b, f2);
        this.f2050y0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f2007a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        g gVar = this.f1990F;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f671a.f657a;
        k kVar2 = this.f1995L;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f1998O == 2 && (i = this.f2000Q) > -1 && (i2 = this.f2003T) != 0) {
            g gVar2 = this.f1990F;
            gVar2.f671a.f663j = i;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            f fVar = gVar2.f671a;
            if (fVar.d != colorStateListValueOf) {
                fVar.d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iB = this.f2004U;
        if (this.f1998O == 1) {
            iB = D.a.b(this.f2004U, i.t(getContext(), com.xver.app.R.attr.colorSurface, 0));
        }
        this.f2004U = iB;
        this.f1990F.j(ColorStateList.valueOf(iB));
        g gVar3 = this.f1993J;
        if (gVar3 != null && this.f1994K != null) {
            if (this.f2000Q > -1 && this.f2003T != 0) {
                gVar3.j(this.d.isFocused() ? ColorStateList.valueOf(this.f2024k0) : ColorStateList.valueOf(this.f2003T));
                this.f1994K.j(ColorStateList.valueOf(this.f2003T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.f1987C) {
            return 0;
        }
        int i = this.f1998O;
        b bVar = this.v0;
        if (i == 0) {
            fD = bVar.d();
        } else {
            if (i != 2) {
                return 0;
            }
            fD = bVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final s0.g d() {
        s0.g gVar = new s0.g();
        gVar.f3608c = i.b0(getContext(), com.xver.app.R.attr.motionDurationShort2, 87);
        gVar.d = i.c0(getContext(), com.xver.app.R.attr.motionEasingLinearInterpolator, AbstractC0370a.f4177a);
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f2013e != null) {
            boolean z2 = this.f1989E;
            this.f1989E = false;
            CharSequence hint = editText.getHint();
            this.d.setHint(this.f2013e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.d.setHint(hint);
                this.f1989E = z2;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.f2007a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f1984A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f1984A0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z2 = this.f1987C;
        b bVar = this.v0;
        if (z2) {
            bVar.getClass();
            int iSave = canvas2.save();
            if (bVar.f410B != null) {
                RectF rectF = bVar.f440e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.f421N;
                    textPaint.setTextSize(bVar.G);
                    float f2 = bVar.f451p;
                    float f3 = bVar.f452q;
                    float f4 = bVar.f414F;
                    if (f4 != 1.0f) {
                        canvas2.scale(f4, f4, f2, f3);
                    }
                    if (bVar.f439d0 <= 1 || bVar.f411C) {
                        canvas2.translate(f2, f3);
                        bVar.f432Y.draw(canvas2);
                    } else {
                        float lineStart = bVar.f451p - bVar.f432Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas2.translate(lineStart, f3);
                        float f5 = alpha;
                        textPaint.setAlpha((int) (bVar.b0 * f5));
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 31) {
                            float f6 = bVar.f415H;
                            float f7 = bVar.f416I;
                            float f8 = bVar.f417J;
                            int i2 = bVar.f418K;
                            textPaint.setShadowLayer(f6, f7, f8, D.a.d(i2, (textPaint.getAlpha() * Color.alpha(i2)) / 255));
                        }
                        bVar.f432Y.draw(canvas2);
                        textPaint.setAlpha((int) (bVar.f435a0 * f5));
                        if (i >= 31) {
                            float f9 = bVar.f415H;
                            float f10 = bVar.f416I;
                            float f11 = bVar.f417J;
                            int i3 = bVar.f418K;
                            textPaint.setShadowLayer(f9, f10, f11, D.a.d(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = bVar.f432Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f438c0;
                        float f12 = lineBaseline;
                        canvas2.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, textPaint);
                        if (i >= 31) {
                            textPaint.setShadowLayer(bVar.f415H, bVar.f416I, bVar.f417J, bVar.f418K);
                        }
                        String strTrim = bVar.f438c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas2 = canvas;
                        canvas2.drawText(str, 0, Math.min(bVar.f432Y.getLineEnd(0), str.length()), 0.0f, f12, (Paint) textPaint);
                    }
                    canvas2.restoreToCount(iSave);
                }
            }
        }
        if (this.f1994K == null || (gVar = this.f1993J) == null) {
            return;
        }
        gVar.draw(canvas2);
        if (this.d.isFocused()) {
            Rect bounds = this.f1994K.getBounds();
            Rect bounds2 = this.f1993J.getBounds();
            float f13 = bVar.f436b;
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC0370a.c(iCenterX, bounds2.left, f13);
            bounds.right = AbstractC0370a.c(iCenterX, bounds2.right, f13);
            this.f1994K.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f2052z0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f2052z0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            M0.b r3 = r4.v0
            if (r3 == 0) goto L2f
            r3.f419L = r1
            android.content.res.ColorStateList r1 = r3.f446k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f445j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.h(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.d
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = L.S.f299a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f2052z0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.f1987C && !TextUtils.isEmpty(this.f1988D) && (this.f1990F instanceof h);
    }

    public final g f(boolean z2) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_shape_corner_size_small_component);
        float f2 = z2 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.d;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.xver.app.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        T0.i iVar = new T0.i();
        T0.i iVar2 = new T0.i();
        T0.i iVar3 = new T0.i();
        T0.i iVar4 = new T0.i();
        e eVar = new e(0);
        e eVar2 = new e(0);
        e eVar3 = new e(0);
        e eVar4 = new e(0);
        T0.a aVar = new T0.a(f2);
        T0.a aVar2 = new T0.a(f2);
        T0.a aVar3 = new T0.a(dimensionPixelOffset);
        T0.a aVar4 = new T0.a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f698a = iVar;
        kVar.f699b = iVar2;
        kVar.f700c = iVar3;
        kVar.d = iVar4;
        kVar.f701e = aVar;
        kVar.f702f = aVar2;
        kVar.f703g = aVar4;
        kVar.h = aVar3;
        kVar.i = eVar;
        kVar.f704j = eVar2;
        kVar.f705k = eVar3;
        kVar.f706l = eVar4;
        EditText editText2 = this.d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            int i = g.f670u;
            TypedValue typedValueD0 = i.d0(com.xver.app.R.attr.colorSurface, context, g.class.getSimpleName());
            int i2 = typedValueD0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i2 != 0 ? B.b.a(context, i2) : typedValueD0.data);
        }
        g gVar = new g();
        gVar.h(context);
        gVar.j(dropDownBackgroundTintList);
        gVar.i(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        f fVar = gVar.f671a;
        if (fVar.f662g == null) {
            fVar.f662g = new Rect();
        }
        gVar.f671a.f662g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i, boolean z2) {
        return ((z2 || getPrefixText() == null) ? (!z2 || getSuffixText() == null) ? this.d.getCompoundPaddingLeft() : this.f2010c.c() : this.f2009b.a()) + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i = this.f1998O;
        if (i == 1 || i == 2) {
            return this.f1990F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f2004U;
    }

    public int getBoxBackgroundMode() {
        return this.f1998O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f1999P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zF = m.f(this);
        RectF rectF = this.f2008a0;
        return zF ? this.f1995L.h.a(rectF) : this.f1995L.f703g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zF = m.f(this);
        RectF rectF = this.f2008a0;
        return zF ? this.f1995L.f703g.a(rectF) : this.f1995L.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zF = m.f(this);
        RectF rectF = this.f2008a0;
        return zF ? this.f1995L.f701e.a(rectF) : this.f1995L.f702f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zF = m.f(this);
        RectF rectF = this.f2008a0;
        return zF ? this.f1995L.f702f.a(rectF) : this.f1995L.f701e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f2028m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f2030n0;
    }

    public int getBoxStrokeWidth() {
        return this.f2001R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f2002S;
    }

    public int getCounterMaxLength() {
        return this.f2025l;
    }

    public CharSequence getCounterOverflowDescription() {
        C0219b0 c0219b0;
        if (this.f2023k && this.f2027m && (c0219b0 = this.f2031o) != null) {
            return c0219b0.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2051z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2049y;
    }

    public ColorStateList getCursorColor() {
        return this.f1983A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f1985B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2020i0;
    }

    public EditText getEditText() {
        return this.d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2010c.f871g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2010c.f871g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f2010c.f875m;
    }

    public int getEndIconMode() {
        return this.f2010c.i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f2010c.f876n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2010c.f871g;
    }

    public CharSequence getError() {
        t tVar = this.f2021j;
        if (tVar.f908q) {
            return tVar.f907p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f2021j.f911t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f2021j.f910s;
    }

    public int getErrorCurrentTextColors() {
        C0219b0 c0219b0 = this.f2021j.f909r;
        if (c0219b0 != null) {
            return c0219b0.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f2010c.f868c.getDrawable();
    }

    public CharSequence getHelperText() {
        t tVar = this.f2021j;
        if (tVar.f915x) {
            return tVar.f914w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C0219b0 c0219b0 = this.f2021j.f916y;
        if (c0219b0 != null) {
            return c0219b0.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f1987C) {
            return this.f1988D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.v0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.v0;
        return bVar.e(bVar.f446k);
    }

    public ColorStateList getHintTextColor() {
        return this.f2022j0;
    }

    public B getLengthCounter() {
        return this.f2029n;
    }

    public int getMaxEms() {
        return this.f2017g;
    }

    public int getMaxWidth() {
        return this.i;
    }

    public int getMinEms() {
        return this.f2015f;
    }

    public int getMinWidth() {
        return this.h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2010c.f871g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2010c.f871g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f2038s) {
            return this.f2037r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f2044v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f2042u;
    }

    public CharSequence getPrefixText() {
        return this.f2009b.f934c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f2009b.f933b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f2009b.f933b;
    }

    public k getShapeAppearanceModel() {
        return this.f1995L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f2009b.d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f2009b.d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f2009b.f937g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f2009b.h;
    }

    public CharSequence getSuffixText() {
        return this.f2010c.f878p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f2010c.f879q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f2010c.f879q;
    }

    public Typeface getTypeface() {
        return this.b0;
    }

    public final int h(int i, boolean z2) {
        return i - ((z2 || getSuffixText() == null) ? (!z2 || getPrefixText() == null) ? this.d.getCompoundPaddingRight() : this.f2009b.a() : this.f2010c.c());
    }

    public final void i() {
        int i = this.f1998O;
        if (i == 0) {
            this.f1990F = null;
            this.f1993J = null;
            this.f1994K = null;
        } else if (i == 1) {
            this.f1990F = new g(this.f1995L);
            this.f1993J = new g();
            this.f1994K = new g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f1998O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f1987C || (this.f1990F instanceof h)) {
                this.f1990F = new g(this.f1995L);
            } else {
                k kVar = this.f1995L;
                int i2 = h.f843w;
                if (kVar == null) {
                    kVar = new k();
                }
                W0.g gVar = new W0.g(kVar, new RectF());
                h hVar = new h(gVar);
                hVar.f844v = gVar;
                this.f1990F = hVar;
            }
            this.f1993J = null;
            this.f1994K = null;
        }
        s();
        x();
        if (this.f1998O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f1999P = getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (i.J(getContext())) {
                this.f1999P = getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.d != null && this.f1998O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.d;
                WeakHashMap weakHashMap = S.f299a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_filled_edittext_font_2_0_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (i.J(getContext())) {
                EditText editText2 = this.d;
                WeakHashMap weakHashMap2 = S.f299a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_filled_edittext_font_1_3_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.xver.app.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f1998O != 0) {
            t();
        }
        EditText editText3 = this.d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.f1998O;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(C0219b0 c0219b0, int i) {
        try {
            c0219b0.setTextAppearance(i);
            if (c0219b0.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c0219b0.setTextAppearance(com.xver.app.R.style.TextAppearance_AppCompat_Caption);
        c0219b0.setTextColor(B.b.a(getContext(), com.xver.app.R.color.design_error));
    }

    public final boolean m() {
        t tVar = this.f2021j;
        return (tVar.f906o != 1 || tVar.f909r == null || TextUtils.isEmpty(tVar.f907p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((C0006g) this.f2029n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z2 = this.f2027m;
        int i = this.f2025l;
        String string = null;
        if (i == -1) {
            this.f2031o.setText(String.valueOf(length));
            this.f2031o.setContentDescription(null);
            this.f2027m = false;
        } else {
            this.f2027m = length > i;
            Context context = getContext();
            this.f2031o.setContentDescription(context.getString(this.f2027m ? com.xver.app.R.string.character_counter_overflowed_content_description : com.xver.app.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f2025l)));
            if (z2 != this.f2027m) {
                o();
            }
            String str = J.b.f273b;
            J.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? J.b.f275e : J.b.d;
            C0219b0 c0219b0 = this.f2031o;
            String string2 = getContext().getString(com.xver.app.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f2025l));
            if (string2 == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                d dVar = J.g.f281a;
                string = bVar.c(string2).toString();
            }
            c0219b0.setText(string);
        }
        if (this.d == null || z2 == this.f2027m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0219b0 c0219b0 = this.f2031o;
        if (c0219b0 != null) {
            l(c0219b0, this.f2027m ? this.f2033p : this.f2035q);
            if (!this.f2027m && (colorStateList2 = this.f2049y) != null) {
                this.f2031o.setTextColor(colorStateList2);
            }
            if (!this.f2027m || (colorStateList = this.f2051z) == null) {
                return;
            }
            this.f2031o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.v0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        p pVar = this.f2010c;
        pVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z2 = false;
        this.f1986B0 = false;
        if (this.d != null && this.d.getMeasuredHeight() < (iMax = Math.max(pVar.getMeasuredHeight(), this.f2009b.getMeasuredHeight()))) {
            this.d.setMinimumHeight(iMax);
            z2 = true;
        }
        boolean zQ = q();
        if (z2 || zQ) {
            this.d.post(new F0.b(6, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        EditText editText = this.d;
        if (editText != null) {
            ThreadLocal threadLocal = M0.c.f462a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f2005V;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = M0.c.f462a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            M0.c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = M0.c.f463b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f1993J;
            if (gVar != null) {
                int i5 = rect.bottom;
                gVar.setBounds(rect.left, i5 - this.f2001R, rect.right, i5);
            }
            g gVar2 = this.f1994K;
            if (gVar2 != null) {
                int i6 = rect.bottom;
                gVar2.setBounds(rect.left, i6 - this.f2002S, rect.right, i6);
            }
            if (this.f1987C) {
                float textSize = this.d.getTextSize();
                b bVar = this.v0;
                if (bVar.h != textSize) {
                    bVar.h = textSize;
                    bVar.h(false);
                }
                int gravity = this.d.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (bVar.f444g != i7) {
                    bVar.f444g = i7;
                    bVar.h(false);
                }
                if (bVar.f442f != gravity) {
                    bVar.f442f = gravity;
                    bVar.h(false);
                }
                if (this.d == null) {
                    throw new IllegalStateException();
                }
                boolean zF = m.f(this);
                int i8 = rect.bottom;
                Rect rect2 = this.f2006W;
                rect2.bottom = i8;
                int i9 = this.f1998O;
                if (i9 == 1) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = rect.top + this.f1999P;
                    rect2.right = h(rect.right, zF);
                } else if (i9 != 2) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zF);
                } else {
                    rect2.left = this.d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.d.getPaddingRight();
                }
                int i10 = rect2.left;
                int i11 = rect2.top;
                int i12 = rect2.right;
                int i13 = rect2.bottom;
                Rect rect3 = bVar.d;
                if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                    rect3.set(i10, i11, i12, i13);
                    bVar.f420M = true;
                }
                if (this.d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = bVar.f422O;
                textPaint.setTextSize(bVar.h);
                textPaint.setTypeface(bVar.f456u);
                textPaint.setLetterSpacing(bVar.f430W);
                float f2 = -textPaint.ascent();
                rect2.left = this.d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f1998O != 1 || this.d.getMinLines() > 1) ? rect.top + this.d.getCompoundPaddingTop() : (int) (rect.centerY() - (f2 / 2.0f));
                rect2.right = rect.right - this.d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f1998O != 1 || this.d.getMinLines() > 1) ? rect.bottom - this.d.getCompoundPaddingBottom() : (int) (rect2.top + f2);
                rect2.bottom = compoundPaddingBottom;
                int i14 = rect2.left;
                int i15 = rect2.top;
                int i16 = rect2.right;
                Rect rect4 = bVar.f437c;
                if (rect4.left != i14 || rect4.top != i15 || rect4.right != i16 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i14, i15, i16, compoundPaddingBottom);
                    bVar.f420M = true;
                }
                bVar.h(false);
                if (!e() || this.f2043u0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z2 = this.f1986B0;
        p pVar = this.f2010c;
        if (!z2) {
            pVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f1986B0 = true;
        }
        if (this.f2040t != null && (editText = this.d) != null) {
            this.f2040t.setGravity(editText.getGravity());
            this.f2040t.setPadding(this.d.getCompoundPaddingLeft(), this.d.getCompoundPaddingTop(), this.d.getCompoundPaddingRight(), this.d.getCompoundPaddingBottom());
        }
        pVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C c2 = (C) parcelable;
        super.onRestoreInstanceState(c2.f616a);
        setError(c2.f825c);
        if (c2.d) {
            post(new D0.i(3, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z2 = i == 1;
        if (z2 != this.f1996M) {
            T0.c cVar = this.f1995L.f701e;
            RectF rectF = this.f2008a0;
            float fA = cVar.a(rectF);
            float fA2 = this.f1995L.f702f.a(rectF);
            float fA3 = this.f1995L.h.a(rectF);
            float fA4 = this.f1995L.f703g.a(rectF);
            k kVar = this.f1995L;
            i iVar = kVar.f698a;
            i iVar2 = kVar.f699b;
            i iVar3 = kVar.d;
            i iVar4 = kVar.f700c;
            e eVar = new e(0);
            e eVar2 = new e(0);
            e eVar3 = new e(0);
            e eVar4 = new e(0);
            j.b(iVar2);
            j.b(iVar);
            j.b(iVar4);
            j.b(iVar3);
            T0.a aVar = new T0.a(fA2);
            T0.a aVar2 = new T0.a(fA);
            T0.a aVar3 = new T0.a(fA4);
            T0.a aVar4 = new T0.a(fA3);
            k kVar2 = new k();
            kVar2.f698a = iVar2;
            kVar2.f699b = iVar;
            kVar2.f700c = iVar3;
            kVar2.d = iVar4;
            kVar2.f701e = aVar;
            kVar2.f702f = aVar2;
            kVar2.f703g = aVar4;
            kVar2.h = aVar3;
            kVar2.i = eVar;
            kVar2.f704j = eVar2;
            kVar2.f705k = eVar3;
            kVar2.f706l = eVar4;
            this.f1996M = z2;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C c2 = new C(super.onSaveInstanceState());
        if (m()) {
            c2.f825c = getError();
        }
        p pVar = this.f2010c;
        c2.d = pVar.i != 0 && pVar.f871g.d;
        return c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.f1983A
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r4.getContext()
            r1 = 2130903293(0x7f0300fd, float:1.74134E38)
            android.util.TypedValue r1 = Z0.i.Z(r0, r1)
            r2 = 0
            if (r1 != 0) goto L15
        L13:
            r0 = r2
            goto L26
        L15:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1e
            android.content.res.ColorStateList r0 = Z0.i.v(r0, r3)
            goto L26
        L1e:
            int r0 = r1.data
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L26:
            android.widget.EditText r1 = r4.d
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r4.d
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.m()
            if (r2 != 0) goto L49
            l.b0 r2 = r4.f2031o
            if (r2 == 0) goto L4e
            boolean r2 = r4.f2027m
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r4 = r4.f1985B
            if (r4 == 0) goto L4e
            r0 = r4
        L4e:
            E.a.h(r1, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        C0219b0 c0219b0;
        EditText editText = this.d;
        if (editText == null || this.f1998O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC0237k0.f3073a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C0258v.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f2027m && (c0219b0 = this.f2031o) != null) {
            drawableMutate.setColorFilter(C0258v.c(c0219b0.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.d;
        if (editText == null || this.f1990F == null) {
            return;
        }
        if ((this.f1992I || editText.getBackground() == null) && this.f1998O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.d;
            WeakHashMap weakHashMap = S.f299a;
            editText2.setBackground(editTextBoxBackground);
            this.f1992I = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f2004U != i) {
            this.f2004U = i;
            this.f2032o0 = i;
            this.f2036q0 = i;
            this.r0 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(B.b.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f2032o0 = defaultColor;
        this.f2004U = defaultColor;
        this.f2034p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f2036q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f1998O) {
            return;
        }
        this.f1998O = i;
        if (this.d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f1999P = i;
    }

    public void setBoxCornerFamily(int i) {
        j jVarE = this.f1995L.e();
        T0.c cVar = this.f1995L.f701e;
        i iVarQ = i.q(i);
        jVarE.f689a = iVarQ;
        j.b(iVarQ);
        jVarE.f692e = cVar;
        T0.c cVar2 = this.f1995L.f702f;
        i iVarQ2 = i.q(i);
        jVarE.f690b = iVarQ2;
        j.b(iVarQ2);
        jVarE.f693f = cVar2;
        T0.c cVar3 = this.f1995L.h;
        i iVarQ3 = i.q(i);
        jVarE.d = iVarQ3;
        j.b(iVarQ3);
        jVarE.h = cVar3;
        T0.c cVar4 = this.f1995L.f703g;
        i iVarQ4 = i.q(i);
        jVarE.f691c = iVarQ4;
        j.b(iVarQ4);
        jVarE.f694g = cVar4;
        this.f1995L = jVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f2028m0 != i) {
            this.f2028m0 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f2024k0 = colorStateList.getDefaultColor();
            this.f2039s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2026l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f2028m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f2028m0 != colorStateList.getDefaultColor()) {
            this.f2028m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f2030n0 != colorStateList) {
            this.f2030n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f2001R = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f2002S = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.f2023k != z2) {
            t tVar = this.f2021j;
            if (z2) {
                C0219b0 c0219b0 = new C0219b0(getContext(), null);
                this.f2031o = c0219b0;
                c0219b0.setId(com.xver.app.R.id.textinput_counter);
                Typeface typeface = this.b0;
                if (typeface != null) {
                    this.f2031o.setTypeface(typeface);
                }
                this.f2031o.setMaxLines(1);
                tVar.a(this.f2031o, 2);
                ((ViewGroup.MarginLayoutParams) this.f2031o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f2031o != null) {
                    EditText editText = this.d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                tVar.g(this.f2031o, 2);
                this.f2031o = null;
            }
            this.f2023k = z2;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f2025l != i) {
            if (i > 0) {
                this.f2025l = i;
            } else {
                this.f2025l = -1;
            }
            if (!this.f2023k || this.f2031o == null) {
                return;
            }
            EditText editText = this.d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f2033p != i) {
            this.f2033p = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f2051z != colorStateList) {
            this.f2051z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f2035q != i) {
            this.f2035q = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2049y != colorStateList) {
            this.f2049y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f1983A != colorStateList) {
            this.f1983A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f1985B != colorStateList) {
            this.f1985B = colorStateList;
            if (m() || (this.f2031o != null && this.f2027m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2020i0 = colorStateList;
        this.f2022j0 = colorStateList;
        if (this.d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        k(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.f2010c.f871g.setActivated(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.f2010c.f871g.setCheckable(z2);
    }

    public void setEndIconContentDescription(int i) {
        p pVar = this.f2010c;
        CharSequence text = i != 0 ? pVar.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = pVar.f871g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        p pVar = this.f2010c;
        Drawable drawableU = i != 0 ? U.t.u(pVar.getContext(), i) : null;
        CheckableImageButton checkableImageButton = pVar.f871g;
        checkableImageButton.setImageDrawable(drawableU);
        if (drawableU != null) {
            ColorStateList colorStateList = pVar.f873k;
            PorterDuff.Mode mode = pVar.f874l;
            TextInputLayout textInputLayout = pVar.f866a;
            U.t.h(textInputLayout, checkableImageButton, colorStateList, mode);
            U.t.V(textInputLayout, checkableImageButton, pVar.f873k);
        }
    }

    public void setEndIconMinSize(int i) {
        p pVar = this.f2010c;
        if (i < 0) {
            pVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != pVar.f875m) {
            pVar.f875m = i;
            CheckableImageButton checkableImageButton = pVar.f871g;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = pVar.f868c;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.f2010c.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f2010c;
        View.OnLongClickListener onLongClickListener = pVar.f877o;
        CheckableImageButton checkableImageButton = pVar.f871g;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f2010c;
        pVar.f877o = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f871g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        p pVar = this.f2010c;
        pVar.f876n = scaleType;
        pVar.f871g.setScaleType(scaleType);
        pVar.f868c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        p pVar = this.f2010c;
        if (pVar.f873k != colorStateList) {
            pVar.f873k = colorStateList;
            U.t.h(pVar.f866a, pVar.f871g, colorStateList, pVar.f874l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2010c;
        if (pVar.f874l != mode) {
            pVar.f874l = mode;
            U.t.h(pVar.f866a, pVar.f871g, pVar.f873k, mode);
        }
    }

    public void setEndIconVisible(boolean z2) {
        this.f2010c.h(z2);
    }

    public void setError(CharSequence charSequence) {
        t tVar = this.f2021j;
        if (!tVar.f908q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            tVar.f();
            return;
        }
        tVar.c();
        tVar.f907p = charSequence;
        tVar.f909r.setText(charSequence);
        int i = tVar.f905n;
        if (i != 1) {
            tVar.f906o = 1;
        }
        tVar.i(i, tVar.f906o, tVar.h(tVar.f909r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        t tVar = this.f2021j;
        tVar.f911t = i;
        C0219b0 c0219b0 = tVar.f909r;
        if (c0219b0 != null) {
            WeakHashMap weakHashMap = S.f299a;
            c0219b0.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        t tVar = this.f2021j;
        tVar.f910s = charSequence;
        C0219b0 c0219b0 = tVar.f909r;
        if (c0219b0 != null) {
            c0219b0.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z2) {
        t tVar = this.f2021j;
        if (tVar.f908q == z2) {
            return;
        }
        tVar.c();
        TextInputLayout textInputLayout = tVar.h;
        if (z2) {
            C0219b0 c0219b0 = new C0219b0(tVar.f900g, null);
            tVar.f909r = c0219b0;
            c0219b0.setId(com.xver.app.R.id.textinput_error);
            tVar.f909r.setTextAlignment(5);
            Typeface typeface = tVar.f894B;
            if (typeface != null) {
                tVar.f909r.setTypeface(typeface);
            }
            int i = tVar.f912u;
            tVar.f912u = i;
            C0219b0 c0219b02 = tVar.f909r;
            if (c0219b02 != null) {
                textInputLayout.l(c0219b02, i);
            }
            ColorStateList colorStateList = tVar.f913v;
            tVar.f913v = colorStateList;
            C0219b0 c0219b03 = tVar.f909r;
            if (c0219b03 != null && colorStateList != null) {
                c0219b03.setTextColor(colorStateList);
            }
            CharSequence charSequence = tVar.f910s;
            tVar.f910s = charSequence;
            C0219b0 c0219b04 = tVar.f909r;
            if (c0219b04 != null) {
                c0219b04.setContentDescription(charSequence);
            }
            int i2 = tVar.f911t;
            tVar.f911t = i2;
            C0219b0 c0219b05 = tVar.f909r;
            if (c0219b05 != null) {
                WeakHashMap weakHashMap = S.f299a;
                c0219b05.setAccessibilityLiveRegion(i2);
            }
            tVar.f909r.setVisibility(4);
            tVar.a(tVar.f909r, 0);
        } else {
            tVar.f();
            tVar.g(tVar.f909r, 0);
            tVar.f909r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f908q = z2;
    }

    public void setErrorIconDrawable(int i) {
        p pVar = this.f2010c;
        pVar.i(i != 0 ? U.t.u(pVar.getContext(), i) : null);
        U.t.V(pVar.f866a, pVar.f868c, pVar.d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f2010c;
        CheckableImageButton checkableImageButton = pVar.f868c;
        View.OnLongClickListener onLongClickListener = pVar.f870f;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f2010c;
        pVar.f870f = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f868c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        p pVar = this.f2010c;
        if (pVar.d != colorStateList) {
            pVar.d = colorStateList;
            U.t.h(pVar.f866a, pVar.f868c, colorStateList, pVar.f869e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2010c;
        if (pVar.f869e != mode) {
            pVar.f869e = mode;
            U.t.h(pVar.f866a, pVar.f868c, pVar.d, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        t tVar = this.f2021j;
        tVar.f912u = i;
        C0219b0 c0219b0 = tVar.f909r;
        if (c0219b0 != null) {
            tVar.h.l(c0219b0, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        t tVar = this.f2021j;
        tVar.f913v = colorStateList;
        C0219b0 c0219b0 = tVar.f909r;
        if (c0219b0 == null || colorStateList == null) {
            return;
        }
        c0219b0.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z2) {
        if (this.f2046w0 != z2) {
            this.f2046w0 = z2;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.f2021j;
        if (zIsEmpty) {
            if (tVar.f915x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!tVar.f915x) {
            setHelperTextEnabled(true);
        }
        tVar.c();
        tVar.f914w = charSequence;
        tVar.f916y.setText(charSequence);
        int i = tVar.f905n;
        if (i != 2) {
            tVar.f906o = 2;
        }
        tVar.i(i, tVar.f906o, tVar.h(tVar.f916y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        t tVar = this.f2021j;
        tVar.f893A = colorStateList;
        C0219b0 c0219b0 = tVar.f916y;
        if (c0219b0 == null || colorStateList == null) {
            return;
        }
        c0219b0.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z2) {
        t tVar = this.f2021j;
        if (tVar.f915x == z2) {
            return;
        }
        tVar.c();
        if (z2) {
            C0219b0 c0219b0 = new C0219b0(tVar.f900g, null);
            tVar.f916y = c0219b0;
            c0219b0.setId(com.xver.app.R.id.textinput_helper_text);
            tVar.f916y.setTextAlignment(5);
            Typeface typeface = tVar.f894B;
            if (typeface != null) {
                tVar.f916y.setTypeface(typeface);
            }
            tVar.f916y.setVisibility(4);
            C0219b0 c0219b02 = tVar.f916y;
            WeakHashMap weakHashMap = S.f299a;
            c0219b02.setAccessibilityLiveRegion(1);
            int i = tVar.f917z;
            tVar.f917z = i;
            C0219b0 c0219b03 = tVar.f916y;
            if (c0219b03 != null) {
                c0219b03.setTextAppearance(i);
            }
            ColorStateList colorStateList = tVar.f893A;
            tVar.f893A = colorStateList;
            C0219b0 c0219b04 = tVar.f916y;
            if (c0219b04 != null && colorStateList != null) {
                c0219b04.setTextColor(colorStateList);
            }
            tVar.a(tVar.f916y, 1);
            tVar.f916y.setAccessibilityDelegate(new s(tVar));
        } else {
            tVar.c();
            int i2 = tVar.f905n;
            if (i2 == 2) {
                tVar.f906o = 0;
            }
            tVar.i(i2, tVar.f906o, tVar.h(tVar.f916y, ""));
            tVar.g(tVar.f916y, 1);
            tVar.f916y = null;
            TextInputLayout textInputLayout = tVar.h;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f915x = z2;
    }

    public void setHelperTextTextAppearance(int i) {
        t tVar = this.f2021j;
        tVar.f917z = i;
        C0219b0 c0219b0 = tVar.f916y;
        if (c0219b0 != null) {
            c0219b0.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f1987C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.f2048x0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.f1987C) {
            this.f1987C = z2;
            if (z2) {
                CharSequence hint = this.d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f1988D)) {
                        setHint(hint);
                    }
                    this.d.setHint((CharSequence) null);
                }
                this.f1989E = true;
            } else {
                this.f1989E = false;
                if (!TextUtils.isEmpty(this.f1988D) && TextUtils.isEmpty(this.d.getHint())) {
                    this.d.setHint(this.f1988D);
                }
                setHintInternal(null);
            }
            if (this.d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        b bVar = this.v0;
        TextInputLayout textInputLayout = bVar.f434a;
        Q0.d dVar = new Q0.d(textInputLayout.getContext(), i);
        ColorStateList colorStateList = dVar.f585j;
        if (colorStateList != null) {
            bVar.f446k = colorStateList;
        }
        float f2 = dVar.f586k;
        if (f2 != 0.0f) {
            bVar.i = f2;
        }
        ColorStateList colorStateList2 = dVar.f579a;
        if (colorStateList2 != null) {
            bVar.f428U = colorStateList2;
        }
        bVar.f426S = dVar.f582e;
        bVar.f427T = dVar.f583f;
        bVar.f425R = dVar.f584g;
        bVar.f429V = dVar.i;
        Q0.a aVar = bVar.f460y;
        if (aVar != null) {
            aVar.h = true;
        }
        A0.c cVar = new A0.c(6, bVar);
        dVar.a();
        bVar.f460y = new Q0.a(cVar, dVar.f589n);
        dVar.c(textInputLayout.getContext(), bVar.f460y);
        bVar.h(false);
        this.f2022j0 = bVar.f446k;
        if (this.d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2022j0 != colorStateList) {
            if (this.f2020i0 == null) {
                b bVar = this.v0;
                if (bVar.f446k != colorStateList) {
                    bVar.f446k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f2022j0 = colorStateList;
            if (this.d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(B b2) {
        this.f2029n = b2;
    }

    public void setMaxEms(int i) {
        this.f2017g = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.i = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.f2015f = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.h = i;
        EditText editText = this.d;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        p pVar = this.f2010c;
        pVar.f871g.setContentDescription(i != 0 ? pVar.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        p pVar = this.f2010c;
        pVar.f871g.setImageDrawable(i != 0 ? U.t.u(pVar.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        p pVar = this.f2010c;
        if (z2 && pVar.i != 1) {
            pVar.g(1);
        } else if (z2) {
            pVar.getClass();
        } else {
            pVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        p pVar = this.f2010c;
        pVar.f873k = colorStateList;
        U.t.h(pVar.f866a, pVar.f871g, colorStateList, pVar.f874l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        p pVar = this.f2010c;
        pVar.f874l = mode;
        U.t.h(pVar.f866a, pVar.f871g, pVar.f873k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f2040t == null) {
            C0219b0 c0219b0 = new C0219b0(getContext(), null);
            this.f2040t = c0219b0;
            c0219b0.setId(com.xver.app.R.id.textinput_placeholder);
            C0219b0 c0219b02 = this.f2040t;
            WeakHashMap weakHashMap = S.f299a;
            c0219b02.setImportantForAccessibility(2);
            s0.g gVarD = d();
            this.f2045w = gVarD;
            gVarD.f3607b = 67L;
            this.f2047x = d();
            setPlaceholderTextAppearance(this.f2044v);
            setPlaceholderTextColor(this.f2042u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f2038s) {
                setPlaceholderTextEnabled(true);
            }
            this.f2037r = charSequence;
        }
        EditText editText = this.d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f2044v = i;
        C0219b0 c0219b0 = this.f2040t;
        if (c0219b0 != null) {
            c0219b0.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f2042u != colorStateList) {
            this.f2042u = colorStateList;
            C0219b0 c0219b0 = this.f2040t;
            if (c0219b0 == null || colorStateList == null) {
                return;
            }
            c0219b0.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        y yVar = this.f2009b;
        yVar.getClass();
        yVar.f934c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        yVar.f933b.setText(charSequence);
        yVar.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.f2009b.f933b.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f2009b.f933b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.f1990F;
        if (gVar == null || gVar.f671a.f657a == kVar) {
            return;
        }
        this.f1995L = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z2) {
        this.f2009b.d.setCheckable(z2);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f2009b.d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? U.t.u(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        y yVar = this.f2009b;
        if (i < 0) {
            yVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != yVar.f937g) {
            yVar.f937g = i;
            CheckableImageButton checkableImageButton = yVar.d;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        y yVar = this.f2009b;
        View.OnLongClickListener onLongClickListener = yVar.i;
        CheckableImageButton checkableImageButton = yVar.d;
        checkableImageButton.setOnClickListener(onClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        y yVar = this.f2009b;
        yVar.i = onLongClickListener;
        CheckableImageButton checkableImageButton = yVar.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        U.t.b0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        y yVar = this.f2009b;
        yVar.h = scaleType;
        yVar.d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        y yVar = this.f2009b;
        if (yVar.f935e != colorStateList) {
            yVar.f935e = colorStateList;
            U.t.h(yVar.f932a, yVar.d, colorStateList, yVar.f936f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        y yVar = this.f2009b;
        if (yVar.f936f != mode) {
            yVar.f936f = mode;
            U.t.h(yVar.f932a, yVar.d, yVar.f935e, mode);
        }
    }

    public void setStartIconVisible(boolean z2) {
        this.f2009b.c(z2);
    }

    public void setSuffixText(CharSequence charSequence) {
        p pVar = this.f2010c;
        pVar.getClass();
        pVar.f878p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        pVar.f879q.setText(charSequence);
        pVar.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.f2010c.f879q.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f2010c.f879q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(A a2) {
        EditText editText = this.d;
        if (editText != null) {
            S.h(editText, a2);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.b0) {
            this.b0 = typeface;
            this.v0.m(typeface);
            t tVar = this.f2021j;
            if (typeface != tVar.f894B) {
                tVar.f894B = typeface;
                C0219b0 c0219b0 = tVar.f909r;
                if (c0219b0 != null) {
                    c0219b0.setTypeface(typeface);
                }
                C0219b0 c0219b02 = tVar.f916y;
                if (c0219b02 != null) {
                    c0219b02.setTypeface(typeface);
                }
            }
            C0219b0 c0219b03 = this.f2031o;
            if (c0219b03 != null) {
                c0219b03.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f1998O != 1) {
            FrameLayout frameLayout = this.f2007a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z2, boolean z3) {
        ColorStateList colorStateList;
        C0219b0 c0219b0;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.d;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.d;
        boolean z5 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f2020i0;
        b bVar = this.v0;
        if (colorStateList2 != null) {
            bVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f2020i0;
            bVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f2039s0) : this.f2039s0));
        } else if (m()) {
            C0219b0 c0219b02 = this.f2021j.f909r;
            bVar.i(c0219b02 != null ? c0219b02.getTextColors() : null);
        } else if (this.f2027m && (c0219b0 = this.f2031o) != null) {
            bVar.i(c0219b0.getTextColors());
        } else if (z5 && (colorStateList = this.f2022j0) != null && bVar.f446k != colorStateList) {
            bVar.f446k = colorStateList;
            bVar.h(false);
        }
        p pVar = this.f2010c;
        y yVar = this.f2009b;
        if (z4 || !this.f2046w0 || (isEnabled() && z5)) {
            if (z3 || this.f2043u0) {
                ValueAnimator valueAnimator = this.f2050y0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f2050y0.cancel();
                }
                if (z2 && this.f2048x0) {
                    a(1.0f);
                } else {
                    bVar.k(1.0f);
                }
                this.f2043u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.d;
                v(editText3 != null ? editText3.getText() : null);
                yVar.f938j = false;
                yVar.e();
                pVar.f880r = false;
                pVar.n();
                return;
            }
            return;
        }
        if (z3 || !this.f2043u0) {
            ValueAnimator valueAnimator2 = this.f2050y0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f2050y0.cancel();
            }
            if (z2 && this.f2048x0) {
                a(0.0f);
            } else {
                bVar.k(0.0f);
            }
            if (e() && !((h) this.f1990F).f844v.f842q.isEmpty() && e()) {
                ((h) this.f1990F).n(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f2043u0 = true;
            C0219b0 c0219b03 = this.f2040t;
            if (c0219b03 != null && this.f2038s) {
                c0219b03.setText((CharSequence) null);
                s0.p.a(this.f2007a, this.f2047x);
                this.f2040t.setVisibility(4);
            }
            yVar.f938j = true;
            yVar.e();
            pVar.f880r = true;
            pVar.n();
        }
    }

    public final void v(Editable editable) {
        ((C0006g) this.f2029n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f2007a;
        if (length != 0 || this.f2043u0) {
            C0219b0 c0219b0 = this.f2040t;
            if (c0219b0 == null || !this.f2038s) {
                return;
            }
            c0219b0.setText((CharSequence) null);
            s0.p.a(frameLayout, this.f2047x);
            this.f2040t.setVisibility(4);
            return;
        }
        if (this.f2040t == null || !this.f2038s || TextUtils.isEmpty(this.f2037r)) {
            return;
        }
        this.f2040t.setText(this.f2037r);
        s0.p.a(frameLayout, this.f2045w);
        this.f2040t.setVisibility(0);
        this.f2040t.bringToFront();
        announceForAccessibility(this.f2037r);
    }

    public final void w(boolean z2, boolean z3) {
        int defaultColor = this.f2030n0.getDefaultColor();
        int colorForState = this.f2030n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f2030n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z2) {
            this.f2003T = colorForState2;
        } else if (z3) {
            this.f2003T = colorForState;
        } else {
            this.f2003T = defaultColor;
        }
    }

    public final void x() {
        C0219b0 c0219b0;
        EditText editText;
        EditText editText2;
        if (this.f1990F == null || this.f1998O == 0) {
            return;
        }
        boolean z2 = false;
        boolean z3 = isFocused() || ((editText2 = this.d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.d) != null && editText.isHovered())) {
            z2 = true;
        }
        if (!isEnabled()) {
            this.f2003T = this.f2039s0;
        } else if (m()) {
            if (this.f2030n0 != null) {
                w(z3, z2);
            } else {
                this.f2003T = getErrorCurrentTextColors();
            }
        } else if (!this.f2027m || (c0219b0 = this.f2031o) == null) {
            if (z3) {
                this.f2003T = this.f2028m0;
            } else if (z2) {
                this.f2003T = this.f2026l0;
            } else {
                this.f2003T = this.f2024k0;
            }
        } else if (this.f2030n0 != null) {
            w(z3, z2);
        } else {
            this.f2003T = c0219b0.getCurrentTextColor();
        }
        p();
        p pVar = this.f2010c;
        pVar.l();
        CheckableImageButton checkableImageButton = pVar.f868c;
        ColorStateList colorStateList = pVar.d;
        TextInputLayout textInputLayout = pVar.f866a;
        U.t.V(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = pVar.f873k;
        CheckableImageButton checkableImageButton2 = pVar.f871g;
        U.t.V(textInputLayout, checkableImageButton2, colorStateList2);
        if (pVar.b() instanceof W0.k) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                U.t.h(textInputLayout, checkableImageButton2, pVar.f873k, pVar.f874l);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                E.a.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        y yVar = this.f2009b;
        U.t.V(yVar.f932a, yVar.d, yVar.f935e);
        if (this.f1998O == 2) {
            int i = this.f2000Q;
            if (z3 && isEnabled()) {
                this.f2000Q = this.f2002S;
            } else {
                this.f2000Q = this.f2001R;
            }
            if (this.f2000Q != i && e() && !this.f2043u0) {
                if (e()) {
                    ((h) this.f1990F).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f1998O == 1) {
            if (!isEnabled()) {
                this.f2004U = this.f2034p0;
            } else if (z2 && !z3) {
                this.f2004U = this.r0;
            } else if (z3) {
                this.f2004U = this.f2036q0;
            } else {
                this.f2004U = this.f2032o0;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f2009b.b(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2010c.f871g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2010c.f871g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2010c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f2010c.f871g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        p pVar = this.f2010c;
        CheckableImageButton checkableImageButton = pVar.f871g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = pVar.f873k;
            PorterDuff.Mode mode = pVar.f874l;
            TextInputLayout textInputLayout = pVar.f866a;
            U.t.h(textInputLayout, checkableImageButton, colorStateList, mode);
            U.t.V(textInputLayout, checkableImageButton, pVar.f873k);
        }
    }
}
