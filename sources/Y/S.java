package Y;

import L.C0011l;
import a.C0058e;
import a.InterfaceC0056c;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0093v;
import androidx.lifecycle.EnumC0087o;
import androidx.lifecycle.InterfaceC0091t;
import c.C0101e;
import c0.C0105a;
import com.xver.app.R;
import e0.C0111a;
import g.AbstractActivityC0141i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: A */
    public C0101e f979A;

    /* JADX INFO: renamed from: B */
    public C0101e f980B;

    /* JADX INFO: renamed from: C */
    public C0101e f981C;

    /* JADX INFO: renamed from: D */
    public ArrayDeque f982D;

    /* JADX INFO: renamed from: E */
    public boolean f983E;

    /* JADX INFO: renamed from: F */
    public boolean f984F;
    public boolean G;

    /* JADX INFO: renamed from: H */
    public boolean f985H;

    /* JADX INFO: renamed from: I */
    public boolean f986I;

    /* JADX INFO: renamed from: J */
    public ArrayList f987J;

    /* JADX INFO: renamed from: K */
    public ArrayList f988K;

    /* JADX INFO: renamed from: L */
    public ArrayList f989L;

    /* JADX INFO: renamed from: M */
    public V f990M;

    /* JADX INFO: renamed from: N */
    public final D0.i f991N;

    /* JADX INFO: renamed from: b */
    public boolean f993b;
    public ArrayList d;

    /* JADX INFO: renamed from: e */
    public ArrayList f995e;

    /* JADX INFO: renamed from: g */
    public a.v f997g;

    /* JADX INFO: renamed from: l */
    public ArrayList f1000l;

    /* JADX INFO: renamed from: m */
    public final C.j f1001m;

    /* JADX INFO: renamed from: n */
    public final CopyOnWriteArrayList f1002n;

    /* JADX INFO: renamed from: o */
    public final F f1003o;

    /* JADX INFO: renamed from: p */
    public final F f1004p;

    /* JADX INFO: renamed from: q */
    public final F f1005q;

    /* JADX INFO: renamed from: r */
    public final F f1006r;

    /* JADX INFO: renamed from: s */
    public final J f1007s;

    /* JADX INFO: renamed from: t */
    public int f1008t;

    /* JADX INFO: renamed from: u */
    public B f1009u;

    /* JADX INFO: renamed from: v */
    public U.t f1010v;

    /* JADX INFO: renamed from: w */
    public AbstractComponentCallbacksC0051x f1011w;

    /* JADX INFO: renamed from: x */
    public AbstractComponentCallbacksC0051x f1012x;

    /* JADX INFO: renamed from: y */
    public final K f1013y;

    /* JADX INFO: renamed from: z */
    public final T0.e f1014z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f992a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final U.v f994c = new U.v(1);

    /* JADX INFO: renamed from: f */
    public final E f996f = new E(this);
    public final I h = new I(0, this);
    public final AtomicInteger i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    public final Map f998j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    public final Map f999k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v13, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v14, types: [Y.F] */
    /* JADX WARN: Type inference failed for: r0v15, types: [Y.F] */
    public S() {
        final int i = 0;
        Collections.synchronizedMap(new HashMap());
        this.f1001m = new C.j(this);
        this.f1002n = new CopyOnWriteArrayList();
        this.f1003o = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f957b;

            {
                this.f957b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i) {
                    case 0:
                        S s2 = this.f957b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f957b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f957b;
                        if (s4.J()) {
                            boolean z2 = fVar.f1a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f957b;
                        if (s5.J()) {
                            boolean z3 = pVar.f12a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f1004p = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f957b;

            {
                this.f957b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        S s2 = this.f957b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f957b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f957b;
                        if (s4.J()) {
                            boolean z2 = fVar.f1a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f957b;
                        if (s5.J()) {
                            boolean z3 = pVar.f12a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.f1005q = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f957b;

            {
                this.f957b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        S s2 = this.f957b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f957b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f957b;
                        if (s4.J()) {
                            boolean z2 = fVar.f1a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f957b;
                        if (s5.J()) {
                            boolean z3 = pVar.f12a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.f1006r = new K.a(this) { // from class: Y.F

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ S f957b;

            {
                this.f957b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i4) {
                    case 0:
                        S s2 = this.f957b;
                        if (s2.J()) {
                            s2.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        S s3 = this.f957b;
                        if (s3.J() && num.intValue() == 80) {
                            s3.l(false);
                            break;
                        }
                        break;
                    case 2:
                        A.f fVar = (A.f) obj;
                        S s4 = this.f957b;
                        if (s4.J()) {
                            boolean z2 = fVar.f1a;
                            s4.m(false);
                        }
                        break;
                    default:
                        A.p pVar = (A.p) obj;
                        S s5 = this.f957b;
                        if (s5.J()) {
                            boolean z3 = pVar.f12a;
                            s5.r(false);
                        }
                        break;
                }
            }
        };
        this.f1007s = new J(this);
        this.f1008t = -1;
        this.f1013y = new K(this);
        this.f1014z = new T0.e(8);
        this.f982D = new ArrayDeque();
        this.f991N = new D0.i(6, this);
    }

    public static boolean H(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean I(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        abstractComponentCallbacksC0051x.getClass();
        boolean zI = false;
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 : abstractComponentCallbacksC0051x.f1187u.f994c.g()) {
            if (abstractComponentCallbacksC0051x2 != null) {
                zI = I(abstractComponentCallbacksC0051x2);
            }
            if (zI) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (abstractComponentCallbacksC0051x == null) {
            return true;
        }
        if (abstractComponentCallbacksC0051x.f1152C) {
            return abstractComponentCallbacksC0051x.f1185s == null || K(abstractComponentCallbacksC0051x.f1188v);
        }
        return false;
    }

    public static boolean L(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (abstractComponentCallbacksC0051x == null) {
            return true;
        }
        S s2 = abstractComponentCallbacksC0051x.f1185s;
        return abstractComponentCallbacksC0051x.equals(s2.f1012x) && L(s2.f1011w);
    }

    public static void b0(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (H(2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC0051x);
        }
        if (abstractComponentCallbacksC0051x.f1192z) {
            abstractComponentCallbacksC0051x.f1192z = false;
            abstractComponentCallbacksC0051x.f1158J = !abstractComponentCallbacksC0051x.f1158J;
        }
    }

    public final int A(String str, int i, boolean z2) {
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z2) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            C0029a c0029a = (C0029a) this.d.get(size);
            if ((str != null && str.equals(c0029a.i)) || (i >= 0 && i == c0029a.f1063s)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z2) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0029a c0029a2 = (C0029a) this.d.get(size - 1);
            if ((str == null || !str.equals(c0029a2.i)) && (i < 0 || i != c0029a2.f1063s)) {
                break;
            }
            size--;
        }
        return size;
    }

    public final AbstractComponentCallbacksC0051x B(int i) {
        U.v vVar = this.f994c;
        ArrayList arrayList = (ArrayList) vVar.f778a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = (AbstractComponentCallbacksC0051x) arrayList.get(size);
            if (abstractComponentCallbacksC0051x != null && abstractComponentCallbacksC0051x.f1189w == i) {
                return abstractComponentCallbacksC0051x;
            }
        }
        for (Y y2 : ((HashMap) vVar.f779b).values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = y2.f1040c;
                if (abstractComponentCallbacksC0051x2.f1189w == i) {
                    return abstractComponentCallbacksC0051x2;
                }
            }
        }
        return null;
    }

    public final AbstractComponentCallbacksC0051x C(String str) {
        U.v vVar = this.f994c;
        if (str != null) {
            ArrayList arrayList = (ArrayList) vVar.f778a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = (AbstractComponentCallbacksC0051x) arrayList.get(size);
                if (abstractComponentCallbacksC0051x != null && str.equals(abstractComponentCallbacksC0051x.f1191y)) {
                    return abstractComponentCallbacksC0051x;
                }
            }
        }
        if (str == null) {
            vVar.getClass();
            return null;
        }
        for (Y y2 : ((HashMap) vVar.f779b).values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = y2.f1040c;
                if (str.equals(abstractComponentCallbacksC0051x2.f1191y)) {
                    return abstractComponentCallbacksC0051x2;
                }
            }
        }
        return null;
    }

    public final ViewGroup D(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        ViewGroup viewGroup = abstractComponentCallbacksC0051x.f1154E;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC0051x.f1190x <= 0 || !this.f1010v.Q()) {
            return null;
        }
        View viewP = this.f1010v.P(abstractComponentCallbacksC0051x.f1190x);
        if (viewP instanceof ViewGroup) {
            return (ViewGroup) viewP;
        }
        return null;
    }

    public final K E() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1011w;
        return abstractComponentCallbacksC0051x != null ? abstractComponentCallbacksC0051x.f1185s.E() : this.f1013y;
    }

    public final T0.e F() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1011w;
        return abstractComponentCallbacksC0051x != null ? abstractComponentCallbacksC0051x.f1185s.F() : this.f1014z;
    }

    public final void G(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (H(2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC0051x);
        }
        if (abstractComponentCallbacksC0051x.f1192z) {
            return;
        }
        abstractComponentCallbacksC0051x.f1192z = true;
        abstractComponentCallbacksC0051x.f1158J = true ^ abstractComponentCallbacksC0051x.f1158J;
        a0(abstractComponentCallbacksC0051x);
    }

    public final boolean J() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1011w;
        if (abstractComponentCallbacksC0051x == null) {
            return true;
        }
        return abstractComponentCallbacksC0051x.f1186t != null && abstractComponentCallbacksC0051x.f1177k && abstractComponentCallbacksC0051x.k().J();
    }

    public final boolean M() {
        return this.f984F || this.G;
    }

    public final void N(int i, boolean z2) {
        HashMap map;
        B b2;
        if (this.f1009u == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i != this.f1008t) {
            this.f1008t = i;
            U.v vVar = this.f994c;
            Iterator it = ((ArrayList) vVar.f778a).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = (HashMap) vVar.f779b;
                if (!zHasNext) {
                    break;
                }
                Y y2 = (Y) map.get(((AbstractComponentCallbacksC0051x) it.next()).f1173e);
                if (y2 != null) {
                    y2.k();
                }
            }
            for (Y y3 : map.values()) {
                if (y3 != null) {
                    y3.k();
                    AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = y3.f1040c;
                    if (abstractComponentCallbacksC0051x.f1178l && !abstractComponentCallbacksC0051x.p()) {
                        if (abstractComponentCallbacksC0051x.f1179m && !((HashMap) vVar.f780c).containsKey(abstractComponentCallbacksC0051x.f1173e)) {
                            vVar.n(y3.o(), abstractComponentCallbacksC0051x.f1173e);
                        }
                        vVar.k(y3);
                    }
                }
            }
            c0();
            if (this.f983E && (b2 = this.f1009u) != null && this.f1008t == 7) {
                b2.i.invalidateOptionsMenu();
                this.f983E = false;
            }
        }
    }

    public final void O() {
        if (this.f1009u == null) {
            return;
        }
        this.f984F = false;
        this.G = false;
        this.f990M.f1026g = false;
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null) {
                abstractComponentCallbacksC0051x.f1187u.O();
            }
        }
    }

    public final boolean P() {
        return Q(-1, 0);
    }

    public final boolean Q(int i, int i2) {
        y(false);
        x(true);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1012x;
        if (abstractComponentCallbacksC0051x != null && i < 0 && abstractComponentCallbacksC0051x.g().P()) {
            return true;
        }
        boolean zR = R(this.f987J, this.f988K, null, i, i2);
        if (zR) {
            this.f993b = true;
            try {
                T(this.f987J, this.f988K);
            } finally {
                d();
            }
        }
        e0();
        if (this.f986I) {
            this.f986I = false;
            c0();
        }
        ((HashMap) this.f994c.f779b).values().removeAll(Collections.singleton(null));
        return zR;
    }

    public final boolean R(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iA = A(str, i, (i2 & 1) != 0);
        if (iA < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iA; size--) {
            arrayList.add((C0029a) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void S(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (H(2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC0051x + " nesting=" + abstractComponentCallbacksC0051x.f1184r);
        }
        boolean zP = abstractComponentCallbacksC0051x.p();
        if (abstractComponentCallbacksC0051x.f1150A && zP) {
            return;
        }
        U.v vVar = this.f994c;
        synchronized (((ArrayList) vVar.f778a)) {
            ((ArrayList) vVar.f778a).remove(abstractComponentCallbacksC0051x);
        }
        abstractComponentCallbacksC0051x.f1177k = false;
        if (I(abstractComponentCallbacksC0051x)) {
            this.f983E = true;
        }
        abstractComponentCallbacksC0051x.f1178l = true;
        a0(abstractComponentCallbacksC0051x);
    }

    public final void T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C0029a) arrayList.get(i)).f1060p) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((C0029a) arrayList.get(i2)).f1060p) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void U(Bundle bundle) {
        C.j jVar;
        Y y2;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f1009u.f947f.getClassLoader());
                this.f999k.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f1009u.f947f.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        U.v vVar = this.f994c;
        HashMap map2 = (HashMap) vVar.f780c;
        map2.clear();
        map2.putAll(map);
        T t2 = (T) bundle.getParcelable("state");
        if (t2 == null) {
            return;
        }
        HashMap map3 = (HashMap) vVar.f779b;
        map3.clear();
        Iterator it = t2.f1015a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            jVar = this.f1001m;
            if (!zHasNext) {
                break;
            }
            Bundle bundleN = vVar.n(null, (String) it.next());
            if (bundleN != null) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = (AbstractComponentCallbacksC0051x) this.f990M.f1022b.get(((X) bundleN.getParcelable("state")).f1028b);
                if (abstractComponentCallbacksC0051x != null) {
                    if (H(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC0051x);
                    }
                    y2 = new Y(jVar, vVar, abstractComponentCallbacksC0051x, bundleN);
                } else {
                    y2 = new Y(this.f1001m, this.f994c, this.f1009u.f947f.getClassLoader(), E(), bundleN);
                }
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = y2.f1040c;
                abstractComponentCallbacksC0051x2.f1171b = bundleN;
                abstractComponentCallbacksC0051x2.f1185s = this;
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC0051x2.f1173e + "): " + abstractComponentCallbacksC0051x2);
                }
                y2.m(this.f1009u.f947f.getClassLoader());
                vVar.j(y2);
                y2.f1041e = this.f1008t;
            }
        }
        V v2 = this.f990M;
        v2.getClass();
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x3 : new ArrayList(v2.f1022b.values())) {
            if (map3.get(abstractComponentCallbacksC0051x3.f1173e) == null) {
                if (H(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC0051x3 + " that was not found in the set of active Fragments " + t2.f1015a);
                }
                this.f990M.f(abstractComponentCallbacksC0051x3);
                abstractComponentCallbacksC0051x3.f1185s = this;
                Y y3 = new Y(jVar, vVar, abstractComponentCallbacksC0051x3);
                y3.f1041e = 1;
                y3.k();
                abstractComponentCallbacksC0051x3.f1178l = true;
                y3.k();
            }
        }
        ArrayList<String> arrayList = t2.f1016b;
        ((ArrayList) vVar.f778a).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051xC = vVar.c(str3);
                if (abstractComponentCallbacksC0051xC == null) {
                    throw new IllegalStateException(D.f.d("No instantiated fragment for (", str3, ")"));
                }
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + abstractComponentCallbacksC0051xC);
                }
                vVar.a(abstractComponentCallbacksC0051xC);
            }
        }
        if (t2.f1017c != null) {
            this.d = new ArrayList(t2.f1017c.length);
            int i = 0;
            while (true) {
                C0030b[] c0030bArr = t2.f1017c;
                if (i >= c0030bArr.length) {
                    break;
                }
                C0030b c0030b = c0030bArr[i];
                c0030b.getClass();
                C0029a c0029a = new C0029a(this);
                c0030b.a(c0029a);
                c0029a.f1063s = c0030b.f1074g;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = c0030b.f1070b;
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i2);
                    if (str4 != null) {
                        ((Z) c0029a.f1048a.get(i2)).f1043b = vVar.c(str4);
                    }
                    i2++;
                }
                c0029a.c(1);
                if (H(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + c0029a.f1063s + "): " + c0029a);
                    PrintWriter printWriter = new PrintWriter(new b0());
                    c0029a.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(c0029a);
                i++;
            }
        } else {
            this.d = null;
        }
        this.i.set(t2.d);
        String str5 = t2.f1018e;
        if (str5 != null) {
            AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051xC2 = vVar.c(str5);
            this.f1012x = abstractComponentCallbacksC0051xC2;
            q(abstractComponentCallbacksC0051xC2);
        }
        ArrayList arrayList3 = t2.f1019f;
        if (arrayList3 != null) {
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                this.f998j.put((String) arrayList3.get(i3), (C0031c) t2.f1020g.get(i3));
            }
        }
        this.f982D = new ArrayDeque(t2.h);
    }

    public final Bundle V() {
        int i;
        ArrayList arrayList;
        C0030b[] c0030bArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0039k c0039k = (C0039k) it.next();
            if (c0039k.f1113e) {
                if (H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0039k.f1113e = false;
                c0039k.c();
            }
        }
        v();
        y(true);
        this.f984F = true;
        this.f990M.f1026g = true;
        U.v vVar = this.f994c;
        vVar.getClass();
        HashMap map = (HashMap) vVar.f779b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Y y2 : map.values()) {
            if (y2 != null) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = y2.f1040c;
                vVar.n(y2.o(), abstractComponentCallbacksC0051x.f1173e);
                arrayList2.add(abstractComponentCallbacksC0051x.f1173e);
                if (H(2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC0051x + ": " + abstractComponentCallbacksC0051x.f1171b);
                }
            }
        }
        HashMap map2 = (HashMap) this.f994c.f780c;
        if (!map2.isEmpty()) {
            U.v vVar2 = this.f994c;
            synchronized (((ArrayList) vVar2.f778a)) {
                try {
                    if (((ArrayList) vVar2.f778a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) vVar2.f778a).size());
                        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 : (ArrayList) vVar2.f778a) {
                            arrayList.add(abstractComponentCallbacksC0051x2.f1173e);
                            if (H(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC0051x2.f1173e + "): " + abstractComponentCallbacksC0051x2);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList3 = this.d;
            if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                c0030bArr = null;
            } else {
                c0030bArr = new C0030b[size];
                for (i = 0; i < size; i++) {
                    c0030bArr[i] = new C0030b((C0029a) this.d.get(i));
                    if (H(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.d.get(i));
                    }
                }
            }
            T t2 = new T();
            t2.f1018e = null;
            ArrayList arrayList4 = new ArrayList();
            t2.f1019f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            t2.f1020g = arrayList5;
            t2.f1015a = arrayList2;
            t2.f1016b = arrayList;
            t2.f1017c = c0030bArr;
            t2.d = this.i.get();
            AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x3 = this.f1012x;
            if (abstractComponentCallbacksC0051x3 != null) {
                t2.f1018e = abstractComponentCallbacksC0051x3.f1173e;
            }
            arrayList4.addAll(this.f998j.keySet());
            arrayList5.addAll(this.f998j.values());
            t2.h = new ArrayList(this.f982D);
            bundle.putParcelable("state", t2);
            for (String str : this.f999k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f999k.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) map2.get(str2));
            }
        } else if (H(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void W() {
        synchronized (this.f992a) {
            try {
                if (this.f992a.size() == 1) {
                    this.f1009u.f948g.removeCallbacks(this.f991N);
                    this.f1009u.f948g.post(this.f991N);
                    e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x, boolean z2) {
        ViewGroup viewGroupD = D(abstractComponentCallbacksC0051x);
        if (viewGroupD == null || !(viewGroupD instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupD).setDrawDisappearingViewsLast(!z2);
    }

    public final void Y(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x, EnumC0087o enumC0087o) {
        if (abstractComponentCallbacksC0051x.equals(this.f994c.c(abstractComponentCallbacksC0051x.f1173e)) && (abstractComponentCallbacksC0051x.f1186t == null || abstractComponentCallbacksC0051x.f1185s == this)) {
            abstractComponentCallbacksC0051x.f1161M = enumC0087o;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0051x + " is not an active fragment of FragmentManager " + this);
    }

    public final void Z(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (abstractComponentCallbacksC0051x != null) {
            if (!abstractComponentCallbacksC0051x.equals(this.f994c.c(abstractComponentCallbacksC0051x.f1173e)) || (abstractComponentCallbacksC0051x.f1186t != null && abstractComponentCallbacksC0051x.f1185s != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0051x + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = this.f1012x;
        this.f1012x = abstractComponentCallbacksC0051x;
        q(abstractComponentCallbacksC0051x2);
        q(this.f1012x);
    }

    public final Y a(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        String str = abstractComponentCallbacksC0051x.f1160L;
        if (str != null) {
            Z.d.c(abstractComponentCallbacksC0051x, str);
        }
        if (H(2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC0051x);
        }
        Y yF = f(abstractComponentCallbacksC0051x);
        abstractComponentCallbacksC0051x.f1185s = this;
        U.v vVar = this.f994c;
        vVar.j(yF);
        if (!abstractComponentCallbacksC0051x.f1150A) {
            vVar.a(abstractComponentCallbacksC0051x);
            abstractComponentCallbacksC0051x.f1178l = false;
            if (abstractComponentCallbacksC0051x.f1155F == null) {
                abstractComponentCallbacksC0051x.f1158J = false;
            }
            if (I(abstractComponentCallbacksC0051x)) {
                this.f983E = true;
            }
        }
        return yF;
    }

    public final void a0(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        ViewGroup viewGroupD = D(abstractComponentCallbacksC0051x);
        if (viewGroupD != null) {
            C0048u c0048u = abstractComponentCallbacksC0051x.f1157I;
            if ((c0048u == null ? 0 : c0048u.f1144e) + (c0048u == null ? 0 : c0048u.d) + (c0048u == null ? 0 : c0048u.f1143c) + (c0048u == null ? 0 : c0048u.f1142b) > 0) {
                if (viewGroupD.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupD.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC0051x);
                }
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = (AbstractComponentCallbacksC0051x) viewGroupD.getTag(R.id.visible_removing_fragment_view_tag);
                C0048u c0048u2 = abstractComponentCallbacksC0051x.f1157I;
                boolean z2 = c0048u2 != null ? c0048u2.f1141a : false;
                if (abstractComponentCallbacksC0051x2.f1157I == null) {
                    return;
                }
                abstractComponentCallbacksC0051x2.f().f1141a = z2;
            }
        }
    }

    public final void b(B b2, U.t tVar, AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        String str;
        if (this.f1009u != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1009u = b2;
        this.f1010v = tVar;
        this.f1011w = abstractComponentCallbacksC0051x;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1002n;
        if (abstractComponentCallbacksC0051x != null) {
            copyOnWriteArrayList.add(new L(abstractComponentCallbacksC0051x));
        } else if (b2 != null) {
            copyOnWriteArrayList.add(b2);
        }
        if (this.f1011w != null) {
            e0();
        }
        if (b2 != null) {
            a.v vVarH = b2.i.h();
            this.f997g = vVarH;
            InterfaceC0091t interfaceC0091t = abstractComponentCallbacksC0051x != null ? abstractComponentCallbacksC0051x : b2;
            vVarH.getClass();
            I i = this.h;
            q1.d.e(i, "onBackPressedCallback");
            C0093v c0093vD = interfaceC0091t.d();
            if (c0093vD.f1588c != EnumC0087o.f1578a) {
                i.f963b.add(new a.s(vVarH, c0093vD, i));
                vVarH.c();
                i.f964c = new a.u(0, vVarH);
            }
        }
        if (abstractComponentCallbacksC0051x != null) {
            V v2 = abstractComponentCallbacksC0051x.f1185s.f990M;
            HashMap map = v2.f1023c;
            V v3 = (V) map.get(abstractComponentCallbacksC0051x.f1173e);
            if (v3 == null) {
                v3 = new V(v2.f1024e);
                map.put(abstractComponentCallbacksC0051x.f1173e, v3);
            }
            this.f990M = v3;
        } else if (b2 != null) {
            androidx.lifecycle.V vC = b2.i.c();
            U u2 = V.h;
            q1.d.e(vC, "store");
            C0105a c0105a = C0105a.f1728b;
            q1.d.e(c0105a, "defaultCreationExtras");
            U.v vVar = new U.v(vC, u2, c0105a);
            q1.b bVarA = q1.i.a(V.class);
            String strS = U.t.s(bVarA);
            if (strS == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f990M = (V) vVar.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS));
        } else {
            this.f990M = new V(false);
        }
        this.f990M.f1026g = M();
        this.f994c.d = this.f990M;
        B b3 = this.f1009u;
        if (b3 != null && abstractComponentCallbacksC0051x == null) {
            C.j jVarB = b3.b();
            jVarB.I("android:support:fragments", new G(0, this));
            Bundle bundleB = jVarB.b("android:support:fragments");
            if (bundleB != null) {
                U(bundleB);
            }
        }
        B b4 = this.f1009u;
        if (b4 != null) {
            AbstractActivityC0141i abstractActivityC0141i = b4.i;
            if (abstractComponentCallbacksC0051x != null) {
                str = abstractComponentCallbacksC0051x.f1173e + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            String strC = D.f.c(str2, "StartActivityForResult");
            M m2 = new M(3);
            H h = new H(this, 1);
            C0058e c0058e = abstractActivityC0141i.f1261j;
            this.f979A = c0058e.c(strC, m2, h);
            this.f980B = c0058e.c(D.f.c(str2, "StartIntentSenderForResult"), new M(0), new H(this, 2));
            this.f981C = c0058e.c(D.f.c(str2, "RequestPermissions"), new M(1), new H(this, 0));
        }
        B b5 = this.f1009u;
        if (b5 != null) {
            b5.i.f(this.f1003o);
        }
        B b6 = this.f1009u;
        if (b6 != null) {
            b6.i.f1263l.add(this.f1004p);
        }
        B b7 = this.f1009u;
        if (b7 != null) {
            b7.i.f1265n.add(this.f1005q);
        }
        B b8 = this.f1009u;
        if (b8 != null) {
            b8.i.f1266o.add(this.f1006r);
        }
        B b9 = this.f1009u;
        if (b9 == null || abstractComponentCallbacksC0051x != null) {
            return;
        }
        AbstractActivityC0141i abstractActivityC0141i2 = b9.i;
        J j2 = this.f1007s;
        C0011l c0011l = abstractActivityC0141i2.f1257c;
        ((CopyOnWriteArrayList) c0011l.f350c).add(j2);
        ((Runnable) c0011l.f349b).run();
    }

    public final void c(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (H(2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC0051x);
        }
        if (abstractComponentCallbacksC0051x.f1150A) {
            abstractComponentCallbacksC0051x.f1150A = false;
            if (abstractComponentCallbacksC0051x.f1177k) {
                return;
            }
            this.f994c.a(abstractComponentCallbacksC0051x);
            if (H(2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC0051x);
            }
            if (I(abstractComponentCallbacksC0051x)) {
                this.f983E = true;
            }
        }
    }

    public final void c0() {
        for (Y y2 : this.f994c.f()) {
            AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = y2.f1040c;
            if (abstractComponentCallbacksC0051x.G) {
                if (this.f993b) {
                    this.f986I = true;
                } else {
                    abstractComponentCallbacksC0051x.G = false;
                    y2.k();
                }
            }
        }
    }

    public final void d() {
        this.f993b = false;
        this.f988K.clear();
        this.f987J.clear();
    }

    public final void d0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new b0());
        B b2 = this.f1009u;
        if (b2 == null) {
            try {
                u("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            b2.i.dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    public final HashSet e() {
        C0039k c0039k;
        HashSet hashSet = new HashSet();
        Iterator it = this.f994c.f().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((Y) it.next()).f1040c.f1154E;
            if (viewGroup != null) {
                q1.d.e(F(), "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0039k) {
                    c0039k = (C0039k) tag;
                } else {
                    c0039k = new C0039k(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0039k);
                }
                hashSet.add(c0039k);
            }
        }
        return hashSet;
    }

    public final void e0() {
        synchronized (this.f992a) {
            try {
                if (!this.f992a.isEmpty()) {
                    this.h.a(true);
                    return;
                }
                I i = this.h;
                ArrayList arrayList = this.d;
                i.a((arrayList != null ? arrayList.size() : 0) > 0 && L(this.f1011w));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Y f(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        String str = abstractComponentCallbacksC0051x.f1173e;
        U.v vVar = this.f994c;
        Y y2 = (Y) ((HashMap) vVar.f779b).get(str);
        if (y2 != null) {
            return y2;
        }
        Y y3 = new Y(this.f1001m, vVar, abstractComponentCallbacksC0051x);
        y3.m(this.f1009u.f947f.getClassLoader());
        y3.f1041e = this.f1008t;
        return y3;
    }

    public final void g(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (H(2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC0051x);
        }
        if (abstractComponentCallbacksC0051x.f1150A) {
            return;
        }
        abstractComponentCallbacksC0051x.f1150A = true;
        if (abstractComponentCallbacksC0051x.f1177k) {
            if (H(2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC0051x);
            }
            U.v vVar = this.f994c;
            synchronized (((ArrayList) vVar.f778a)) {
                ((ArrayList) vVar.f778a).remove(abstractComponentCallbacksC0051x);
            }
            abstractComponentCallbacksC0051x.f1177k = false;
            if (I(abstractComponentCallbacksC0051x)) {
                this.f983E = true;
            }
            a0(abstractComponentCallbacksC0051x);
        }
    }

    public final void h(boolean z2) {
        if (z2 && this.f1009u != null) {
            d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null) {
                abstractComponentCallbacksC0051x.f1153D = true;
                if (z2) {
                    abstractComponentCallbacksC0051x.f1187u.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.f1008t >= 1) {
            for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
                if (abstractComponentCallbacksC0051x != null) {
                    if (!abstractComponentCallbacksC0051x.f1192z ? abstractComponentCallbacksC0051x.f1187u.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.f1008t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null && K(abstractComponentCallbacksC0051x)) {
                if (!abstractComponentCallbacksC0051x.f1192z ? abstractComponentCallbacksC0051x.f1187u.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC0051x);
                    z2 = true;
                }
            }
        }
        if (this.f995e != null) {
            for (int i = 0; i < this.f995e.size(); i++) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = (AbstractComponentCallbacksC0051x) this.f995e.get(i);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC0051x2)) {
                    abstractComponentCallbacksC0051x2.getClass();
                }
            }
        }
        this.f995e = arrayList;
        return z2;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.f985H = true;
        y(true);
        v();
        B b2 = this.f1009u;
        U.v vVar = this.f994c;
        if (b2 != null) {
            zIsChangingConfigurations = ((V) vVar.d).f1025f;
        } else {
            AbstractActivityC0141i abstractActivityC0141i = b2.f947f;
            if (abstractActivityC0141i != null) {
                zIsChangingConfigurations = true ^ abstractActivityC0141i.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f998j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0031c) it.next()).f1082a.iterator();
                while (it2.hasNext()) {
                    ((V) vVar.d).d((String) it2.next(), false);
                }
            }
        }
        t(-1);
        B b3 = this.f1009u;
        if (b3 != null) {
            AbstractActivityC0141i abstractActivityC0141i2 = b3.i;
            abstractActivityC0141i2.f1263l.remove(this.f1004p);
        }
        B b4 = this.f1009u;
        if (b4 != null) {
            AbstractActivityC0141i abstractActivityC0141i3 = b4.i;
            abstractActivityC0141i3.f1262k.remove(this.f1003o);
        }
        B b5 = this.f1009u;
        if (b5 != null) {
            AbstractActivityC0141i abstractActivityC0141i4 = b5.i;
            abstractActivityC0141i4.f1265n.remove(this.f1005q);
        }
        B b6 = this.f1009u;
        if (b6 != null) {
            AbstractActivityC0141i abstractActivityC0141i5 = b6.i;
            abstractActivityC0141i5.f1266o.remove(this.f1006r);
        }
        B b7 = this.f1009u;
        if (b7 != null && this.f1011w == null) {
            AbstractActivityC0141i abstractActivityC0141i6 = b7.i;
            J j2 = this.f1007s;
            C0011l c0011l = abstractActivityC0141i6.f1257c;
            ((CopyOnWriteArrayList) c0011l.f350c).remove(j2);
            if (((HashMap) c0011l.d).remove(j2) != null) {
                throw new ClassCastException();
            }
            ((Runnable) c0011l.f349b).run();
        }
        this.f1009u = null;
        this.f1010v = null;
        this.f1011w = null;
        if (this.f997g != null) {
            Iterator it3 = this.h.f963b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC0056c) it3.next()).cancel();
            }
            this.f997g = null;
        }
        C0101e c0101e = this.f979A;
        if (c0101e != null) {
            c0101e.b();
            this.f980B.b();
            this.f981C.b();
        }
    }

    public final void l(boolean z2) {
        if (z2 && this.f1009u != null) {
            d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null) {
                abstractComponentCallbacksC0051x.f1153D = true;
                if (z2) {
                    abstractComponentCallbacksC0051x.f1187u.l(true);
                }
            }
        }
    }

    public final void m(boolean z2) {
        if (z2 && this.f1009u != null) {
            d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null && z2) {
                abstractComponentCallbacksC0051x.f1187u.m(true);
            }
        }
    }

    public final void n() {
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.g()) {
            if (abstractComponentCallbacksC0051x != null) {
                abstractComponentCallbacksC0051x.o();
                abstractComponentCallbacksC0051x.f1187u.n();
            }
        }
    }

    public final boolean o() {
        if (this.f1008t >= 1) {
            for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
                if (abstractComponentCallbacksC0051x != null) {
                    if (!abstractComponentCallbacksC0051x.f1192z ? abstractComponentCallbacksC0051x.f1187u.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f1008t < 1) {
            return;
        }
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null && !abstractComponentCallbacksC0051x.f1192z) {
                abstractComponentCallbacksC0051x.f1187u.p();
            }
        }
    }

    public final void q(AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        if (abstractComponentCallbacksC0051x != null) {
            if (abstractComponentCallbacksC0051x.equals(this.f994c.c(abstractComponentCallbacksC0051x.f1173e))) {
                abstractComponentCallbacksC0051x.f1185s.getClass();
                boolean zL = L(abstractComponentCallbacksC0051x);
                Boolean bool = abstractComponentCallbacksC0051x.f1176j;
                if (bool == null || bool.booleanValue() != zL) {
                    abstractComponentCallbacksC0051x.f1176j = Boolean.valueOf(zL);
                    S s2 = abstractComponentCallbacksC0051x.f1187u;
                    s2.e0();
                    s2.q(s2.f1012x);
                }
            }
        }
    }

    public final void r(boolean z2) {
        if (z2 && this.f1009u != null) {
            d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null && z2) {
                abstractComponentCallbacksC0051x.f1187u.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.f1008t < 1) {
            return false;
        }
        boolean z2 = false;
        for (AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x : this.f994c.h()) {
            if (abstractComponentCallbacksC0051x != null && K(abstractComponentCallbacksC0051x)) {
                if (!abstractComponentCallbacksC0051x.f1192z ? abstractComponentCallbacksC0051x.f1187u.s() : false) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void t(int i) {
        try {
            this.f993b = true;
            for (Y y2 : ((HashMap) this.f994c.f779b).values()) {
                if (y2 != null) {
                    y2.f1041e = i;
                }
            }
            N(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0039k) it.next()).e();
            }
            this.f993b = false;
            y(true);
        } catch (Throwable th) {
            this.f993b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1011w;
        if (abstractComponentCallbacksC0051x != null) {
            sb.append(abstractComponentCallbacksC0051x.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1011w)));
            sb.append("}");
        } else {
            B b2 = this.f1009u;
            if (b2 != null) {
                sb.append(b2.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1009u)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strC = D.f.c(str, "    ");
        U.v vVar = this.f994c;
        vVar.getClass();
        String str3 = str + "    ";
        HashMap map = (HashMap) vVar.f779b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (Y y2 : map.values()) {
                printWriter.print(str);
                if (y2 != null) {
                    AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = y2.f1040c;
                    printWriter.println(abstractComponentCallbacksC0051x);
                    abstractComponentCallbacksC0051x.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0051x.f1189w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0051x.f1190x));
                    printWriter.print(" mTag=");
                    printWriter.println(abstractComponentCallbacksC0051x.f1191y);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1170a);
                    printWriter.print(" mWho=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1173e);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(abstractComponentCallbacksC0051x.f1184r);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1177k);
                    printWriter.print(" mRemoving=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1178l);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1180n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(abstractComponentCallbacksC0051x.f1181o);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1192z);
                    printWriter.print(" mDetached=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1150A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1152C);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(abstractComponentCallbacksC0051x.f1151B);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(abstractComponentCallbacksC0051x.f1156H);
                    if (abstractComponentCallbacksC0051x.f1185s != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1185s);
                    }
                    if (abstractComponentCallbacksC0051x.f1186t != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1186t);
                    }
                    if (abstractComponentCallbacksC0051x.f1188v != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1188v);
                    }
                    if (abstractComponentCallbacksC0051x.f1174f != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1174f);
                    }
                    if (abstractComponentCallbacksC0051x.f1171b != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1171b);
                    }
                    if (abstractComponentCallbacksC0051x.f1172c != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1172c);
                    }
                    if (abstractComponentCallbacksC0051x.d != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(abstractComponentCallbacksC0051x.d);
                    }
                    Object objC = abstractComponentCallbacksC0051x.f1175g;
                    if (objC == null) {
                        S s2 = abstractComponentCallbacksC0051x.f1185s;
                        objC = (s2 == null || (str2 = abstractComponentCallbacksC0051x.h) == null) ? null : s2.f994c.c(str2);
                    }
                    if (objC != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(objC);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(abstractComponentCallbacksC0051x.i);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    C0048u c0048u = abstractComponentCallbacksC0051x.f1157I;
                    printWriter.println(c0048u == null ? false : c0048u.f1141a);
                    C0048u c0048u2 = abstractComponentCallbacksC0051x.f1157I;
                    if ((c0048u2 == null ? 0 : c0048u2.f1142b) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        C0048u c0048u3 = abstractComponentCallbacksC0051x.f1157I;
                        printWriter.println(c0048u3 == null ? 0 : c0048u3.f1142b);
                    }
                    C0048u c0048u4 = abstractComponentCallbacksC0051x.f1157I;
                    if ((c0048u4 == null ? 0 : c0048u4.f1143c) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        C0048u c0048u5 = abstractComponentCallbacksC0051x.f1157I;
                        printWriter.println(c0048u5 == null ? 0 : c0048u5.f1143c);
                    }
                    C0048u c0048u6 = abstractComponentCallbacksC0051x.f1157I;
                    if ((c0048u6 == null ? 0 : c0048u6.d) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        C0048u c0048u7 = abstractComponentCallbacksC0051x.f1157I;
                        printWriter.println(c0048u7 == null ? 0 : c0048u7.d);
                    }
                    C0048u c0048u8 = abstractComponentCallbacksC0051x.f1157I;
                    if ((c0048u8 == null ? 0 : c0048u8.f1144e) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        C0048u c0048u9 = abstractComponentCallbacksC0051x.f1157I;
                        printWriter.println(c0048u9 == null ? 0 : c0048u9.f1144e);
                    }
                    if (abstractComponentCallbacksC0051x.f1154E != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1154E);
                    }
                    if (abstractComponentCallbacksC0051x.f1155F != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(abstractComponentCallbacksC0051x.f1155F);
                    }
                    if (abstractComponentCallbacksC0051x.h() != null) {
                        androidx.lifecycle.V vC = abstractComponentCallbacksC0051x.c();
                        U u2 = C0111a.f2177c;
                        q1.d.e(vC, "store");
                        C0105a c0105a = C0105a.f1728b;
                        q1.d.e(c0105a, "defaultCreationExtras");
                        U.v vVar2 = new U.v(vC, u2, c0105a);
                        q1.b bVarA = q1.i.a(C0111a.class);
                        String strS = U.t.s(bVarA);
                        if (strS == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        o.k kVar = ((C0111a) vVar2.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS))).f2178b;
                        if (kVar.e() > 0) {
                            printWriter.print(str3);
                            printWriter.println("Loaders:");
                            if (kVar.e() > 0) {
                                if (kVar.f(0) != null) {
                                    throw new ClassCastException();
                                }
                                printWriter.print(str3);
                                printWriter.print("  #");
                                printWriter.print(kVar.c(0));
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + abstractComponentCallbacksC0051x.f1187u + ":");
                    abstractComponentCallbacksC0051x.f1187u.u(D.f.c(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) vVar.f778a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = (AbstractComponentCallbacksC0051x) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0051x2.toString());
            }
        }
        ArrayList arrayList2 = this.f995e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x3 = (AbstractComponentCallbacksC0051x) this.f995e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0051x3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                C0029a c0029a = (C0029a) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c0029a.toString());
                c0029a.f(strC, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f992a) {
            try {
                int size4 = this.f992a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (O) this.f992a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1009u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1010v);
        if (this.f1011w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1011w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1008t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f984F);
        printWriter.print(" mStopped=");
        printWriter.print(this.G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f985H);
        if (this.f983E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f983E);
        }
    }

    public final void v() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0039k) it.next()).e();
        }
    }

    public final void w(O o2, boolean z2) {
        if (!z2) {
            if (this.f1009u == null) {
                if (!this.f985H) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (M()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f992a) {
            try {
                if (this.f1009u == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f992a.add(o2);
                    W();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z2) {
        if (this.f993b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1009u == null) {
            if (!this.f985H) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1009u.f948g.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && M()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f987J == null) {
            this.f987J = new ArrayList();
            this.f988K = new ArrayList();
        }
    }

    public final boolean y(boolean z2) {
        boolean zA;
        x(z2);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.f987J;
            ArrayList arrayList2 = this.f988K;
            synchronized (this.f992a) {
                if (this.f992a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f992a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= ((O) this.f992a.get(i)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!zA) {
                break;
            }
            z3 = true;
            this.f993b = true;
            try {
                T(this.f987J, this.f988K);
            } finally {
                d();
            }
        }
        e0();
        if (this.f986I) {
            this.f986I = false;
            c0();
        }
        ((HashMap) this.f994c.f779b).values().removeAll(Collections.singleton(null));
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:512:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0233 A[PHI: r13
  0x0233: PHI (r13v31 int) = (r13v30 int), (r13v32 int) binds: [B:553:0x0223, B:558:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:714:0x061a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(java.util.ArrayList r25, java.util.ArrayList r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.S.z(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }
}
