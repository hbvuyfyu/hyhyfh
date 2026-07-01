package W0;

import L.C0011l;
import L.S;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.xver.app.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l.C0219b0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f868c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f871g;
    public final o h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f875m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f878p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0219b0 f879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Q.b f883u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f884v;

    public p(TextInputLayout textInputLayout, C0011l c0011l) {
        CharSequence text;
        super(textInputLayout.getContext());
        int i = 0;
        this.i = 0;
        this.f872j = new LinkedHashSet();
        this.f884v = new l(this);
        m mVar = new m(this);
        this.f882t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f866a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f867b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f868c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f871g = checkableImageButtonA2;
        this.h = new o(this, c0011l);
        C0219b0 c0219b0 = new C0219b0(getContext(), null);
        this.f879q = c0219b0;
        TypedArray typedArray = (TypedArray) c0011l.f350c;
        if (typedArray.hasValue(38)) {
            this.d = Z0.i.w(getContext(), c0011l, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f869e = M0.m.i(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(c0011l.h(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = S.f299a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f873k = Z0.i.w(getContext(), c0011l, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f874l = M0.m.i(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f873k = Z0.i.w(getContext(), c0011l, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f874l = M0.m.i(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f875m) {
            this.f875m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeN = U.t.n(typedArray.getInt(31, -1));
            this.f876n = scaleTypeN;
            checkableImageButtonA2.setScaleType(scaleTypeN);
            checkableImageButtonA.setScaleType(scaleTypeN);
        }
        c0219b0.setVisibility(8);
        c0219b0.setId(R.id.textinput_suffix_text);
        c0219b0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c0219b0.setAccessibilityLiveRegion(1);
        c0219b0.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            c0219b0.setTextColor(c0011l.g(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f878p = TextUtils.isEmpty(text3) ? null : text3;
        c0219b0.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(c0219b0);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f2014e0.add(mVar);
        if (textInputLayout.d != null) {
            mVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new n(i, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (Z0.i.J(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final q b() {
        q fVar;
        int i = this.i;
        o oVar = this.h;
        SparseArray sparseArray = oVar.f863a;
        q qVar = (q) sparseArray.get(i);
        if (qVar != null) {
            return qVar;
        }
        p pVar = oVar.f864b;
        if (i == -1) {
            fVar = new f(pVar, 0);
        } else if (i == 0) {
            fVar = new f(pVar, 1);
        } else if (i == 1) {
            fVar = new x(pVar, oVar.d);
        } else if (i == 2) {
            fVar = new e(pVar);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(D.f.b("Invalid end icon mode: ", i));
            }
            fVar = new k(pVar);
        }
        sparseArray.append(i, fVar);
        return fVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f871g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = S.f299a;
        return this.f879q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f867b.getVisibility() == 0 && this.f871g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f868c.getVisibility() == 0;
    }

    public final void f(boolean z2) {
        boolean z3;
        boolean zIsActivated;
        boolean z4;
        q qVarB = b();
        boolean zK = qVarB.k();
        CheckableImageButton checkableImageButton = this.f871g;
        boolean z5 = true;
        if (!zK || (z4 = checkableImageButton.d) == qVarB.l()) {
            z3 = false;
        } else {
            checkableImageButton.setChecked(!z4);
            z3 = true;
        }
        if (!(qVarB instanceof k) || (zIsActivated = checkableImageButton.isActivated()) == qVarB.j()) {
            z5 = z3;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z2 || z5) {
            U.t.V(this.f866a, checkableImageButton, this.f873k);
        }
    }

    public final void g(int i) {
        if (this.i == i) {
            return;
        }
        q qVarB = b();
        Q.b bVar = this.f883u;
        AccessibilityManager accessibilityManager = this.f882t;
        if (bVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new M.b(bVar));
        }
        this.f883u = null;
        qVarB.s();
        this.i = i;
        Iterator it = this.f872j.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        h(i != 0);
        q qVarB2 = b();
        int iD = this.h.f865c;
        if (iD == 0) {
            iD = qVarB2.d();
        }
        Drawable drawableU = iD != 0 ? U.t.u(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f871g;
        checkableImageButton.setImageDrawable(drawableU);
        TextInputLayout textInputLayout = this.f866a;
        if (drawableU != null) {
            U.t.h(textInputLayout, checkableImageButton, this.f873k, this.f874l);
            U.t.V(textInputLayout, checkableImageButton, this.f873k);
        }
        int iC = qVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(qVarB2.k());
        if (!qVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        qVarB2.r();
        Q.b bVarH = qVarB2.h();
        this.f883u = bVarH;
        if (bVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = S.f299a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new M.b(this.f883u));
            }
        }
        View.OnClickListener onClickListenerF = qVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f877o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        U.t.b0(checkableImageButton, onLongClickListener);
        EditText editText = this.f881s;
        if (editText != null) {
            qVarB2.m(editText);
            j(qVarB2);
        }
        U.t.h(textInputLayout, checkableImageButton, this.f873k, this.f874l);
        f(true);
    }

    public final void h(boolean z2) {
        if (d() != z2) {
            this.f871g.setVisibility(z2 ? 0 : 8);
            k();
            m();
            this.f866a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f868c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        U.t.h(this.f866a, checkableImageButton, this.d, this.f869e);
    }

    public final void j(q qVar) {
        if (this.f881s == null) {
            return;
        }
        if (qVar.e() != null) {
            this.f881s.setOnFocusChangeListener(qVar.e());
        }
        if (qVar.g() != null) {
            this.f871g.setOnFocusChangeListener(qVar.g());
        }
    }

    public final void k() {
        this.f867b.setVisibility((this.f871g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f878p == null || this.f880r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f868c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f866a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f2021j.f908q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f866a;
        if (textInputLayout.d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.d;
            WeakHashMap weakHashMap = S.f299a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.d.getPaddingTop();
        int paddingBottom = textInputLayout.d.getPaddingBottom();
        WeakHashMap weakHashMap2 = S.f299a;
        this.f879q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        C0219b0 c0219b0 = this.f879q;
        int visibility = c0219b0.getVisibility();
        int i = (this.f878p == null || this.f880r) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        k();
        c0219b0.setVisibility(i);
        this.f866a.q();
    }
}
