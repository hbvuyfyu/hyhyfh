package u;

import java.util.ArrayList;
import java.util.Iterator;
import t.C0320c;
import t.C0321d;
import t.C0322e;

/* JADX INFO: renamed from: u.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0341c extends AbstractC0353o {

    /* JADX INFO: renamed from: k */
    public final ArrayList f3883k;

    /* JADX INFO: renamed from: l */
    public int f3884l;

    public C0341c(C0321d c0321d, int i) {
        C0321d c0321d2;
        super(c0321d);
        this.f3883k = new ArrayList();
        this.f3916f = i;
        C0321d c0321d3 = this.f3913b;
        C0321d c0321dM = c0321d3.m(i);
        while (true) {
            C0321d c0321d4 = c0321dM;
            c0321d2 = c0321d3;
            c0321d3 = c0321d4;
            if (c0321d3 == null) {
                break;
            } else {
                c0321dM = c0321d3.m(this.f3916f);
            }
        }
        this.f3913b = c0321d2;
        int i2 = this.f3916f;
        AbstractC0353o abstractC0353o = i2 == 0 ? c0321d2.d : i2 == 1 ? c0321d2.f3708e : null;
        ArrayList<AbstractC0353o> arrayList = this.f3883k;
        arrayList.add(abstractC0353o);
        C0321d c0321dL = c0321d2.l(this.f3916f);
        while (c0321dL != null) {
            int i3 = this.f3916f;
            arrayList.add(i3 == 0 ? c0321dL.d : i3 == 1 ? c0321dL.f3708e : null);
            c0321dL = c0321dL.l(this.f3916f);
        }
        for (AbstractC0353o abstractC0353o2 : arrayList) {
            int i4 = this.f3916f;
            if (i4 == 0) {
                abstractC0353o2.f3913b.f3704b = this;
            } else if (i4 == 1) {
                abstractC0353o2.f3913b.f3705c = this;
            }
        }
        if (this.f3916f == 0 && ((C0322e) this.f3913b.f3695T).v0 && arrayList.size() > 1) {
            this.f3913b = ((AbstractC0353o) arrayList.get(arrayList.size() - 1)).f3913b;
        }
        this.f3884l = this.f3916f == 0 ? this.f3913b.f3715i0 : this.f3913b.f3717j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0152  */
    @Override // u.InterfaceC0342d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(u.InterfaceC0342d r28) {
        /*
            Method dump skipped, instruction units count: 950
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C0341c.a(u.d):void");
    }

    @Override // u.AbstractC0353o
    public final void d() {
        ArrayList arrayList = this.f3883k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0353o) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C0321d c0321d = ((AbstractC0353o) arrayList.get(0)).f3913b;
        C0321d c0321d2 = ((AbstractC0353o) arrayList.get(size - 1)).f3913b;
        int i = this.f3916f;
        C0344f c0344f = this.i;
        C0344f c0344f2 = this.h;
        if (i == 0) {
            C0320c c0320c = c0321d.f3684I;
            C0320c c0320c2 = c0321d2.f3686K;
            C0344f c0344fI = AbstractC0353o.i(c0320c, 0);
            int iE = c0320c.e();
            C0321d c0321dM = m();
            if (c0321dM != null) {
                iE = c0321dM.f3684I.e();
            }
            if (c0344fI != null) {
                AbstractC0353o.b(c0344f2, c0344fI, iE);
            }
            C0344f c0344fI2 = AbstractC0353o.i(c0320c2, 0);
            int iE2 = c0320c2.e();
            C0321d c0321dN = n();
            if (c0321dN != null) {
                iE2 = c0321dN.f3686K.e();
            }
            if (c0344fI2 != null) {
                AbstractC0353o.b(c0344f, c0344fI2, -iE2);
            }
        } else {
            C0320c c0320c3 = c0321d.f3685J;
            C0320c c0320c4 = c0321d2.f3687L;
            C0344f c0344fI3 = AbstractC0353o.i(c0320c3, 1);
            int iE3 = c0320c3.e();
            C0321d c0321dM2 = m();
            if (c0321dM2 != null) {
                iE3 = c0321dM2.f3685J.e();
            }
            if (c0344fI3 != null) {
                AbstractC0353o.b(c0344f2, c0344fI3, iE3);
            }
            C0344f c0344fI4 = AbstractC0353o.i(c0320c4, 1);
            int iE4 = c0320c4.e();
            C0321d c0321dN2 = n();
            if (c0321dN2 != null) {
                iE4 = c0321dN2.f3687L.e();
            }
            if (c0344fI4 != null) {
                AbstractC0353o.b(c0344f, c0344fI4, -iE4);
            }
        }
        c0344f2.f3891a = this;
        c0344f.f3891a = this;
    }

    @Override // u.AbstractC0353o
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3883k;
            if (i >= arrayList.size()) {
                return;
            }
            ((AbstractC0353o) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // u.AbstractC0353o
    public final void f() {
        this.f3914c = null;
        Iterator it = this.f3883k.iterator();
        while (it.hasNext()) {
            ((AbstractC0353o) it.next()).f();
        }
    }

    @Override // u.AbstractC0353o
    public final long j() {
        ArrayList arrayList = this.f3883k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            AbstractC0353o abstractC0353o = (AbstractC0353o) arrayList.get(i);
            j2 = ((long) abstractC0353o.i.f3895f) + abstractC0353o.j() + j2 + ((long) abstractC0353o.h.f3895f);
        }
        return j2;
    }

    @Override // u.AbstractC0353o
    public final boolean k() {
        ArrayList arrayList = this.f3883k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((AbstractC0353o) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final C0321d m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3883k;
            if (i >= arrayList.size()) {
                return null;
            }
            C0321d c0321d = ((AbstractC0353o) arrayList.get(i)).f3913b;
            if (c0321d.f3713g0 != 8) {
                return c0321d;
            }
            i++;
        }
    }

    public final C0321d n() {
        ArrayList arrayList = this.f3883k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0321d c0321d = ((AbstractC0353o) arrayList.get(size)).f3913b;
            if (c0321d.f3713g0 != 8) {
                return c0321d;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f3916f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC0353o abstractC0353o : this.f3883k) {
            sb.append("<");
            sb.append(abstractC0353o);
            sb.append("> ");
        }
        return sb.toString();
    }
}
