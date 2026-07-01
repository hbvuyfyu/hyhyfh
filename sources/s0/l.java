package s0;

import L.G;
import L.S;
import L.c0;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import l.AbstractC0266z;
import p.AbstractC0303a;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Animator[] f3602w = new Animator[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f3603x = {2, 1, 3, 4};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Z0.f f3604y = new Z0.f();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ThreadLocal f3605z = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f3613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f3614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j[] f3615m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3606a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3607b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3608c = -1;
    public TimeInterpolator d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3609e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3610f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public U.v f3611g = new U.v(4);
    public U.v h = new U.v(4);
    public C0317a i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f3612j = f3603x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f3616n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Animator[] f3617o = f3602w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3618p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3619q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3620r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l f3621s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f3622t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f3623u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Z0.f f3624v = f3604y;

    public static void b(U.v vVar, View view, s sVar) {
        ((o.f) vVar.f778a).put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) vVar.f779b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = S.f299a;
        String strK = G.k(view);
        if (strK != null) {
            o.f fVar = (o.f) vVar.d;
            if (fVar.containsKey(strK)) {
                fVar.put(strK, null);
            } else {
                fVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                o.h hVar = (o.h) vVar.f780c;
                if (hVar.f3479a) {
                    int i = hVar.d;
                    long[] jArr = hVar.f3480b;
                    Object[] objArr = hVar.f3481c;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != o.i.f3482a) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    hVar.f3479a = false;
                    hVar.d = i2;
                }
                if (AbstractC0303a.b(hVar.f3480b, hVar.d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    hVar.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) hVar.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    hVar.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static o.f p() {
        ThreadLocal threadLocal = f3605z;
        o.f fVar = (o.f) threadLocal.get();
        if (fVar != null) {
            return fVar;
        }
        o.f fVar2 = new o.f(0);
        threadLocal.set(fVar2);
        return fVar2;
    }

    public static boolean u(s sVar, s sVar2, String str) {
        Object obj = sVar.f3634a.get(str);
        Object obj2 = sVar2.f3634a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(long j2) {
        this.f3608c = j2;
    }

    public void B(AbstractC0266z abstractC0266z) {
    }

    public void C(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void D(Z0.f fVar) {
        if (fVar == null) {
            this.f3624v = f3604y;
        } else {
            this.f3624v = fVar;
        }
    }

    public void E() {
    }

    public void F(long j2) {
        this.f3607b = j2;
    }

    public final void G() {
        if (this.f3618p == 0) {
            v(this, k.f3598a);
            this.f3620r = false;
        }
        this.f3618p++;
    }

    public String H(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f3608c != -1) {
            sb.append("dur(");
            sb.append(this.f3608c);
            sb.append(") ");
        }
        if (this.f3607b != -1) {
            sb.append("dly(");
            sb.append(this.f3607b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f3609e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3610f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(j jVar) {
        if (this.f3622t == null) {
            this.f3622t = new ArrayList();
        }
        this.f3622t.add(jVar);
    }

    public void c() {
        ArrayList arrayList = this.f3616n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3617o);
        this.f3617o = f3602w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f3617o = animatorArr;
        v(this, k.f3600c);
    }

    public abstract void d(s sVar);

    public final void e(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s sVar = new s(view);
            if (z2) {
                g(sVar);
            } else {
                d(sVar);
            }
            sVar.f3636c.add(this);
            f(sVar);
            if (z2) {
                b(this.f3611g, view, sVar);
            } else {
                b(this.h, view, sVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z2);
            }
        }
    }

    public void f(s sVar) {
    }

    public abstract void g(s sVar);

    public final void h(ViewGroup viewGroup, boolean z2) {
        i(z2);
        ArrayList arrayList = this.f3609e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3610f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                s sVar = new s(viewFindViewById);
                if (z2) {
                    g(sVar);
                } else {
                    d(sVar);
                }
                sVar.f3636c.add(this);
                f(sVar);
                if (z2) {
                    b(this.f3611g, viewFindViewById, sVar);
                } else {
                    b(this.h, viewFindViewById, sVar);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            s sVar2 = new s(view);
            if (z2) {
                g(sVar2);
            } else {
                d(sVar2);
            }
            sVar2.f3636c.add(this);
            f(sVar2);
            if (z2) {
                b(this.f3611g, view, sVar2);
            } else {
                b(this.h, view, sVar2);
            }
        }
    }

    public final void i(boolean z2) {
        if (z2) {
            ((o.f) this.f3611g.f778a).clear();
            ((SparseArray) this.f3611g.f779b).clear();
            ((o.h) this.f3611g.f780c).a();
        } else {
            ((o.f) this.h.f778a).clear();
            ((SparseArray) this.h.f779b).clear();
            ((o.h) this.h.f780c).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f3623u = new ArrayList();
            lVar.f3611g = new U.v(4);
            lVar.h = new U.v(4);
            lVar.f3613k = null;
            lVar.f3614l = null;
            lVar.f3621s = this;
            lVar.f3622t = null;
            return lVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Animator k(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    public void l(ViewGroup viewGroup, U.v vVar, U.v vVar2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        s sVar;
        Animator animator;
        s sVar2;
        o.f fVarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        o().getClass();
        int i3 = 0;
        while (i3 < size) {
            s sVar3 = (s) arrayList.get(i3);
            s sVar4 = (s) arrayList2.get(i3);
            if (sVar3 != null && !sVar3.f3636c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f3636c.contains(this)) {
                sVar4 = null;
            }
            if ((sVar3 != null || sVar4 != null) && (sVar3 == null || sVar4 == null || s(sVar3, sVar4))) {
                Animator animatorK = k(viewGroup, sVar3, sVar4);
                if (animatorK != null) {
                    String str = this.f3606a;
                    if (sVar4 != null) {
                        String[] strArrQ = q();
                        view = sVar4.f3635b;
                        if (strArrQ != null && strArrQ.length > 0) {
                            sVar2 = new s(view);
                            s sVar5 = (s) ((o.f) vVar2.f778a).get(view);
                            i = size;
                            if (sVar5 != null) {
                                int i4 = 0;
                                while (i4 < strArrQ.length) {
                                    HashMap map = sVar2.f3634a;
                                    int i5 = i3;
                                    String str2 = strArrQ[i4];
                                    map.put(str2, sVar5.f3634a.get(str2));
                                    i4++;
                                    i3 = i5;
                                }
                            }
                            i2 = i3;
                            int i6 = fVarP.f3486c;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorK;
                                    break;
                                }
                                i iVar = (i) fVarP.get((Animator) fVarP.f(i7));
                                if (iVar.f3595c != null && iVar.f3593a == view && iVar.f3594b.equals(str) && iVar.f3595c.equals(sVar2)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorK;
                            sVar2 = null;
                        }
                        animatorK = animator;
                        sVar = sVar2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = sVar3.f3635b;
                        sVar = null;
                    }
                    if (animatorK != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        i iVar2 = new i();
                        iVar2.f3593a = view;
                        iVar2.f3594b = str;
                        iVar2.f3595c = sVar;
                        iVar2.d = windowId;
                        iVar2.f3596e = this;
                        iVar2.f3597f = animatorK;
                        fVarP.put(animatorK, iVar2);
                        this.f3623u.add(animatorK);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                i iVar3 = (i) fVarP.get((Animator) this.f3623u.get(sparseIntArray.keyAt(i8)));
                iVar3.f3597f.setStartDelay(iVar3.f3597f.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i = this.f3618p - 1;
        this.f3618p = i;
        if (i == 0) {
            v(this, k.f3599b);
            for (int i2 = 0; i2 < ((o.h) this.f3611g.f780c).e(); i2++) {
                View view = (View) ((o.h) this.f3611g.f780c).f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((o.h) this.h.f780c).e(); i3++) {
                View view2 = (View) ((o.h) this.h.f780c).f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f3620r = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.f3614l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.f3613k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (s0.s) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final s0.s n(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            s0.a r0 = r4.i
            if (r0 == 0) goto L9
            s0.s r4 = r0.n(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.f3613k
            goto L10
        Le:
            java.util.ArrayList r0 = r4.f3614l
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            s0.s r3 = (s0.s) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.f3635b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.f3614l
            goto L35
        L33:
            java.util.ArrayList r4 = r4.f3613k
        L35:
            java.lang.Object r4 = r4.get(r2)
            s0.s r4 = (s0.s) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.l.n(android.view.View, boolean):s0.s");
    }

    public final l o() {
        C0317a c0317a = this.i;
        return c0317a != null ? c0317a.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final s r(View view, boolean z2) {
        C0317a c0317a = this.i;
        if (c0317a != null) {
            return c0317a.r(view, z2);
        }
        return (s) ((o.f) (z2 ? this.f3611g : this.h).f778a).get(view);
    }

    public boolean s(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] strArrQ = q();
            if (strArrQ != null) {
                for (String str : strArrQ) {
                    if (u(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = sVar.f3634a.keySet().iterator();
                while (it.hasNext()) {
                    if (u(sVar, sVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f3609e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f3610f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return H("");
    }

    public final void v(l lVar, k kVar) {
        l lVar2 = this.f3621s;
        if (lVar2 != null) {
            lVar2.v(lVar, kVar);
        }
        ArrayList arrayList = this.f3622t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f3622t.size();
        j[] jVarArr = this.f3615m;
        if (jVarArr == null) {
            jVarArr = new j[size];
        }
        this.f3615m = null;
        j[] jVarArr2 = (j[]) this.f3622t.toArray(jVarArr);
        for (int i = 0; i < size; i++) {
            kVar.a(jVarArr2[i], lVar);
            jVarArr2[i] = null;
        }
        this.f3615m = jVarArr2;
    }

    public void w(ViewGroup viewGroup) {
        if (this.f3620r) {
            return;
        }
        ArrayList arrayList = this.f3616n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3617o);
        this.f3617o = f3602w;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f3617o = animatorArr;
        v(this, k.d);
        this.f3619q = true;
    }

    public l x(j jVar) {
        l lVar;
        ArrayList arrayList = this.f3622t;
        if (arrayList != null) {
            if (!arrayList.remove(jVar) && (lVar = this.f3621s) != null) {
                lVar.x(jVar);
            }
            if (this.f3622t.size() == 0) {
                this.f3622t = null;
            }
        }
        return this;
    }

    public void y(View view) {
        if (this.f3619q) {
            if (!this.f3620r) {
                ArrayList arrayList = this.f3616n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f3617o);
                this.f3617o = f3602w;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f3617o = animatorArr;
                v(this, k.f3601e);
            }
            this.f3619q = false;
        }
    }

    public void z() {
        G();
        o.f fVarP = p();
        for (Animator animator : this.f3623u) {
            if (fVarP.containsKey(animator)) {
                G();
                if (animator != null) {
                    animator.addListener(new c0(this, fVarP));
                    long j2 = this.f3608c;
                    if (j2 >= 0) {
                        animator.setDuration(j2);
                    }
                    long j3 = this.f3607b;
                    if (j3 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new A0.a(4, this));
                    animator.start();
                }
            }
        }
        this.f3623u.clear();
        m();
    }
}
