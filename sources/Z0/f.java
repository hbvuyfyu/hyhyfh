package Z0;

import L.S;
import L.u0;
import M0.p;
import M0.q;
import T0.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import c0.InterfaceC0106b;
import java.io.Serializable;
import java.util.WeakHashMap;
import k.m;
import k.x;
import w0.AbstractC0368a;

/* JADX INFO: loaded from: classes.dex */
public class f implements p, InterfaceC0106b, x, l0.e {
    public f(View view) {
    }

    public static f d(Context context, int i) {
        i.g("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC0368a.f4149o);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        i.x(context, typedArrayObtainStyledAttributes, 4);
        i.x(context, typedArrayObtainStyledAttributes, 9);
        i.x(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        k.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new T0.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        f fVar = new f();
        i.h(rect.left);
        i.h(rect.top);
        i.h(rect.right);
        i.h(rect.bottom);
        return fVar;
    }

    public static Path e(float f2, float f3, float f4, float f5) {
        Path path = new Path();
        path.moveTo(f2, f3);
        path.lineTo(f4, f5);
        return path;
    }

    @Override // M0.p
    public u0 a(View view, u0 u0Var, q qVar) {
        qVar.d = u0Var.a() + qVar.d;
        WeakHashMap weakHashMap = S.f299a;
        boolean z2 = view.getLayoutDirection() == 1;
        int iB = u0Var.b();
        int iC = u0Var.c();
        int i = qVar.f488a + (z2 ? iC : iB);
        qVar.f488a = i;
        int i2 = qVar.f490c;
        if (!z2) {
            iB = iC;
        }
        int i3 = i2 + iB;
        qVar.f490c = i3;
        view.setPaddingRelative(i, qVar.f489b, i3, qVar.d);
        return u0Var;
    }

    @Override // k.x
    public void b(m mVar, boolean z2) {
    }

    public float c(float f2, float f3) {
        return 1.0f;
    }

    @Override // k.x
    public boolean g(m mVar) {
        return false;
    }

    @Override // l0.e
    public void l(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // l0.e
    public void o() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }
}
