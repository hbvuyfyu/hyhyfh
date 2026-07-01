package a;

import Y.G;
import Y.S;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C0093v;
import androidx.lifecycle.InterfaceC0091t;
import androidx.lifecycle.L;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.navigation.fragment.NavHostFragment;
import com.xver.app.R;
import f0.C0129j;
import f0.y;
import f0.z;
import g.AbstractActivityC0141i;
import h0.C0149d;
import h0.C0150e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import l.AbstractC0266z;
import o0.C0299a;
import o0.InterfaceC0302d;

/* JADX INFO: renamed from: a.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0057d implements p1.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1242b;

    public /* synthetic */ C0057d(int i, Object obj) {
        this.f1241a = i;
        this.f1242b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p1.a
    public final Object a() throws Throwable {
        Throwable th;
        int i;
        Bundle bundle;
        C0093v c0093vD;
        switch (this.f1241a) {
            case 0:
                ((AbstractActivityC0141i) this.f1242b).reportFullyDrawn();
                return null;
            case 1:
                return L.e((W) this.f1242b);
            case 2:
                NavHostFragment navHostFragment = (NavHostFragment) this.f1242b;
                Context contextH = navHostFragment.h();
                if (contextH == null) {
                    throw new IllegalStateException("NavController cannot be created before the fragment is attached");
                }
                y yVar = new y(contextH);
                i0.j jVar = yVar.f2353b;
                jVar.getClass();
                if (!navHostFragment.equals(jVar.f2633m)) {
                    InterfaceC0091t interfaceC0091t = jVar.f2633m;
                    C0150e c0150e = jVar.f2637q;
                    if (interfaceC0091t != null && (c0093vD = interfaceC0091t.d()) != null) {
                        c0093vD.f(c0150e);
                    }
                    jVar.f2633m = navHostFragment;
                    navHostFragment.f1162N.a(c0150e);
                }
                V vC = navHostFragment.c();
                if (!q1.d.a(jVar.f2634n, U.t.y(vC))) {
                    if (!jVar.f2628f.isEmpty()) {
                        throw new IllegalStateException("ViewModelStore should be set before setGraph call");
                    }
                    jVar.f2634n = U.t.y(vC);
                }
                Context contextH2 = navHostFragment.H();
                S sG = navHostFragment.g();
                q1.d.d(sG, "getChildFragmentManager(...)");
                C0149d c0149d = new C0149d(contextH2, sG);
                f0.L l2 = jVar.f2638r;
                l2.a(c0149d);
                Context contextH3 = navHostFragment.H();
                S sG2 = navHostFragment.g();
                q1.d.d(sG2, "getChildFragmentManager(...)");
                int i2 = navHostFragment.f1189w;
                if (i2 == 0 || i2 == -1) {
                    i2 = R.id.nav_host_fragment_container;
                }
                l2.a(new h0.j(contextH3, sG2, i2));
                Bundle bundleB = ((C.j) navHostFragment.f1166R.f49c).b("android-support-nav:fragment:navControllerState");
                Throwable th2 = null;
                if (bundleB != null) {
                    bundleB.setClassLoader(contextH.getClassLoader());
                    if (bundleB.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundleB.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            AbstractC0266z.p("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    jVar.d = bundle;
                    jVar.f2627e = bundleB.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) AbstractC0266z.m(bundleB, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
                    LinkedHashMap linkedHashMap = jVar.f2632l;
                    linkedHashMap.clear();
                    if (bundleB.containsKey("android-support-nav:controller:backStackDestIds") && bundleB.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundleB.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            AbstractC0266z.p("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundleB.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            AbstractC0266z.p("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            Throwable th3 = th2;
                            jVar.f2631k.put(Integer.valueOf(intArray[i3]), !q1.d.a(stringArrayList.get(i4), "") ? (String) stringArrayList.get(i4) : th3);
                            i3++;
                            th2 = th3;
                            i4 = i5;
                        }
                    }
                    th = th2;
                    if (bundleB.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundleB.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            AbstractC0266z.p("android-support-nav:controller:backStackStates");
                            throw th;
                        }
                        for (String str : stringArrayList2) {
                            String str2 = "android-support-nav:controller:backStackStates:" + str;
                            q1.d.e(str2, "key");
                            if (bundleB.containsKey(str2)) {
                                ArrayList arrayListM = AbstractC0266z.m(bundleB, "android-support-nav:controller:backStackStates:" + str);
                                j1.h hVar = new j1.h(arrayListM.size());
                                Iterator it = arrayListM.iterator();
                                while (it.hasNext()) {
                                    hVar.addLast(new C0129j((Bundle) it.next()));
                                }
                                linkedHashMap.put(str, hVar);
                            }
                        }
                    }
                    i = 0;
                    boolean z2 = bundleB.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z2 || !bundleB.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z2) : th;
                    yVar.f2355e = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
                } else {
                    th = null;
                    i = 0;
                }
                ((C.j) navHostFragment.f1166R.f49c).I("android-support-nav:fragment:navControllerState", new G(2, yVar));
                Bundle bundleB2 = ((C.j) navHostFragment.f1166R.f49c).b("android-support-nav:fragment:graphId");
                if (bundleB2 != null) {
                    navHostFragment.f1601Y = bundleB2.getInt("android-support-nav:fragment:graphId");
                }
                ((C.j) navHostFragment.f1166R.f49c).I("android-support-nav:fragment:graphId", new G(3, navHostFragment));
                int i6 = navHostFragment.f1601Y;
                i1.f fVar = yVar.h;
                if (i6 != 0) {
                    jVar.p(((z) fVar.getValue()).b(i6), th);
                } else {
                    Throwable th4 = th;
                    Bundle bundle2 = navHostFragment.f1174f;
                    int i7 = bundle2 != null ? bundle2.getInt("android-support-nav:fragment:graphId") : i;
                    Bundle bundle3 = bundle2 != null ? bundle2.getBundle("android-support-nav:fragment:startDestinationArgs") : th4;
                    if (i7 != 0) {
                        jVar.p(((z) fVar.getValue()).b(i7), bundle3);
                    }
                }
                return yVar;
            case 3:
                String str3 = (String) this.f1242b;
                q1.d.e(str3, "uriPattern");
                return new f0.t(str3, null, null);
            default:
                InterfaceC0302d interfaceC0302d = (InterfaceC0302d) this.f1242b;
                interfaceC0302d.d().a(new C0299a(0, interfaceC0302d));
                return i1.g.f2667c;
        }
    }
}
