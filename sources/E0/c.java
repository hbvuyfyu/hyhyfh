package E0;

import L.S;
import T0.g;
import T0.k;
import T0.u;
import Z0.i;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.xver.app.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a */
    public final MaterialButton f111a;

    /* JADX INFO: renamed from: b */
    public k f112b;

    /* JADX INFO: renamed from: c */
    public int f113c;
    public int d;

    /* JADX INFO: renamed from: e */
    public int f114e;

    /* JADX INFO: renamed from: f */
    public int f115f;

    /* JADX INFO: renamed from: g */
    public int f116g;
    public int h;
    public PorterDuff.Mode i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f117j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f118k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f119l;

    /* JADX INFO: renamed from: m */
    public g f120m;

    /* JADX INFO: renamed from: q */
    public boolean f124q;

    /* JADX INFO: renamed from: s */
    public RippleDrawable f126s;

    /* JADX INFO: renamed from: t */
    public int f127t;

    /* JADX INFO: renamed from: n */
    public boolean f121n = false;

    /* JADX INFO: renamed from: o */
    public boolean f122o = false;

    /* JADX INFO: renamed from: p */
    public boolean f123p = false;

    /* JADX INFO: renamed from: r */
    public boolean f125r = true;

    public c(MaterialButton materialButton, k kVar) {
        this.f111a = materialButton;
        this.f112b = kVar;
    }

    public final u a() {
        RippleDrawable rippleDrawable = this.f126s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f126s.getNumberOfLayers() > 2 ? (u) this.f126s.getDrawable(2) : (u) this.f126s.getDrawable(1);
    }

    public final g b(boolean z2) {
        RippleDrawable rippleDrawable = this.f126s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f126s.getDrawable(0)).getDrawable()).getDrawable(!z2 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f112b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = S.f299a;
        MaterialButton materialButton = this.f111a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.f114e;
        int i4 = this.f115f;
        this.f115f = i2;
        this.f114e = i;
        if (!this.f122o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        g gVar = new g(this.f112b);
        MaterialButton materialButton = this.f111a;
        gVar.h(materialButton.getContext());
        E.a.h(gVar, this.f117j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            E.a.i(gVar, mode);
        }
        float f2 = this.h;
        ColorStateList colorStateList = this.f118k;
        gVar.f671a.f663j = f2;
        gVar.invalidateSelf();
        T0.f fVar = gVar.f671a;
        if (fVar.d != colorStateList) {
            fVar.d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f112b);
        gVar2.setTint(0);
        float f3 = this.h;
        int iU = this.f121n ? i.u(materialButton, R.attr.colorSurface) : 0;
        gVar2.f671a.f663j = f3;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iU);
        T0.f fVar2 = gVar2.f671a;
        if (fVar2.d != colorStateListValueOf) {
            fVar2.d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f112b);
        this.f120m = gVar3;
        E.a.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(R0.a.b(this.f119l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f113c, this.f114e, this.d, this.f115f), this.f120m);
        this.f126s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.i(this.f127t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f2 = this.h;
            ColorStateList colorStateList = this.f118k;
            gVarB.f671a.f663j = f2;
            gVarB.invalidateSelf();
            T0.f fVar = gVarB.f671a;
            if (fVar.d != colorStateList) {
                fVar.d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f3 = this.h;
                int iU = this.f121n ? i.u(this.f111a, R.attr.colorSurface) : 0;
                gVarB2.f671a.f663j = f3;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iU);
                T0.f fVar2 = gVarB2.f671a;
                if (fVar2.d != colorStateListValueOf) {
                    fVar2.d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
