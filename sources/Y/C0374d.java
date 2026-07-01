package y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import x.AbstractC0369a;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374d extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0371a f4192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4194c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4197g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f4200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f4203o;

    public C0374d() {
        super(-2, -2);
        this.f4193b = false;
        this.f4194c = 0;
        this.d = 0;
        this.f4195e = -1;
        this.f4196f = -1;
        this.f4197g = 0;
        this.h = 0;
        this.f4203o = new Rect();
    }

    public final boolean a(int i) {
        if (i == 0) {
            return this.f4201m;
        }
        if (i != 1) {
            return false;
        }
        return this.f4202n;
    }

    public C0374d(Context context, AttributeSet attributeSet) {
        AbstractC0371a abstractC0371a;
        super(context, attributeSet);
        this.f4193b = false;
        this.f4194c = 0;
        this.d = 0;
        this.f4195e = -1;
        this.f4196f = -1;
        this.f4197g = 0;
        this.h = 0;
        this.f4203o = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0369a.f4176b);
        this.f4194c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f4196f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f4195e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f4197g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f4193b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f1463t;
            if (TextUtils.isEmpty(string)) {
                abstractC0371a = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1463t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1465v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1464u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0371a = (AbstractC0371a) constructor.newInstance(context, attributeSet);
                } catch (Exception e2) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e2);
                }
            }
            this.f4192a = abstractC0371a;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0371a abstractC0371a2 = this.f4192a;
        if (abstractC0371a2 != null) {
            abstractC0371a2.c(this);
        }
    }

    public C0374d(C0374d c0374d) {
        super((ViewGroup.MarginLayoutParams) c0374d);
        this.f4193b = false;
        this.f4194c = 0;
        this.d = 0;
        this.f4195e = -1;
        this.f4196f = -1;
        this.f4197g = 0;
        this.h = 0;
        this.f4203o = new Rect();
    }

    public C0374d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f4193b = false;
        this.f4194c = 0;
        this.d = 0;
        this.f4195e = -1;
        this.f4196f = -1;
        this.f4197g = 0;
        this.h = 0;
        this.f4203o = new Rect();
    }

    public C0374d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4193b = false;
        this.f4194c = 0;
        this.d = 0;
        this.f4195e = -1;
        this.f4196f = -1;
        this.f4197g = 0;
        this.h = 0;
        this.f4203o = new Rect();
    }
}
