package f0;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.f f2307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1.c f2308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1.c f2309c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.c f2310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0.c f2311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f2312g;
    public final /* synthetic */ y h;

    public n(y yVar, K k2) {
        q1.d.e(k2, "navigator");
        this.h = yVar;
        this.f2307a = new Z0.f();
        y1.c cVar = new y1.c(j1.s.f2743a);
        this.f2308b = cVar;
        y1.c cVar2 = new y1.c(j1.u.f2745a);
        this.f2309c = cVar2;
        this.f2310e = new A0.c(28, cVar);
        this.f2311f = new A0.c(28, cVar2);
        this.f2312g = k2;
    }

    public final void a(C0128i c0128i) {
        q1.d.e(c0128i, "backStackEntry");
        synchronized (this.f2307a) {
            y1.c cVar = this.f2308b;
            Collection collection = (Collection) cVar.a();
            q1.d.e(collection, "<this>");
            ArrayList arrayList = new ArrayList(collection.size() + 1);
            arrayList.addAll(collection);
            arrayList.add(c0128i);
            cVar.b(arrayList);
        }
    }

    public final C0128i b(v vVar, Bundle bundle) {
        i0.j jVar = this.h.f2353b;
        jVar.getClass();
        return I.b(jVar.f2624a.f2354c, vVar, bundle, jVar.h(), jVar.f2634n);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(f0.C0128i r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.n.c(f0.i):void");
    }

    public final void d(C0128i c0128i) {
        int iNextIndex;
        synchronized (this.f2307a) {
            try {
                ArrayList arrayListZ0 = j1.j.z0((Collection) ((y1.c) ((y1.a) this.f2310e.f21b)).a());
                ListIterator listIterator = arrayListZ0.listIterator(arrayListZ0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (q1.d.a(((C0128i) listIterator.previous()).f2297f, c0128i.f2297f)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListZ0.set(iNextIndex, c0128i);
                this.f2308b.b(arrayListZ0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(final C0128i c0128i, final boolean z2) {
        i0.j jVar = this.h.f2353b;
        p1.a aVar = new p1.a(c0128i, z2) { // from class: f0.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0128i f2306b;

            @Override // p1.a
            public final Object a() {
                n nVar = this.f2305a;
                C0128i c0128i2 = this.f2306b;
                synchronized (nVar.f2307a) {
                    try {
                        y1.c cVar = nVar.f2308b;
                        Iterable iterable = (Iterable) cVar.a();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            if (q1.d.a((C0128i) obj, c0128i2)) {
                                break;
                            }
                            arrayList.add(obj);
                        }
                        cVar.b(arrayList);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return i1.g.f2667c;
            }
        };
        jVar.getClass();
        K kB = jVar.f2638r.b(c0128i.f2294b.f2346a);
        jVar.f2642v.put(c0128i, Boolean.valueOf(z2));
        if (!kB.equals(this.f2312g)) {
            Object obj = jVar.f2639s.get(kB);
            q1.d.b(obj);
            ((n) obj).e(c0128i, z2);
            return;
        }
        i0.g gVar = jVar.f2641u;
        if (gVar != null) {
            gVar.c(c0128i);
            aVar.a();
            return;
        }
        j1.h hVar = jVar.f2628f;
        int iIndexOf = hVar.indexOf(c0128i);
        if (iIndexOf < 0) {
            String str = "Ignoring pop of " + c0128i + " as it was not found on the current back stack";
            q1.d.e(str, "message");
            Log.i("NavController", str);
            return;
        }
        int i = iIndexOf + 1;
        if (i != hVar.f2739c) {
            jVar.k(((C0128i) hVar.get(i)).f2294b.f2347b.f2648a, true, false);
        }
        i0.j.m(jVar, c0128i);
        aVar.a();
        jVar.f2625b.a();
        jVar.b();
    }

    public final void f(C0128i c0128i, boolean z2) {
        Object objPrevious;
        y1.c cVar = this.f2309c;
        Iterable iterable = (Iterable) cVar.a();
        boolean z3 = iterable instanceof Collection;
        A0.c cVar2 = this.f2310e;
        if (!z3 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0128i) it.next()) == c0128i) {
                    Iterable iterable2 = (Iterable) ((y1.c) ((y1.a) cVar2.f21b)).a();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C0128i) it2.next()) == c0128i) {
                        }
                    }
                    return;
                }
            }
        }
        cVar.b(j1.z.h0((Set) cVar.a(), c0128i));
        List list = (List) ((y1.c) ((y1.a) cVar2.f21b)).a();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C0128i c0128i2 = (C0128i) objPrevious;
            if (!q1.d.a(c0128i2, c0128i)) {
                y1.a aVar = (y1.a) cVar2.f21b;
                if (((List) ((y1.c) aVar).a()).lastIndexOf(c0128i2) < ((List) ((y1.c) aVar).a()).lastIndexOf(c0128i)) {
                    break;
                }
            }
        }
        C0128i c0128i3 = (C0128i) objPrevious;
        if (c0128i3 != null) {
            cVar.b(j1.z.h0((Set) cVar.a(), c0128i3));
        }
        e(c0128i, z2);
    }

    public final void g(C0128i c0128i) {
        q1.d.e(c0128i, "backStackEntry");
        i0.j jVar = this.h.f2353b;
        jVar.getClass();
        K kB = jVar.f2638r.b(c0128i.f2294b.f2346a);
        if (!kB.equals(this.f2312g)) {
            Object obj = jVar.f2639s.get(kB);
            if (obj != null) {
                ((n) obj).g(c0128i);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + c0128i.f2294b.f2346a + " should already be created").toString());
        }
        p1.l lVar = jVar.f2640t;
        if (lVar != null) {
            lVar.c(c0128i);
            a(c0128i);
            return;
        }
        String str = "Ignoring add of destination " + c0128i.f2294b + " outside of the call to navigate(). ";
        q1.d.e(str, "message");
        Log.i("NavController", str);
    }

    public final void h(C0128i c0128i) {
        y1.c cVar = this.f2309c;
        Iterable iterable = (Iterable) cVar.a();
        boolean z2 = iterable instanceof Collection;
        A0.c cVar2 = this.f2310e;
        if (!z2 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0128i) it.next()) == c0128i) {
                    Iterable iterable2 = (Iterable) ((y1.c) ((y1.a) cVar2.f21b)).a();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((C0128i) it2.next()) == c0128i) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        C0128i c0128i2 = (C0128i) j1.j.s0((List) ((y1.c) ((y1.a) cVar2.f21b)).a());
        if (c0128i2 != null) {
            cVar.b(j1.z.h0((Set) cVar.a(), c0128i2));
        }
        cVar.b(j1.z.h0((Set) cVar.a(), c0128i));
        g(c0128i);
    }
}
