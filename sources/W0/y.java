package W0;

import L.C0011l;
import L.S;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.xver.app.R;
import java.util.WeakHashMap;
import l.C0219b0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0219b0 f933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f934c;
    public final CheckableImageButton d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f937g;
    public ImageView.ScaleType h;
    public View.OnLongClickListener i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f938j;

    public y(TextInputLayout textInputLayout, C0011l c0011l) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f932a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.d = checkableImageButton;
        C0219b0 c0219b0 = new C0219b0(getContext(), null);
        this.f933b = c0219b0;
        if (Z0.i.J(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.i;
        checkableImageButton.setOnClickListener(null);
        U.t.b0(checkableImageButton, onLongClickListener);
        this.i = null;
        checkableImageButton.setOnLongClickListener(null);
        U.t.b0(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c0011l.f350c;
        if (typedArray.hasValue(69)) {
            this.f935e = Z0.i.w(getContext(), c0011l, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f936f = M0.m.i(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(c0011l.h(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f937g) {
            this.f937g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeN = U.t.n(typedArray.getInt(68, -1));
            this.h = scaleTypeN;
            checkableImageButton.setScaleType(scaleTypeN);
        }
        c0219b0.setVisibility(8);
        c0219b0.setId(R.id.textinput_prefix_text);
        c0219b0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = S.f299a;
        c0219b0.setAccessibilityLiveRegion(1);
        c0219b0.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            c0219b0.setTextColor(c0011l.g(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f934c = TextUtils.isEmpty(text2) ? null : text2;
        c0219b0.setText(text2);
        e();
        addView(checkableImageButton);
        addView(c0219b0);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap weakHashMap = S.f299a;
        return this.f933b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f935e;
            PorterDuff.Mode mode = this.f936f;
            TextInputLayout textInputLayout = this.f932a;
            U.t.h(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            U.t.V(textInputLayout, checkableImageButton, this.f935e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.i;
        checkableImageButton.setOnClickListener(null);
        U.t.b0(checkableImageButton, onLongClickListener);
        this.i = null;
        checkableImageButton.setOnLongClickListener(null);
        U.t.b0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z2) {
        CheckableImageButton checkableImageButton = this.d;
        if ((checkableImageButton.getVisibility() == 0) != z2) {
            checkableImageButton.setVisibility(z2 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f932a.d;
        if (editText == null) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = S.f299a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = S.f299a;
        this.f933b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i = (this.f934c == null || this.f938j) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.f933b.setVisibility(i);
        this.f932a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
