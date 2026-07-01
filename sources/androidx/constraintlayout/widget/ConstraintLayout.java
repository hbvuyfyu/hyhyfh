package androidx.constraintlayout.widget;

import C.j;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import r.C0312c;
import t.C0321d;
import t.C0322e;
import t.h;
import w.AbstractC0360c;
import w.AbstractC0361d;
import w.C0362e;
import w.C0363f;
import w.n;
import w.o;
import w.p;
import w.r;
import w.s;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static s f1450p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0322e f1453c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1456g;
    public boolean h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f1457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f1458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f1460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f1461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0363f f1462o;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1451a = new SparseArray();
        this.f1452b = new ArrayList(4);
        this.f1453c = new C0322e();
        this.d = 0;
        this.f1454e = 0;
        this.f1455f = Integer.MAX_VALUE;
        this.f1456g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.f1457j = null;
        this.f1458k = null;
        this.f1459l = -1;
        this.f1460m = new HashMap();
        this.f1461n = new SparseArray();
        this.f1462o = new C0363f(this, this);
        i(attributeSet, 0);
    }

    public static C0362e g() {
        C0362e c0362e = new C0362e(-2, -2);
        c0362e.f3973a = -1;
        c0362e.f3975b = -1;
        c0362e.f3976c = -1.0f;
        c0362e.d = true;
        c0362e.f3979e = -1;
        c0362e.f3981f = -1;
        c0362e.f3983g = -1;
        c0362e.h = -1;
        c0362e.i = -1;
        c0362e.f3987j = -1;
        c0362e.f3989k = -1;
        c0362e.f3991l = -1;
        c0362e.f3993m = -1;
        c0362e.f3995n = -1;
        c0362e.f3997o = -1;
        c0362e.f3999p = -1;
        c0362e.f4001q = 0;
        c0362e.f4002r = 0.0f;
        c0362e.f4003s = -1;
        c0362e.f4004t = -1;
        c0362e.f4005u = -1;
        c0362e.f4006v = -1;
        c0362e.f4007w = Integer.MIN_VALUE;
        c0362e.f4008x = Integer.MIN_VALUE;
        c0362e.f4009y = Integer.MIN_VALUE;
        c0362e.f4010z = Integer.MIN_VALUE;
        c0362e.f3948A = Integer.MIN_VALUE;
        c0362e.f3949B = Integer.MIN_VALUE;
        c0362e.f3950C = Integer.MIN_VALUE;
        c0362e.f3951D = 0;
        c0362e.f3952E = 0.5f;
        c0362e.f3953F = 0.5f;
        c0362e.G = null;
        c0362e.f3954H = -1.0f;
        c0362e.f3955I = -1.0f;
        c0362e.f3956J = 0;
        c0362e.f3957K = 0;
        c0362e.f3958L = 0;
        c0362e.f3959M = 0;
        c0362e.f3960N = 0;
        c0362e.f3961O = 0;
        c0362e.f3962P = 0;
        c0362e.f3963Q = 0;
        c0362e.f3964R = 1.0f;
        c0362e.f3965S = 1.0f;
        c0362e.f3966T = -1;
        c0362e.f3967U = -1;
        c0362e.f3968V = -1;
        c0362e.f3969W = false;
        c0362e.f3970X = false;
        c0362e.f3971Y = null;
        c0362e.f3972Z = 0;
        c0362e.f3974a0 = true;
        c0362e.b0 = true;
        c0362e.f3977c0 = false;
        c0362e.f3978d0 = false;
        c0362e.f3980e0 = false;
        c0362e.f3982f0 = -1;
        c0362e.f3984g0 = -1;
        c0362e.f3985h0 = -1;
        c0362e.f3986i0 = -1;
        c0362e.f3988j0 = Integer.MIN_VALUE;
        c0362e.f3990k0 = Integer.MIN_VALUE;
        c0362e.f3992l0 = 0.5f;
        c0362e.f4000p0 = new C0321d();
        return c0362e;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static s getSharedValues() {
        if (f1450p == null) {
            s sVar = new s();
            new SparseIntArray();
            new HashMap();
            f1450p = sVar;
        }
        return f1450p;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0362e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f1452b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((AbstractC0360c) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = i6;
                        float f3 = i7;
                        float f4 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0362e c0362e = new C0362e(context, attributeSet);
        c0362e.f3973a = -1;
        c0362e.f3975b = -1;
        c0362e.f3976c = -1.0f;
        c0362e.d = true;
        c0362e.f3979e = -1;
        c0362e.f3981f = -1;
        c0362e.f3983g = -1;
        c0362e.h = -1;
        c0362e.i = -1;
        c0362e.f3987j = -1;
        c0362e.f3989k = -1;
        c0362e.f3991l = -1;
        c0362e.f3993m = -1;
        c0362e.f3995n = -1;
        c0362e.f3997o = -1;
        c0362e.f3999p = -1;
        c0362e.f4001q = 0;
        c0362e.f4002r = 0.0f;
        c0362e.f4003s = -1;
        c0362e.f4004t = -1;
        c0362e.f4005u = -1;
        c0362e.f4006v = -1;
        c0362e.f4007w = Integer.MIN_VALUE;
        c0362e.f4008x = Integer.MIN_VALUE;
        c0362e.f4009y = Integer.MIN_VALUE;
        c0362e.f4010z = Integer.MIN_VALUE;
        c0362e.f3948A = Integer.MIN_VALUE;
        c0362e.f3949B = Integer.MIN_VALUE;
        c0362e.f3950C = Integer.MIN_VALUE;
        c0362e.f3951D = 0;
        c0362e.f3952E = 0.5f;
        c0362e.f3953F = 0.5f;
        c0362e.G = null;
        c0362e.f3954H = -1.0f;
        c0362e.f3955I = -1.0f;
        c0362e.f3956J = 0;
        c0362e.f3957K = 0;
        c0362e.f3958L = 0;
        c0362e.f3959M = 0;
        c0362e.f3960N = 0;
        c0362e.f3961O = 0;
        c0362e.f3962P = 0;
        c0362e.f3963Q = 0;
        c0362e.f3964R = 1.0f;
        c0362e.f3965S = 1.0f;
        c0362e.f3966T = -1;
        c0362e.f3967U = -1;
        c0362e.f3968V = -1;
        c0362e.f3969W = false;
        c0362e.f3970X = false;
        c0362e.f3971Y = null;
        c0362e.f3972Z = 0;
        c0362e.f3974a0 = true;
        c0362e.b0 = true;
        c0362e.f3977c0 = false;
        c0362e.f3978d0 = false;
        c0362e.f3980e0 = false;
        c0362e.f3982f0 = -1;
        c0362e.f3984g0 = -1;
        c0362e.f3985h0 = -1;
        c0362e.f3986i0 = -1;
        c0362e.f3988j0 = Integer.MIN_VALUE;
        c0362e.f3990k0 = Integer.MIN_VALUE;
        c0362e.f3992l0 = 0.5f;
        c0362e.f4000p0 = new C0321d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4126b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = AbstractC0361d.f3947a.get(index);
            switch (i2) {
                case 1:
                    c0362e.f3968V = typedArrayObtainStyledAttributes.getInt(index, c0362e.f3968V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3999p);
                    c0362e.f3999p = resourceId;
                    if (resourceId == -1) {
                        c0362e.f3999p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    c0362e.f4001q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f4001q);
                    break;
                case 4:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f4002r) % 360.0f;
                    c0362e.f4002r = f2;
                    if (f2 < 0.0f) {
                        c0362e.f4002r = (360.0f - f2) % 360.0f;
                    }
                    break;
                case 5:
                    c0362e.f3973a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0362e.f3973a);
                    break;
                case 6:
                    c0362e.f3975b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0362e.f3975b);
                    break;
                case 7:
                    c0362e.f3976c = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3976c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3979e);
                    c0362e.f3979e = resourceId2;
                    if (resourceId2 == -1) {
                        c0362e.f3979e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3981f);
                    c0362e.f3981f = resourceId3;
                    if (resourceId3 == -1) {
                        c0362e.f3981f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3983g);
                    c0362e.f3983g = resourceId4;
                    if (resourceId4 == -1) {
                        c0362e.f3983g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.h);
                    c0362e.h = resourceId5;
                    if (resourceId5 == -1) {
                        c0362e.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.i);
                    c0362e.i = resourceId6;
                    if (resourceId6 == -1) {
                        c0362e.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3987j);
                    c0362e.f3987j = resourceId7;
                    if (resourceId7 == -1) {
                        c0362e.f3987j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3989k);
                    c0362e.f3989k = resourceId8;
                    if (resourceId8 == -1) {
                        c0362e.f3989k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3991l);
                    c0362e.f3991l = resourceId9;
                    if (resourceId9 == -1) {
                        c0362e.f3991l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3993m);
                    c0362e.f3993m = resourceId10;
                    if (resourceId10 == -1) {
                        c0362e.f3993m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f4003s);
                    c0362e.f4003s = resourceId11;
                    if (resourceId11 == -1) {
                        c0362e.f4003s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f4004t);
                    c0362e.f4004t = resourceId12;
                    if (resourceId12 == -1) {
                        c0362e.f4004t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f4005u);
                    c0362e.f4005u = resourceId13;
                    if (resourceId13 == -1) {
                        c0362e.f4005u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f4006v);
                    c0362e.f4006v = resourceId14;
                    if (resourceId14 == -1) {
                        c0362e.f4006v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    c0362e.f4007w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f4007w);
                    break;
                case 22:
                    c0362e.f4008x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f4008x);
                    break;
                case 23:
                    c0362e.f4009y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f4009y);
                    break;
                case 24:
                    c0362e.f4010z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f4010z);
                    break;
                case 25:
                    c0362e.f3948A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3948A);
                    break;
                case 26:
                    c0362e.f3949B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3949B);
                    break;
                case 27:
                    c0362e.f3969W = typedArrayObtainStyledAttributes.getBoolean(index, c0362e.f3969W);
                    break;
                case 28:
                    c0362e.f3970X = typedArrayObtainStyledAttributes.getBoolean(index, c0362e.f3970X);
                    break;
                case 29:
                    c0362e.f3952E = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3952E);
                    break;
                case 30:
                    c0362e.f3953F = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3953F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0362e.f3958L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0362e.f3959M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        c0362e.f3960N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3960N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0362e.f3960N) == -2) {
                            c0362e.f3960N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        c0362e.f3962P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3962P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0362e.f3962P) == -2) {
                            c0362e.f3962P = -2;
                        }
                    }
                    break;
                case 35:
                    c0362e.f3964R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3964R));
                    c0362e.f3958L = 2;
                    break;
                case 36:
                    try {
                        c0362e.f3961O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3961O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0362e.f3961O) == -2) {
                            c0362e.f3961O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        c0362e.f3963Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3963Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0362e.f3963Q) == -2) {
                            c0362e.f3963Q = -2;
                        }
                    }
                    break;
                case 38:
                    c0362e.f3965S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3965S));
                    c0362e.f3959M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            n.h(c0362e, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            c0362e.f3954H = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3954H);
                            break;
                        case 46:
                            c0362e.f3955I = typedArrayObtainStyledAttributes.getFloat(index, c0362e.f3955I);
                            break;
                        case 47:
                            c0362e.f3956J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            c0362e.f3957K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c0362e.f3966T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0362e.f3966T);
                            break;
                        case 50:
                            c0362e.f3967U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0362e.f3967U);
                            break;
                        case 51:
                            c0362e.f3971Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3995n);
                            c0362e.f3995n = resourceId15;
                            if (resourceId15 == -1) {
                                c0362e.f3995n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, c0362e.f3997o);
                            c0362e.f3997o = resourceId16;
                            if (resourceId16 == -1) {
                                c0362e.f3997o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            c0362e.f3951D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3951D);
                            break;
                        case 55:
                            c0362e.f3950C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0362e.f3950C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    n.g(c0362e, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    n.g(c0362e, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    c0362e.f3972Z = typedArrayObtainStyledAttributes.getInt(index, c0362e.f3972Z);
                                    break;
                                case 67:
                                    c0362e.d = typedArrayObtainStyledAttributes.getBoolean(index, c0362e.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        c0362e.a();
        return c0362e;
    }

    public int getMaxHeight() {
        return this.f1456g;
    }

    public int getMaxWidth() {
        return this.f1455f;
    }

    public int getMinHeight() {
        return this.f1454e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.f1453c.f3743D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C0322e c0322e = this.f1453c;
        if (c0322e.f3716j == null) {
            int id2 = getId();
            if (id2 != -1) {
                c0322e.f3716j = getContext().getResources().getResourceEntryName(id2);
            } else {
                c0322e.f3716j = "parent";
            }
        }
        if (c0322e.f3714h0 == null) {
            c0322e.f3714h0 = c0322e.f3716j;
            Log.v("ConstraintLayout", " setDebugName " + c0322e.f3714h0);
        }
        for (C0321d c0321d : c0322e.f3751q0) {
            View view = c0321d.f3711f0;
            if (view != null) {
                if (c0321d.f3716j == null && (id = view.getId()) != -1) {
                    c0321d.f3716j = getContext().getResources().getResourceEntryName(id);
                }
                if (c0321d.f3714h0 == null) {
                    c0321d.f3714h0 = c0321d.f3716j;
                    Log.v("ConstraintLayout", " setDebugName " + c0321d.f3714h0);
                }
            }
        }
        c0322e.n(sb);
        return sb.toString();
    }

    public final C0321d h(View view) {
        if (view == this) {
            return this.f1453c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C0362e) {
            return ((C0362e) view.getLayoutParams()).f4000p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C0362e) {
            return ((C0362e) view.getLayoutParams()).f4000p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i) {
        C0322e c0322e = this.f1453c;
        c0322e.f3711f0 = this;
        C0363f c0363f = this.f1462o;
        c0322e.f3754u0 = c0363f;
        c0322e.f3752s0.f3889f = c0363f;
        this.f1451a.put(getId(), this);
        this.f1457j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f4126b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == 17) {
                    this.f1454e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1454e);
                } else if (index == 14) {
                    this.f1455f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1455f);
                } else if (index == 15) {
                    this.f1456g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1456g);
                } else if (index == 113) {
                    this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1458k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        n nVar = new n();
                        this.f1457j = nVar;
                        nVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1457j = null;
                    }
                    this.f1459l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c0322e.f3743D0 = this.i;
        C0312c.f3543q = c0322e.W(512);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r13) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.j(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0353  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(t.C0322e r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.k(t.e, int, int, int):void");
    }

    public final void l(C0321d c0321d, C0362e c0362e, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.f1451a.get(i);
        C0321d c0321d2 = (C0321d) sparseArray.get(i);
        if (c0321d2 == null || view == null || !(view.getLayoutParams() instanceof C0362e)) {
            return;
        }
        c0362e.f3977c0 = true;
        if (i2 == 6) {
            C0362e c0362e2 = (C0362e) view.getLayoutParams();
            c0362e2.f3977c0 = true;
            c0362e2.f4000p0.f3681E = true;
        }
        c0321d.i(6).b(c0321d2.i(i2), c0362e.f3951D, c0362e.f3950C, true);
        c0321d.f3681E = true;
        c0321d.i(3).j();
        c0321d.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0362e c0362e = (C0362e) childAt.getLayoutParams();
            C0321d c0321d = c0362e.f4000p0;
            if (childAt.getVisibility() != 8 || c0362e.f3978d0 || c0362e.f3980e0 || zIsInEditMode) {
                int iR = c0321d.r();
                int iS = c0321d.s();
                childAt.layout(iR, iS, c0321d.q() + iR, c0321d.k() + iS);
            }
        }
        ArrayList arrayList = this.f1452b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC0360c) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0547  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 1548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C0321d c0321dH = h(view);
        if ((view instanceof p) && !(c0321dH instanceof h)) {
            C0362e c0362e = (C0362e) view.getLayoutParams();
            h hVar = new h();
            c0362e.f4000p0 = hVar;
            c0362e.f3978d0 = true;
            hVar.S(c0362e.f3968V);
        }
        if (view instanceof AbstractC0360c) {
            AbstractC0360c abstractC0360c = (AbstractC0360c) view;
            abstractC0360c.i();
            ((C0362e) view.getLayoutParams()).f3980e0 = true;
            ArrayList arrayList = this.f1452b;
            if (!arrayList.contains(abstractC0360c)) {
                arrayList.add(abstractC0360c);
            }
        }
        this.f1451a.put(view.getId(), view);
        this.h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1451a.remove(view.getId());
        C0321d c0321dH = h(view);
        this.f1453c.f3751q0.remove(c0321dH);
        c0321dH.C();
        this.f1452b.remove(view);
        this.h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.h = true;
        super.requestLayout();
    }

    public void setConstraintSet(n nVar) {
        this.f1457j = nVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.f1451a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f1456g) {
            return;
        }
        this.f1456g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f1455f) {
            return;
        }
        this.f1455f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f1454e) {
            return;
        }
        this.f1454e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(o oVar) {
        j jVar = this.f1458k;
        if (jVar != null) {
            jVar.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.i = i;
        C0322e c0322e = this.f1453c;
        c0322e.f3743D0 = i;
        C0312c.f3543q = c0322e.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1451a = new SparseArray();
        this.f1452b = new ArrayList(4);
        this.f1453c = new C0322e();
        this.d = 0;
        this.f1454e = 0;
        this.f1455f = Integer.MAX_VALUE;
        this.f1456g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.f1457j = null;
        this.f1458k = null;
        this.f1459l = -1;
        this.f1460m = new HashMap();
        this.f1461n = new SparseArray();
        this.f1462o = new C0363f(this, this);
        i(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C0362e c0362e = new C0362e(layoutParams);
        c0362e.f3973a = -1;
        c0362e.f3975b = -1;
        c0362e.f3976c = -1.0f;
        c0362e.d = true;
        c0362e.f3979e = -1;
        c0362e.f3981f = -1;
        c0362e.f3983g = -1;
        c0362e.h = -1;
        c0362e.i = -1;
        c0362e.f3987j = -1;
        c0362e.f3989k = -1;
        c0362e.f3991l = -1;
        c0362e.f3993m = -1;
        c0362e.f3995n = -1;
        c0362e.f3997o = -1;
        c0362e.f3999p = -1;
        c0362e.f4001q = 0;
        c0362e.f4002r = 0.0f;
        c0362e.f4003s = -1;
        c0362e.f4004t = -1;
        c0362e.f4005u = -1;
        c0362e.f4006v = -1;
        c0362e.f4007w = Integer.MIN_VALUE;
        c0362e.f4008x = Integer.MIN_VALUE;
        c0362e.f4009y = Integer.MIN_VALUE;
        c0362e.f4010z = Integer.MIN_VALUE;
        c0362e.f3948A = Integer.MIN_VALUE;
        c0362e.f3949B = Integer.MIN_VALUE;
        c0362e.f3950C = Integer.MIN_VALUE;
        c0362e.f3951D = 0;
        c0362e.f3952E = 0.5f;
        c0362e.f3953F = 0.5f;
        c0362e.G = null;
        c0362e.f3954H = -1.0f;
        c0362e.f3955I = -1.0f;
        c0362e.f3956J = 0;
        c0362e.f3957K = 0;
        c0362e.f3958L = 0;
        c0362e.f3959M = 0;
        c0362e.f3960N = 0;
        c0362e.f3961O = 0;
        c0362e.f3962P = 0;
        c0362e.f3963Q = 0;
        c0362e.f3964R = 1.0f;
        c0362e.f3965S = 1.0f;
        c0362e.f3966T = -1;
        c0362e.f3967U = -1;
        c0362e.f3968V = -1;
        c0362e.f3969W = false;
        c0362e.f3970X = false;
        c0362e.f3971Y = null;
        c0362e.f3972Z = 0;
        c0362e.f3974a0 = true;
        c0362e.b0 = true;
        c0362e.f3977c0 = false;
        c0362e.f3978d0 = false;
        c0362e.f3980e0 = false;
        c0362e.f3982f0 = -1;
        c0362e.f3984g0 = -1;
        c0362e.f3985h0 = -1;
        c0362e.f3986i0 = -1;
        c0362e.f3988j0 = Integer.MIN_VALUE;
        c0362e.f3990k0 = Integer.MIN_VALUE;
        c0362e.f3992l0 = 0.5f;
        c0362e.f4000p0 = new C0321d();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) c0362e).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) c0362e).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) c0362e).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) c0362e).bottomMargin = marginLayoutParams.bottomMargin;
            c0362e.setMarginStart(marginLayoutParams.getMarginStart());
            c0362e.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof C0362e)) {
            return c0362e;
        }
        C0362e c0362e2 = (C0362e) layoutParams;
        c0362e.f3973a = c0362e2.f3973a;
        c0362e.f3975b = c0362e2.f3975b;
        c0362e.f3976c = c0362e2.f3976c;
        c0362e.d = c0362e2.d;
        c0362e.f3979e = c0362e2.f3979e;
        c0362e.f3981f = c0362e2.f3981f;
        c0362e.f3983g = c0362e2.f3983g;
        c0362e.h = c0362e2.h;
        c0362e.i = c0362e2.i;
        c0362e.f3987j = c0362e2.f3987j;
        c0362e.f3989k = c0362e2.f3989k;
        c0362e.f3991l = c0362e2.f3991l;
        c0362e.f3993m = c0362e2.f3993m;
        c0362e.f3995n = c0362e2.f3995n;
        c0362e.f3997o = c0362e2.f3997o;
        c0362e.f3999p = c0362e2.f3999p;
        c0362e.f4001q = c0362e2.f4001q;
        c0362e.f4002r = c0362e2.f4002r;
        c0362e.f4003s = c0362e2.f4003s;
        c0362e.f4004t = c0362e2.f4004t;
        c0362e.f4005u = c0362e2.f4005u;
        c0362e.f4006v = c0362e2.f4006v;
        c0362e.f4007w = c0362e2.f4007w;
        c0362e.f4008x = c0362e2.f4008x;
        c0362e.f4009y = c0362e2.f4009y;
        c0362e.f4010z = c0362e2.f4010z;
        c0362e.f3948A = c0362e2.f3948A;
        c0362e.f3949B = c0362e2.f3949B;
        c0362e.f3950C = c0362e2.f3950C;
        c0362e.f3951D = c0362e2.f3951D;
        c0362e.f3952E = c0362e2.f3952E;
        c0362e.f3953F = c0362e2.f3953F;
        c0362e.G = c0362e2.G;
        c0362e.f3954H = c0362e2.f3954H;
        c0362e.f3955I = c0362e2.f3955I;
        c0362e.f3956J = c0362e2.f3956J;
        c0362e.f3957K = c0362e2.f3957K;
        c0362e.f3969W = c0362e2.f3969W;
        c0362e.f3970X = c0362e2.f3970X;
        c0362e.f3958L = c0362e2.f3958L;
        c0362e.f3959M = c0362e2.f3959M;
        c0362e.f3960N = c0362e2.f3960N;
        c0362e.f3962P = c0362e2.f3962P;
        c0362e.f3961O = c0362e2.f3961O;
        c0362e.f3963Q = c0362e2.f3963Q;
        c0362e.f3964R = c0362e2.f3964R;
        c0362e.f3965S = c0362e2.f3965S;
        c0362e.f3966T = c0362e2.f3966T;
        c0362e.f3967U = c0362e2.f3967U;
        c0362e.f3968V = c0362e2.f3968V;
        c0362e.f3974a0 = c0362e2.f3974a0;
        c0362e.b0 = c0362e2.b0;
        c0362e.f3977c0 = c0362e2.f3977c0;
        c0362e.f3978d0 = c0362e2.f3978d0;
        c0362e.f3982f0 = c0362e2.f3982f0;
        c0362e.f3984g0 = c0362e2.f3984g0;
        c0362e.f3985h0 = c0362e2.f3985h0;
        c0362e.f3986i0 = c0362e2.f3986i0;
        c0362e.f3988j0 = c0362e2.f3988j0;
        c0362e.f3990k0 = c0362e2.f3990k0;
        c0362e.f3992l0 = c0362e2.f3992l0;
        c0362e.f3971Y = c0362e2.f3971Y;
        c0362e.f3972Z = c0362e2.f3972Z;
        c0362e.f4000p0 = c0362e2.f4000p0;
        return c0362e;
    }
}
