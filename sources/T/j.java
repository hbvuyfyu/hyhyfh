package t;

import r.C0312c;
import r.C0315f;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a */
    public static final boolean[] f3811a = new boolean[3];

    /* JADX WARN: Removed duplicated region for block: B:524:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x0685 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:869:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:896:0x06ec A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(t.C0322e r39, r.C0312c r40, java.util.ArrayList r41, int r42) {
        /*
            Method dump skipped, instruction units count: 1787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t.j.a(t.e, r.c, java.util.ArrayList, int):void");
    }

    public static void b(C0322e c0322e, C0312c c0312c, C0321d c0321d) {
        c0321d.f3726o = -1;
        c0321d.f3728p = -1;
        int i = c0322e.f3729p0[0];
        int[] iArr = c0321d.f3729p0;
        if (i != 2 && iArr[0] == 4) {
            C0320c c0320c = c0321d.f3684I;
            int i2 = c0320c.f3676g;
            int iQ = c0322e.q();
            C0320c c0320c2 = c0321d.f3686K;
            int i3 = iQ - c0320c2.f3676g;
            c0320c.i = c0312c.k(c0320c);
            c0320c2.i = c0312c.k(c0320c2);
            c0312c.d(c0320c.i, i2);
            c0312c.d(c0320c2.i, i3);
            c0321d.f3726o = 2;
            c0321d.f3700Y = i2;
            int i4 = i3 - i2;
            c0321d.f3696U = i4;
            int i5 = c0321d.b0;
            if (i4 < i5) {
                c0321d.f3696U = i5;
            }
        }
        if (c0322e.f3729p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        C0320c c0320c3 = c0321d.f3685J;
        int i6 = c0320c3.f3676g;
        int iK = c0322e.k();
        C0320c c0320c4 = c0321d.f3687L;
        int i7 = iK - c0320c4.f3676g;
        c0320c3.i = c0312c.k(c0320c3);
        c0320c4.i = c0312c.k(c0320c4);
        c0312c.d(c0320c3.i, i6);
        c0312c.d(c0320c4.i, i7);
        if (c0321d.f3703a0 > 0 || c0321d.f3713g0 == 8) {
            C0320c c0320c5 = c0321d.f3688M;
            C0315f c0315fK = c0312c.k(c0320c5);
            c0320c5.i = c0315fK;
            c0312c.d(c0315fK, c0321d.f3703a0 + i6);
        }
        c0321d.f3728p = 2;
        c0321d.f3701Z = i6;
        int i8 = i7 - i6;
        c0321d.f3697V = i8;
        int i9 = c0321d.f3706c0;
        if (i8 < i9) {
            c0321d.f3697V = i9;
        }
    }

    public static final boolean c(int i, int i2) {
        return (i & i2) == i2;
    }
}
