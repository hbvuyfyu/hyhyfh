package com.google.android.material.datepicker;

import L.G;
import L.S;
import L.a0;
import L.v0;
import L.w0;
import W0.ViewOnClickListenerC0026a;
import Y.DialogInterfaceOnCancelListenerC0044p;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.xver.app.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import w0.AbstractC0368a;

/* JADX INFO: loaded from: classes.dex */
public final class l<S> extends DialogInterfaceOnCancelListenerC0044p {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f1899A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public CharSequence f1900B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f1901C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public CharSequence f1902D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public TextView f1903E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public CheckableImageButton f1904F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public T0.g f1905G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f1906H0;
    public CharSequence I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public CharSequence f1907J0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashSet f1908m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashSet f1909n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f1910o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public s f1911p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public b f1912q0;
    public j r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1913s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public CharSequence f1914t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f1915u0;
    public int v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1916w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence f1917x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1918y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public CharSequence f1919z0;

    public l() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f1908m0 = new LinkedHashSet();
        this.f1909n0 = new LinkedHashSet();
    }

    public static int P(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarB = v.b();
        calendarB.set(5, 1);
        Calendar calendarA = v.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean Q(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Z0.i.d0(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, new int[]{i});
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z2;
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, Y.AbstractComponentCallbacksC0051x
    public final void A() {
        Z0.i v0Var;
        Z0.i v0Var2;
        super.A();
        Window window = N().getWindow();
        if (this.f1915u0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f1905G0);
            if (!this.f1906H0) {
                View viewFindViewById = I().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListY = Z0.i.y(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListY != null ? Integer.valueOf(colorStateListY.getDefaultColor()) : null;
                int i = Build.VERSION.SDK_INT;
                boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                int iT = Z0.i.t(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    numValueOf = Integer.valueOf(iT);
                }
                if (i >= 30) {
                    a0.a(window, false);
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
                }
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean z3 = Z0.i.I(0) || Z0.i.I(numValueOf.intValue());
                T0.e eVar = new T0.e(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    w0 w0Var = new w0(window.getInsetsController(), eVar);
                    w0Var.f380g = window;
                    v0Var = w0Var;
                } else {
                    v0Var = new v0(window, eVar);
                }
                v0Var.f0(z3);
                boolean z4 = Z0.i.I(0) || Z0.i.I(iT);
                T0.e eVar2 = new T0.e(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    w0 w0Var2 = new w0(window.getInsetsController(), eVar2);
                    w0Var2.f380g = window;
                    v0Var2 = w0Var2;
                } else {
                    v0Var2 = new v0(window, eVar2);
                }
                v0Var2.e0(z4);
                k kVar = new k(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = S.f299a;
                G.u(viewFindViewById, kVar);
                this.f1906H0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = H().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f1905G0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new J0.a(N(), rect));
        }
        H();
        int i2 = this.f1910o0;
        if (i2 == 0) {
            O();
            throw null;
        }
        O();
        b bVar = this.f1912q0;
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", bVar.d);
        jVar.K(bundle);
        this.r0 = jVar;
        s sVar = jVar;
        if (this.v0 == 1) {
            O();
            b bVar2 = this.f1912q0;
            m mVar = new m();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i2);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
            mVar.K(bundle2);
            sVar = mVar;
        }
        this.f1911p0 = sVar;
        this.f1903E0.setText((this.v0 == 1 && H().getResources().getConfiguration().orientation == 2) ? this.f1907J0 : this.I0);
        O();
        throw null;
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, Y.AbstractComponentCallbacksC0051x
    public final void B() {
        this.f1911p0.f1938W.clear();
        super.B();
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p
    public final Dialog M() {
        Context contextH = H();
        H();
        int i = this.f1910o0;
        if (i == 0) {
            O();
            throw null;
        }
        Dialog dialog = new Dialog(contextH, i);
        Context context = dialog.getContext();
        this.f1915u0 = Q(context, android.R.attr.windowFullscreen);
        this.f1905G0 = new T0.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0368a.f4148n, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1905G0.h(context);
        this.f1905G0.j(ColorStateList.valueOf(color));
        T0.g gVar = this.f1905G0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = S.f299a;
        gVar.i(G.i(decorView));
        return dialog;
    }

    public final void O() {
        if (this.f1174f.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f1908m0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f1909n0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f1155F;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, Y.AbstractComponentCallbacksC0051x
    public final void t(Bundle bundle) {
        super.t(bundle);
        if (bundle == null) {
            bundle = this.f1174f;
        }
        this.f1910o0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f1912q0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f1913s0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f1914t0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.v0 = bundle.getInt("INPUT_MODE_KEY");
        this.f1916w0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f1917x0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f1918y0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f1919z0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f1899A0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f1900B0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f1901C0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f1902D0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f1914t0;
        if (text == null) {
            text = H().getResources().getText(this.f1913s0);
        }
        this.I0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f1907J0 = text;
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.f1915u0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f1915u0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(P(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(P(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = S.f299a;
        textView.setAccessibilityLiveRegion(1);
        this.f1904F0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f1903E0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f1904F0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f1904F0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, U.t.u(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], U.t.u(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f1904F0.setChecked(this.v0 != 0);
        S.h(this.f1904F0, null);
        CheckableImageButton checkableImageButton2 = this.f1904F0;
        this.f1904F0.setContentDescription(this.v0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f1904F0.setOnClickListener(new ViewOnClickListenerC0026a(3, this));
        O();
        throw null;
    }

    @Override // Y.DialogInterfaceOnCancelListenerC0044p, Y.AbstractComponentCallbacksC0051x
    public final void z(Bundle bundle) {
        super.z(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f1910o0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.f1912q0;
        a aVar = new a();
        int i = a.f1863b;
        int i2 = a.f1863b;
        long j2 = bVar.f1865a.f1926f;
        long j3 = bVar.f1866b.f1926f;
        aVar.f1864a = Long.valueOf(bVar.d.f1926f);
        j jVar = this.r0;
        n nVar = jVar == null ? null : jVar.f1888Z;
        if (nVar != null) {
            aVar.f1864a = Long.valueOf(nVar.f1926f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f1867c);
        n nVarB = n.b(j2);
        n nVarB2 = n.b(j3);
        d dVar = (d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l2 = aVar.f1864a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(nVarB, nVarB2, dVar, l2 == null ? null : n.b(l2.longValue()), bVar.f1868e));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1913s0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f1914t0);
        bundle.putInt("INPUT_MODE_KEY", this.v0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f1916w0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f1917x0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f1918y0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f1919z0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f1899A0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f1900B0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f1901C0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f1902D0);
    }
}
