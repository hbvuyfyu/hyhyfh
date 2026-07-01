package f0;

import java.util.Iterator;

/* JADX INFO: renamed from: f0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0130k implements p1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f2301b;

    public /* synthetic */ C0130k(y yVar, int i) {
        this.f2300a = i;
        this.f2301b = yVar;
    }

    @Override // p1.a
    public final Object a() {
        int i;
        switch (this.f2300a) {
            case 0:
                y yVar = this.f2301b;
                Y.I i2 = yVar.f2356f;
                boolean z2 = false;
                if (yVar.f2357g) {
                    j1.h hVar = yVar.f2353b.f2628f;
                    if (hVar == null || !hVar.isEmpty()) {
                        Iterator it = hVar.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((C0128i) it.next()).f2294b instanceof w) && (i = i + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z2 = true;
                    }
                }
                i2.a(z2);
                return i1.g.f2667c;
            default:
                y yVar2 = this.f2301b;
                yVar2.getClass();
                return new z(yVar2.f2352a, yVar2.f2353b.f2638r);
        }
    }
}
