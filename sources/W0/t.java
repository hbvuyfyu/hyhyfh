package W0;

import L.S;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.xver.app.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.C0219b0;
import x0.AbstractC0370a;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f893A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f894B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f897c;
    public final TimeInterpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f900g;
    public final TextInputLayout h;
    public LinearLayout i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0219b0 f909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f910s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f911t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f912u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f913v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f914w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f915x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0219b0 f916y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f917z;

    public t(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f900g = context;
        this.h = textInputLayout;
        this.f904m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f895a = Z0.i.b0(context, R.attr.motionDurationShort4, 217);
        this.f896b = Z0.i.b0(context, R.attr.motionDurationMedium4, 167);
        this.f897c = Z0.i.b0(context, R.attr.motionDurationShort4, 167);
        this.d = Z0.i.c0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC0370a.d);
        LinearInterpolator linearInterpolator = AbstractC0370a.f4177a;
        this.f898e = Z0.i.c0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f899f = Z0.i.c0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(C0219b0 c0219b0, int i) {
        if (this.i == null && this.f902k == null) {
            Context context = this.f900g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.i;
            TextInputLayout textInputLayout = this.h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f902k = new FrameLayout(context);
            this.i.addView(this.f902k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.f902k.setVisibility(0);
            this.f902k.addView(c0219b0);
        } else {
            this.i.addView(c0219b0, new LinearLayout.LayoutParams(-2, -2));
        }
        this.i.setVisibility(0);
        this.f901j++;
    }

    public final void b() {
        if (this.i != null) {
            TextInputLayout textInputLayout = this.h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f900g;
                boolean zJ = Z0.i.J(context);
                LinearLayout linearLayout = this.i;
                WeakHashMap weakHashMap = S.f299a;
                int paddingStart = editText.getPaddingStart();
                if (zJ) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zJ) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zJ) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f903l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z2, C0219b0 c0219b0, int i, int i2, int i3) {
        if (c0219b0 == null || !z2) {
            return;
        }
        if (i == i3 || i == i2) {
            boolean z3 = i3 == i;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0219b0, (Property<C0219b0, Float>) View.ALPHA, z3 ? 1.0f : 0.0f);
            int i4 = this.f897c;
            objectAnimatorOfFloat.setDuration(z3 ? this.f896b : i4);
            objectAnimatorOfFloat.setInterpolator(z3 ? this.f898e : this.f899f);
            if (i == i3 && i2 != 0) {
                objectAnimatorOfFloat.setStartDelay(i4);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c0219b0, (Property<C0219b0, Float>) View.TRANSLATION_Y, -this.f904m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f895a);
            objectAnimatorOfFloat2.setInterpolator(this.d);
            objectAnimatorOfFloat2.setStartDelay(i4);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i) {
        if (i == 1) {
            return this.f909r;
        }
        if (i != 2) {
            return null;
        }
        return this.f916y;
    }

    public final void f() {
        this.f907p = null;
        c();
        if (this.f905n == 1) {
            if (!this.f915x || TextUtils.isEmpty(this.f914w)) {
                this.f906o = 0;
            } else {
                this.f906o = 2;
            }
        }
        i(this.f905n, this.f906o, h(this.f909r, ""));
    }

    public final void g(C0219b0 c0219b0, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.i;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.f902k) != null) {
            frameLayout.removeView(c0219b0);
        } else {
            linearLayout.removeView(c0219b0);
        }
        int i2 = this.f901j - 1;
        this.f901j = i2;
        LinearLayout linearLayout2 = this.i;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(C0219b0 c0219b0, CharSequence charSequence) {
        WeakHashMap weakHashMap = S.f299a;
        TextInputLayout textInputLayout = this.h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f906o == this.f905n && c0219b0 != null && TextUtils.equals(c0219b0.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i, int i2, boolean z2) {
        TextView textViewE;
        TextView textViewE2;
        t tVar = this;
        if (i == i2) {
            return;
        }
        if (z2) {
            AnimatorSet animatorSet = new AnimatorSet();
            tVar.f903l = animatorSet;
            ArrayList arrayList = new ArrayList();
            tVar.d(arrayList, tVar.f915x, tVar.f916y, 2, i, i2);
            tVar.d(arrayList, tVar.f908q, tVar.f909r, 1, i, i2);
            int size = arrayList.size();
            long jMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Animator animator = (Animator) arrayList.get(i3);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            r rVar = new r(this, i2, e(i), i, tVar.e(i2));
            tVar = this;
            animatorSet.addListener(rVar);
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (textViewE2 = tVar.e(i2)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i != 0 && (textViewE = e(i)) != null) {
                textViewE.setVisibility(4);
                if (i == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            tVar.f905n = i2;
        }
        TextInputLayout textInputLayout = tVar.h;
        textInputLayout.r();
        textInputLayout.u(z2, false);
        textInputLayout.x();
    }
}
