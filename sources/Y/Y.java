package Y;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0093v;
import androidx.lifecycle.EnumC0086n;
import androidx.lifecycle.EnumC0087o;
import c0.C0105a;
import com.xver.app.R;
import e0.C0111a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import o0.C0299a;
import r.AbstractC0314e;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.j f1038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.v f1039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractComponentCallbacksC0051x f1040c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1041e = -1;

    public Y(C.j jVar, U.v vVar, AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        this.f1038a = jVar;
        this.f1039b = vVar;
        this.f1040c = abstractComponentCallbacksC0051x;
    }

    public final void a() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC0051x);
        }
        Bundle bundle = abstractComponentCallbacksC0051x.f1171b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC0051x.f1187u.O();
        abstractComponentCallbacksC0051x.f1170a = 3;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.q();
        if (!abstractComponentCallbacksC0051x.f1153D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onActivityCreated()");
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC0051x);
        }
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            Bundle bundle2 = abstractComponentCallbacksC0051x.f1171b;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC0051x.f1172c;
            if (sparseArray != null) {
                abstractComponentCallbacksC0051x.f1155F.restoreHierarchyState(sparseArray);
                abstractComponentCallbacksC0051x.f1172c = null;
            }
            abstractComponentCallbacksC0051x.f1153D = false;
            abstractComponentCallbacksC0051x.D(bundle3);
            if (!abstractComponentCallbacksC0051x.f1153D) {
                throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onViewStateRestored()");
            }
            if (abstractComponentCallbacksC0051x.f1155F != null) {
                abstractComponentCallbacksC0051x.f1163O.e(EnumC0086n.ON_CREATE);
            }
        }
        abstractComponentCallbacksC0051x.f1171b = null;
        S s2 = abstractComponentCallbacksC0051x.f1187u;
        s2.f984F = false;
        s2.G = false;
        s2.f990M.f1026g = false;
        s2.t(4);
        this.f1038a.c(false);
    }

    public final void b() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x;
        View view;
        View view2;
        int iIndexOfChild = -1;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = this.f1040c;
        View view3 = abstractComponentCallbacksC0051x2.f1154E;
        while (true) {
            abstractComponentCallbacksC0051x = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x3 = tag instanceof AbstractComponentCallbacksC0051x ? (AbstractComponentCallbacksC0051x) tag : null;
            if (abstractComponentCallbacksC0051x3 != null) {
                abstractComponentCallbacksC0051x = abstractComponentCallbacksC0051x3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x4 = abstractComponentCallbacksC0051x2.f1188v;
        if (abstractComponentCallbacksC0051x != null && !abstractComponentCallbacksC0051x.equals(abstractComponentCallbacksC0051x4)) {
            int i = abstractComponentCallbacksC0051x2.f1190x;
            Z.c cVar = Z.d.f1205a;
            Z.d.b(new Z.a(abstractComponentCallbacksC0051x2, "Attempting to nest fragment " + abstractComponentCallbacksC0051x2 + " within the view of parent fragment " + abstractComponentCallbacksC0051x + " via container with ID " + i + " without using parent's childFragmentManager"));
            Z.d.a(abstractComponentCallbacksC0051x2).getClass();
        }
        U.v vVar = this.f1039b;
        vVar.getClass();
        ViewGroup viewGroup = abstractComponentCallbacksC0051x2.f1154E;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) vVar.f778a;
            int iIndexOf = arrayList.indexOf(abstractComponentCallbacksC0051x2);
            int i2 = iIndexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x5 = (AbstractComponentCallbacksC0051x) arrayList.get(iIndexOf);
                        if (abstractComponentCallbacksC0051x5.f1154E == viewGroup && (view = abstractComponentCallbacksC0051x5.f1155F) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x6 = (AbstractComponentCallbacksC0051x) arrayList.get(i2);
                    if (abstractComponentCallbacksC0051x6.f1154E == viewGroup && (view2 = abstractComponentCallbacksC0051x6.f1155F) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        abstractComponentCallbacksC0051x2.f1154E.addView(abstractComponentCallbacksC0051x2.f1155F, iIndexOfChild);
    }

    public final void c() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC0051x);
        }
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = abstractComponentCallbacksC0051x.f1175g;
        Y y2 = null;
        U.v vVar = this.f1039b;
        if (abstractComponentCallbacksC0051x2 != null) {
            Y y3 = (Y) ((HashMap) vVar.f779b).get(abstractComponentCallbacksC0051x2.f1173e);
            if (y3 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0051x + " declared target fragment " + abstractComponentCallbacksC0051x.f1175g + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC0051x.h = abstractComponentCallbacksC0051x.f1175g.f1173e;
            abstractComponentCallbacksC0051x.f1175g = null;
            y2 = y3;
        } else {
            String str = abstractComponentCallbacksC0051x.h;
            if (str != null && (y2 = (Y) ((HashMap) vVar.f779b).get(str)) == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0051x + " declared target fragment " + abstractComponentCallbacksC0051x.h + " that does not belong to this FragmentManager!");
            }
        }
        if (y2 != null) {
            y2.k();
        }
        S s2 = abstractComponentCallbacksC0051x.f1185s;
        abstractComponentCallbacksC0051x.f1186t = s2.f1009u;
        abstractComponentCallbacksC0051x.f1188v = s2.f1011w;
        C.j jVar = this.f1038a;
        jVar.j(false);
        ArrayList arrayList = abstractComponentCallbacksC0051x.f1168T;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0050w) it.next()).a();
        }
        arrayList.clear();
        abstractComponentCallbacksC0051x.f1187u.b(abstractComponentCallbacksC0051x.f1186t, abstractComponentCallbacksC0051x.e(), abstractComponentCallbacksC0051x);
        abstractComponentCallbacksC0051x.f1170a = 0;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.s(abstractComponentCallbacksC0051x.f1186t.f947f);
        if (!abstractComponentCallbacksC0051x.f1153D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onAttach()");
        }
        S s3 = abstractComponentCallbacksC0051x.f1185s;
        Iterator it2 = s3.f1002n.iterator();
        while (it2.hasNext()) {
            ((W) it2.next()).a(s3, abstractComponentCallbacksC0051x);
        }
        S s4 = abstractComponentCallbacksC0051x.f1187u;
        s4.f984F = false;
        s4.G = false;
        s4.f990M.f1026g = false;
        s4.t(0);
        jVar.d(false);
    }

    public final int d() {
        Object next;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (abstractComponentCallbacksC0051x.f1185s == null) {
            return abstractComponentCallbacksC0051x.f1170a;
        }
        int iMin = this.f1041e;
        int iOrdinal = abstractComponentCallbacksC0051x.f1161M.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0051x.f1180n) {
            if (abstractComponentCallbacksC0051x.f1181o) {
                iMin = Math.max(this.f1041e, 2);
                View view = abstractComponentCallbacksC0051x.f1155F;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1041e < 4 ? Math.min(iMin, abstractComponentCallbacksC0051x.f1170a) : Math.min(iMin, 1);
            }
        }
        if (!abstractComponentCallbacksC0051x.f1177k) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0051x.f1154E;
        if (viewGroup != null) {
            C0039k c0039kF = C0039k.f(viewGroup, abstractComponentCallbacksC0051x.k());
            c0039kF.getClass();
            d0 d0VarD = c0039kF.d(abstractComponentCallbacksC0051x);
            int i = d0VarD != null ? d0VarD.f1090b : 0;
            Iterator it = c0039kF.f1112c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d0 d0Var = (d0) next;
                if (q1.d.a(d0Var.f1091c, abstractComponentCallbacksC0051x) && !d0Var.f1093f) {
                    break;
                }
            }
            d0 d0Var2 = (d0) next;
            i = d0Var2 != null ? d0Var2.f1090b : 0;
            int i2 = i == 0 ? -1 : e0.f1098a[AbstractC0314e.a(i)];
            if (i2 != -1 && i2 != 1) {
                i = i;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (abstractComponentCallbacksC0051x.f1178l) {
            iMin = abstractComponentCallbacksC0051x.p() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0051x.G && abstractComponentCallbacksC0051x.f1170a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + abstractComponentCallbacksC0051x);
        }
        return iMin;
    }

    public final void e() {
        Bundle bundle;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC0051x);
        }
        Bundle bundle2 = abstractComponentCallbacksC0051x.f1171b;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (abstractComponentCallbacksC0051x.f1159K) {
            abstractComponentCallbacksC0051x.f1170a = 1;
            Bundle bundle4 = abstractComponentCallbacksC0051x.f1171b;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            abstractComponentCallbacksC0051x.f1187u.U(bundle);
            S s2 = abstractComponentCallbacksC0051x.f1187u;
            s2.f984F = false;
            s2.G = false;
            s2.f990M.f1026g = false;
            s2.t(1);
            return;
        }
        C.j jVar = this.f1038a;
        jVar.k(false);
        abstractComponentCallbacksC0051x.f1187u.O();
        abstractComponentCallbacksC0051x.f1170a = 1;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.f1162N.a(new C0299a(1, abstractComponentCallbacksC0051x));
        abstractComponentCallbacksC0051x.t(bundle3);
        abstractComponentCallbacksC0051x.f1159K = true;
        if (abstractComponentCallbacksC0051x.f1153D) {
            abstractComponentCallbacksC0051x.f1162N.d(EnumC0086n.ON_CREATE);
            jVar.e(false);
        } else {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (abstractComponentCallbacksC0051x.f1180n) {
            return;
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0051x);
        }
        Bundle bundle = abstractComponentCallbacksC0051x.f1171b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterX = abstractComponentCallbacksC0051x.x(bundle2);
        ViewGroup viewGroup2 = abstractComponentCallbacksC0051x.f1154E;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = abstractComponentCallbacksC0051x.f1190x;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC0051x + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC0051x.f1185s.f1010v.P(i);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC0051x.f1182p) {
                        try {
                            resourceName = abstractComponentCallbacksC0051x.H().getResources().getResourceName(abstractComponentCallbacksC0051x.f1190x);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC0051x.f1190x) + " (" + resourceName + ") for fragment " + abstractComponentCallbacksC0051x);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    Z.c cVar = Z.d.f1205a;
                    Z.d.b(new Z.a(abstractComponentCallbacksC0051x, "Attempting to add fragment " + abstractComponentCallbacksC0051x + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    Z.d.a(abstractComponentCallbacksC0051x).getClass();
                }
            }
        }
        abstractComponentCallbacksC0051x.f1154E = viewGroup;
        abstractComponentCallbacksC0051x.E(layoutInflaterX, viewGroup, bundle2);
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            if (S.H(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + abstractComponentCallbacksC0051x);
            }
            abstractComponentCallbacksC0051x.f1155F.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC0051x.f1155F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0051x);
            if (viewGroup != null) {
                b();
            }
            if (abstractComponentCallbacksC0051x.f1192z) {
                abstractComponentCallbacksC0051x.f1155F.setVisibility(8);
            }
            View view = abstractComponentCallbacksC0051x.f1155F;
            WeakHashMap weakHashMap = L.S.f299a;
            if (view.isAttachedToWindow()) {
                L.E.c(abstractComponentCallbacksC0051x.f1155F);
            } else {
                View view2 = abstractComponentCallbacksC0051x.f1155F;
                view2.addOnAttachStateChangeListener(new W0.n(1, view2));
            }
            Bundle bundle3 = abstractComponentCallbacksC0051x.f1171b;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            abstractComponentCallbacksC0051x.C(abstractComponentCallbacksC0051x.f1155F);
            abstractComponentCallbacksC0051x.f1187u.t(2);
            this.f1038a.p(false);
            int visibility = abstractComponentCallbacksC0051x.f1155F.getVisibility();
            abstractComponentCallbacksC0051x.f().f1147j = abstractComponentCallbacksC0051x.f1155F.getAlpha();
            if (abstractComponentCallbacksC0051x.f1154E != null && visibility == 0) {
                View viewFindFocus = abstractComponentCallbacksC0051x.f1155F.findFocus();
                if (viewFindFocus != null) {
                    abstractComponentCallbacksC0051x.f().f1148k = viewFindFocus;
                    if (S.H(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + abstractComponentCallbacksC0051x);
                    }
                }
                abstractComponentCallbacksC0051x.f1155F.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC0051x.f1170a = 2;
    }

    public final void g() {
        boolean z2;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051xC;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC0051x);
        }
        boolean z3 = abstractComponentCallbacksC0051x.f1178l && !abstractComponentCallbacksC0051x.p();
        U.v vVar = this.f1039b;
        if (z3 && !abstractComponentCallbacksC0051x.f1179m) {
            vVar.n(null, abstractComponentCallbacksC0051x.f1173e);
        }
        if (!z3) {
            V v2 = (V) vVar.d;
            if (!((v2.f1022b.containsKey(abstractComponentCallbacksC0051x.f1173e) && v2.f1024e) ? v2.f1025f : true)) {
                String str = abstractComponentCallbacksC0051x.h;
                if (str != null && (abstractComponentCallbacksC0051xC = vVar.c(str)) != null && abstractComponentCallbacksC0051xC.f1151B) {
                    abstractComponentCallbacksC0051x.f1175g = abstractComponentCallbacksC0051xC;
                }
                abstractComponentCallbacksC0051x.f1170a = 0;
                return;
            }
        }
        B b2 = abstractComponentCallbacksC0051x.f1186t;
        if (b2 != null) {
            z2 = ((V) vVar.d).f1025f;
        } else {
            z2 = b2.f947f != null ? !r6.isChangingConfigurations() : true;
        }
        if ((z3 && !abstractComponentCallbacksC0051x.f1179m) || z2) {
            ((V) vVar.d).c(abstractComponentCallbacksC0051x, false);
        }
        abstractComponentCallbacksC0051x.f1187u.k();
        abstractComponentCallbacksC0051x.f1162N.d(EnumC0086n.ON_DESTROY);
        abstractComponentCallbacksC0051x.f1170a = 0;
        abstractComponentCallbacksC0051x.f1159K = false;
        abstractComponentCallbacksC0051x.f1153D = true;
        this.f1038a.f(false);
        for (Y y2 : vVar.f()) {
            if (y2 != null) {
                String str2 = abstractComponentCallbacksC0051x.f1173e;
                AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = y2.f1040c;
                if (str2.equals(abstractComponentCallbacksC0051x2.h)) {
                    abstractComponentCallbacksC0051x2.f1175g = abstractComponentCallbacksC0051x;
                    abstractComponentCallbacksC0051x2.h = null;
                }
            }
        }
        String str3 = abstractComponentCallbacksC0051x.h;
        if (str3 != null) {
            abstractComponentCallbacksC0051x.f1175g = vVar.c(str3);
        }
        vVar.k(this);
    }

    public final void h() {
        View view;
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC0051x);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0051x.f1154E;
        if (viewGroup != null && (view = abstractComponentCallbacksC0051x.f1155F) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC0051x.f1187u.t(1);
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            a0 a0Var = abstractComponentCallbacksC0051x.f1163O;
            a0Var.f();
            if (a0Var.d.f1588c.compareTo(EnumC0087o.f1580c) >= 0) {
                abstractComponentCallbacksC0051x.f1163O.e(EnumC0086n.ON_DESTROY);
            }
        }
        abstractComponentCallbacksC0051x.f1170a = 1;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.v();
        if (!abstractComponentCallbacksC0051x.f1153D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onDestroyView()");
        }
        androidx.lifecycle.V vC = abstractComponentCallbacksC0051x.c();
        U u2 = C0111a.f2177c;
        q1.d.e(vC, "store");
        C0105a c0105a = C0105a.f1728b;
        q1.d.e(c0105a, "defaultCreationExtras");
        U.v vVar = new U.v(vC, u2, c0105a);
        q1.b bVarA = q1.i.a(C0111a.class);
        String strS = U.t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        o.k kVar = ((C0111a) vVar.i(bVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strS))).f2178b;
        if (kVar.e() > 0) {
            kVar.f(0).getClass();
            throw new ClassCastException();
        }
        abstractComponentCallbacksC0051x.f1183q = false;
        this.f1038a.q(false);
        abstractComponentCallbacksC0051x.f1154E = null;
        abstractComponentCallbacksC0051x.f1155F = null;
        abstractComponentCallbacksC0051x.f1163O = null;
        abstractComponentCallbacksC0051x.f1164P.e(null);
        abstractComponentCallbacksC0051x.f1181o = false;
    }

    public final void i() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC0051x);
        }
        abstractComponentCallbacksC0051x.f1170a = -1;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.w();
        if (!abstractComponentCallbacksC0051x.f1153D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onDetach()");
        }
        S s2 = abstractComponentCallbacksC0051x.f1187u;
        if (!s2.f985H) {
            s2.k();
            abstractComponentCallbacksC0051x.f1187u = new S();
        }
        this.f1038a.g(false);
        abstractComponentCallbacksC0051x.f1170a = -1;
        abstractComponentCallbacksC0051x.f1186t = null;
        abstractComponentCallbacksC0051x.f1188v = null;
        abstractComponentCallbacksC0051x.f1185s = null;
        if (!abstractComponentCallbacksC0051x.f1178l || abstractComponentCallbacksC0051x.p()) {
            V v2 = (V) this.f1039b.d;
            if (!((v2.f1022b.containsKey(abstractComponentCallbacksC0051x.f1173e) && v2.f1024e) ? v2.f1025f : true)) {
                return;
            }
        }
        if (S.H(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0051x);
        }
        abstractComponentCallbacksC0051x.n();
    }

    public final void j() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (abstractComponentCallbacksC0051x.f1180n && abstractComponentCallbacksC0051x.f1181o && !abstractComponentCallbacksC0051x.f1183q) {
            if (S.H(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0051x);
            }
            Bundle bundle = abstractComponentCallbacksC0051x.f1171b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            abstractComponentCallbacksC0051x.E(abstractComponentCallbacksC0051x.x(bundle2), null, bundle2);
            View view = abstractComponentCallbacksC0051x.f1155F;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC0051x.f1155F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0051x);
                if (abstractComponentCallbacksC0051x.f1192z) {
                    abstractComponentCallbacksC0051x.f1155F.setVisibility(8);
                }
                Bundle bundle3 = abstractComponentCallbacksC0051x.f1171b;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                abstractComponentCallbacksC0051x.C(abstractComponentCallbacksC0051x.f1155F);
                abstractComponentCallbacksC0051x.f1187u.t(2);
                this.f1038a.p(false);
                abstractComponentCallbacksC0051x.f1170a = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0166, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.Y.k():void");
    }

    public final void l() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC0051x);
        }
        abstractComponentCallbacksC0051x.f1187u.t(5);
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            abstractComponentCallbacksC0051x.f1163O.e(EnumC0086n.ON_PAUSE);
        }
        abstractComponentCallbacksC0051x.f1162N.d(EnumC0086n.ON_PAUSE);
        abstractComponentCallbacksC0051x.f1170a = 6;
        abstractComponentCallbacksC0051x.f1153D = true;
        this.f1038a.i(false);
    }

    public final void m(ClassLoader classLoader) {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        Bundle bundle = abstractComponentCallbacksC0051x.f1171b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC0051x.f1171b.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC0051x.f1171b.putBundle("savedInstanceState", new Bundle());
        }
        abstractComponentCallbacksC0051x.f1172c = abstractComponentCallbacksC0051x.f1171b.getSparseParcelableArray("viewState");
        abstractComponentCallbacksC0051x.d = abstractComponentCallbacksC0051x.f1171b.getBundle("viewRegistryState");
        X x2 = (X) abstractComponentCallbacksC0051x.f1171b.getParcelable("state");
        if (x2 != null) {
            abstractComponentCallbacksC0051x.h = x2.f1035l;
            abstractComponentCallbacksC0051x.i = x2.f1036m;
            abstractComponentCallbacksC0051x.f1156H = x2.f1037n;
        }
        if (abstractComponentCallbacksC0051x.f1156H) {
            return;
        }
        abstractComponentCallbacksC0051x.G = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n() {
        /*
            r7 = this;
            r0 = 3
            boolean r0 = Y.S.H(r0)
            java.lang.String r1 = "FragmentManager"
            Y.x r2 = r7.f1040c
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "moveto RESUMED: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L1c:
            Y.u r0 = r2.f1157I
            r3 = 0
            if (r0 != 0) goto L23
            r0 = r3
            goto L25
        L23:
            android.view.View r0 = r0.f1148k
        L25:
            if (r0 == 0) goto L7d
            android.view.View r4 = r2.f1155F
            if (r0 != r4) goto L2c
            goto L36
        L2c:
            android.view.ViewParent r4 = r0.getParent()
        L30:
            if (r4 == 0) goto L7d
            android.view.View r5 = r2.f1155F
            if (r4 != r5) goto L78
        L36:
            boolean r4 = r0.requestFocus()
            r5 = 2
            boolean r5 = Y.S.H(r5)
            if (r5 == 0) goto L7d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "requestFocus: Restoring focused view "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = " "
            r5.append(r0)
            if (r4 == 0) goto L55
            java.lang.String r0 = "succeeded"
            goto L57
        L55:
            java.lang.String r0 = "failed"
        L57:
            r5.append(r0)
            java.lang.String r0 = " on Fragment "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = " resulting in focused view "
            r5.append(r0)
            android.view.View r0 = r2.f1155F
            android.view.View r0 = r0.findFocus()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            android.util.Log.v(r1, r0)
            goto L7d
        L78:
            android.view.ViewParent r4 = r4.getParent()
            goto L30
        L7d:
            Y.u r0 = r2.f()
            r0.f1148k = r3
            Y.S r0 = r2.f1187u
            r0.O()
            Y.S r0 = r2.f1187u
            r1 = 1
            r0.y(r1)
            r0 = 7
            r2.f1170a = r0
            r2.f1153D = r1
            androidx.lifecycle.v r1 = r2.f1162N
            androidx.lifecycle.n r4 = androidx.lifecycle.EnumC0086n.ON_RESUME
            r1.d(r4)
            android.view.View r1 = r2.f1155F
            if (r1 == 0) goto La5
            Y.a0 r1 = r2.f1163O
            androidx.lifecycle.v r1 = r1.d
            r1.d(r4)
        La5:
            Y.S r1 = r2.f1187u
            r4 = 0
            r1.f984F = r4
            r1.G = r4
            Y.V r5 = r1.f990M
            r5.f1026g = r4
            r1.t(r0)
            C.j r0 = r7.f1038a
            r0.l(r4)
            U.v r7 = r7.f1039b
            java.lang.String r0 = r2.f1173e
            r7.n(r3, r0)
            r2.f1171b = r3
            r2.f1172c = r3
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.Y.n():void");
    }

    public final Bundle o() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (abstractComponentCallbacksC0051x.f1170a == -1 && (bundle = abstractComponentCallbacksC0051x.f1171b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new X(abstractComponentCallbacksC0051x));
        if (abstractComponentCallbacksC0051x.f1170a > -1) {
            Bundle bundle3 = new Bundle();
            abstractComponentCallbacksC0051x.z(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f1038a.m(false);
            Bundle bundle4 = new Bundle();
            abstractComponentCallbacksC0051x.f1166R.G(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleV = abstractComponentCallbacksC0051x.f1187u.V();
            if (!bundleV.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleV);
            }
            if (abstractComponentCallbacksC0051x.f1155F != null) {
                p();
            }
            SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC0051x.f1172c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = abstractComponentCallbacksC0051x.d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = abstractComponentCallbacksC0051x.f1174f;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void p() {
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (abstractComponentCallbacksC0051x.f1155F == null) {
            return;
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + abstractComponentCallbacksC0051x + " with view " + abstractComponentCallbacksC0051x.f1155F);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC0051x.f1155F.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC0051x.f1172c = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC0051x.f1163O.f1068e.G(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC0051x.d = bundle;
    }

    public final void q() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC0051x);
        }
        abstractComponentCallbacksC0051x.f1187u.O();
        abstractComponentCallbacksC0051x.f1187u.y(true);
        abstractComponentCallbacksC0051x.f1170a = 5;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.A();
        if (!abstractComponentCallbacksC0051x.f1153D) {
            throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onStart()");
        }
        C0093v c0093v = abstractComponentCallbacksC0051x.f1162N;
        EnumC0086n enumC0086n = EnumC0086n.ON_START;
        c0093v.d(enumC0086n);
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            abstractComponentCallbacksC0051x.f1163O.d.d(enumC0086n);
        }
        S s2 = abstractComponentCallbacksC0051x.f1187u;
        s2.f984F = false;
        s2.G = false;
        s2.f990M.f1026g = false;
        s2.t(5);
        this.f1038a.n(false);
    }

    public final void r() {
        boolean zH = S.H(3);
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x = this.f1040c;
        if (zH) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC0051x);
        }
        S s2 = abstractComponentCallbacksC0051x.f1187u;
        s2.G = true;
        s2.f990M.f1026g = true;
        s2.t(4);
        if (abstractComponentCallbacksC0051x.f1155F != null) {
            abstractComponentCallbacksC0051x.f1163O.e(EnumC0086n.ON_STOP);
        }
        abstractComponentCallbacksC0051x.f1162N.d(EnumC0086n.ON_STOP);
        abstractComponentCallbacksC0051x.f1170a = 4;
        abstractComponentCallbacksC0051x.f1153D = false;
        abstractComponentCallbacksC0051x.B();
        if (abstractComponentCallbacksC0051x.f1153D) {
            this.f1038a.o(false);
            return;
        }
        throw new f0("Fragment " + abstractComponentCallbacksC0051x + " did not call through to super.onStop()");
    }

    public Y(C.j jVar, U.v vVar, ClassLoader classLoader, K k2, Bundle bundle) {
        this.f1038a = jVar;
        this.f1039b = vVar;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051xA = ((X) bundle.getParcelable("state")).a(k2);
        this.f1040c = abstractComponentCallbacksC0051xA;
        abstractComponentCallbacksC0051xA.f1171b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        abstractComponentCallbacksC0051xA.K(bundle2);
        if (S.H(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + abstractComponentCallbacksC0051xA);
        }
    }

    public Y(C.j jVar, U.v vVar, AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x, Bundle bundle) {
        this.f1038a = jVar;
        this.f1039b = vVar;
        this.f1040c = abstractComponentCallbacksC0051x;
        abstractComponentCallbacksC0051x.f1172c = null;
        abstractComponentCallbacksC0051x.d = null;
        abstractComponentCallbacksC0051x.f1184r = 0;
        abstractComponentCallbacksC0051x.f1181o = false;
        abstractComponentCallbacksC0051x.f1177k = false;
        AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x2 = abstractComponentCallbacksC0051x.f1175g;
        abstractComponentCallbacksC0051x.h = abstractComponentCallbacksC0051x2 != null ? abstractComponentCallbacksC0051x2.f1173e : null;
        abstractComponentCallbacksC0051x.f1175g = null;
        abstractComponentCallbacksC0051x.f1171b = bundle;
        abstractComponentCallbacksC0051x.f1174f = bundle.getBundle("arguments");
    }
}
