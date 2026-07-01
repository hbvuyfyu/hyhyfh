package l;

import L.C0011l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.xver.app.R;
import f.AbstractC0112a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0252s extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0254t f3126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0.l f3127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0214Y f3128c;
    public C0264y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0252s(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        AbstractC0201Q0.a(context);
        AbstractC0199P0.a(this, getContext());
        C0214Y c0214y = new C0214Y(this);
        this.f3128c = c0214y;
        c0214y.f(attributeSet, R.attr.checkedTextViewStyle);
        c0214y.b();
        i0.l lVar = new i0.l(this);
        this.f3127b = lVar;
        lVar.d(attributeSet, R.attr.checkedTextViewStyle);
        this.f3126a = new C0254t(this);
        Context context2 = getContext();
        int[] iArr = AbstractC0112a.f2231l;
        C0011l c0011lS = C0011l.s(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) c0011lS.f350c;
        Context context3 = getContext();
        WeakHashMap weakHashMap = L.S.f299a;
        L.M.d(this, context3, iArr, attributeSet, (TypedArray) c0011lS.f350c, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(U.t.u(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(U.t.u(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(U.t.u(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c0011lS.g(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(AbstractC0237k0.b(typedArray.getInt(3, -1), null));
            }
            c0011lS.u();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            c0011lS.u();
            throw th;
        }
    }

    private C0264y getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new C0264y(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0214Y c0214y = this.f3128c;
        if (c0214y != null) {
            c0214y.b();
        }
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            lVar.a();
        }
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            c0254t.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            return c0254t.f3131a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            return c0254t.f3132b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3128c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3128c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0266z.q(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().b(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            lVar.f(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            if (c0254t.f3134e) {
                c0254t.f3134e = false;
            } else {
                c0254t.f3134e = true;
                c0254t.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0214Y c0214y = this.f3128c;
        if (c0214y != null) {
            c0214y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0214Y c0214y = this.f3128c;
        if (c0214y != null) {
            c0214y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().c(z2);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3127b;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            c0254t.f3131a = colorStateList;
            c0254t.f3133c = true;
            c0254t.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0254t c0254t = this.f3126a;
        if (c0254t != null) {
            c0254t.f3132b = mode;
            c0254t.d = true;
            c0254t.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0214Y c0214y = this.f3128c;
        c0214y.i(colorStateList);
        c0214y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0214Y c0214y = this.f3128c;
        c0214y.j(mode);
        c0214y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0214Y c0214y = this.f3128c;
        if (c0214y != null) {
            c0214y.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(U.t.u(getContext(), i));
    }
}
