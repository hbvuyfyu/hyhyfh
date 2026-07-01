package f0;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a */
    public final Context f2352a;

    /* JADX INFO: renamed from: b */
    public final i0.j f2353b = new i0.j(this, new C0130k(this, 0));

    /* JADX INFO: renamed from: c */
    public final U.m f2354c;
    public final Activity d;

    /* JADX INFO: renamed from: e */
    public boolean f2355e;

    /* JADX INFO: renamed from: f */
    public final Y.I f2356f;

    /* JADX INFO: renamed from: g */
    public final boolean f2357g;
    public final i1.f h;

    public y(Context context) {
        Object next;
        this.f2352a = context;
        this.f2354c = new U.m(context, 1);
        Iterator it = w1.f.y(context, new C0120a(1)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.d = (Activity) next;
        this.f2356f = new Y.I(1, this);
        this.f2357g = true;
        L l2 = this.f2353b.f2638r;
        l2.a(new x(l2));
        this.f2353b.f2638r.a(new C0122c(this.f2352a));
        this.h = new i1.f(new C0130k(this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r10, f0.C0113A r11) {
        /*
            r9 = this;
            i0.j r0 = r9.f2353b
            j1.h r1 = r0.f2628f
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Ld
            f0.w r1 = r0.f2626c
            goto L17
        Ld:
            j1.h r1 = r0.f2628f
            java.lang.Object r1 = r1.e()
            f0.i r1 = (f0.C0128i) r1
            f0.v r1 = r1.f2294b
        L17:
            if (r1 == 0) goto Lae
            f0.g r2 = r1.b(r10)
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L39
            android.os.Bundle r5 = r2.f2289c
            int r6 = r2.f2287a
            if (r5 == 0) goto L37
            i1.d[] r7 = new i1.d[r3]
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r3)
            i1.d[] r7 = (i1.d[]) r7
            android.os.Bundle r7 = Z0.i.f(r7)
            r7.putAll(r5)
            goto L3b
        L37:
            r7 = r4
            goto L3b
        L39:
            r6 = r10
            goto L37
        L3b:
            if (r6 != 0) goto L51
            r5 = -1
            int r8 = r11.f2248c
            if (r8 != r5) goto L43
            goto L51
        L43:
            if (r8 == r5) goto L50
            boolean r9 = r11.d
            boolean r9 = r0.k(r8, r9, r3)
            if (r9 == 0) goto L50
            r0.b()
        L50:
            return
        L51:
            if (r6 == 0) goto La6
            f0.v r3 = r0.c(r6, r4)
            if (r3 != 0) goto La2
            int r11 = f0.v.f2345f
            U.m r9 = r9.f2354c
            java.lang.String r11 = U.t.t(r9, r6)
            java.lang.String r0 = " cannot be found from the current destination "
            if (r2 != 0) goto L7f
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "Navigation action/destination "
            r10.<init>(r2)
            r10.append(r11)
            r10.append(r0)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7f:
            java.lang.String r2 = "Navigation destination "
            java.lang.String r3 = " referenced from action "
            java.lang.StringBuilder r11 = D.f.e(r2, r11, r3)
            java.lang.String r9 = U.t.t(r9, r10)
            r11.append(r9)
            r11.append(r0)
            r11.append(r1)
            java.lang.String r9 = r11.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        La2:
            r0.j(r3, r7, r11)
            return
        La6:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo"
            r9.<init>(r10)
            throw r9
        Lae:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "No current destination found. Ensure a navigation graph has been set for NavController "
            r11.<init>(r0)
            r11.append(r9)
            r9 = 46
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y.a(int, f0.A):void");
    }
}
