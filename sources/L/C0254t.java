package l;

import L.C0011l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import f.AbstractC0112a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0254t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f3131a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f3132b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3133c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3135f;

    public /* synthetic */ C0254t(TextView textView) {
        this.f3135f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f3135f;
        Drawable drawableA = R.c.a(compoundButton);
        if (drawableA != null) {
            if (this.f3133c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f3133c) {
                    E.a.h(drawableMutate, this.f3131a);
                }
                if (this.d) {
                    E.a.i(drawableMutate, this.f3132b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        C0252s c0252s = (C0252s) this.f3135f;
        Drawable checkMarkDrawable = c0252s.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f3133c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f3133c) {
                    E.a.h(drawableMutate, this.f3131a);
                }
                if (this.d) {
                    E.a.i(drawableMutate, this.f3132b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c0252s.getDrawableState());
                }
                c0252s.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f3135f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0112a.f2232m;
        C0011l c0011lS = C0011l.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c0011lS.f350c;
        Context context2 = compoundButton.getContext();
        WeakHashMap weakHashMap = L.S.f299a;
        L.M.d(compoundButton, context2, iArr, attributeSet, (TypedArray) c0011lS.f350c, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                R.b.c(compoundButton, c0011lS.g(2));
            }
            if (typedArray.hasValue(3)) {
                R.b.d(compoundButton, AbstractC0237k0.b(typedArray.getInt(3, -1), null));
            }
            c0011lS.u();
        } catch (Throwable th) {
            c0011lS.u();
            throw th;
        }
    }
}
