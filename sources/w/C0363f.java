package w;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: w.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0363f {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f4011a;

    /* JADX INFO: renamed from: b */
    public int f4012b;

    /* JADX INFO: renamed from: c */
    public int f4013c;
    public int d;

    /* JADX INFO: renamed from: e */
    public int f4014e;

    /* JADX INFO: renamed from: f */
    public int f4015f;

    /* JADX INFO: renamed from: g */
    public int f4016g;
    public final /* synthetic */ ConstraintLayout h;

    public C0363f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.f4011a = constraintLayout2;
    }

    public static boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01cb A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(t.C0321d r18, u.C0340b r19) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w.C0363f.b(t.d, u.b):void");
    }
}
