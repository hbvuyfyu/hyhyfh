package f0;

import a.C0057d;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import g0.AbstractC0145a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import l.AbstractC0266z;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f2345f = 0;

    /* JADX INFO: renamed from: a */
    public final String f2346a;

    /* JADX INFO: renamed from: b */
    public final i0.l f2347b;

    /* JADX INFO: renamed from: c */
    public w f2348c;
    public CharSequence d;

    /* JADX INFO: renamed from: e */
    public final o.k f2349e;

    static {
        new LinkedHashMap();
    }

    public v(K k2) {
        LinkedHashMap linkedHashMap = L.f2277b;
        this.f2346a = U.t.B(k2.getClass());
        this.f2347b = new i0.l(this);
        this.f2349e = new o.k(0);
    }

    public final Bundle a(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2347b.f2652f;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C0127h c0127h = (C0127h) entry.getValue();
            c0127h.getClass();
            q1.d.e(str, "name");
            if (c0127h.f2292c && (obj = c0127h.d) != null) {
                c0127h.f2290a.e(bundleF, str, obj);
            }
        }
        if (bundle != null) {
            bundleF.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                C0127h c0127h2 = (C0127h) entry2.getValue();
                c0127h2.getClass();
                q1.d.e(str2, "name");
                H h = c0127h2.f2290a;
                if (c0127h2.f2291b || !bundleF.containsKey(str2) || !AbstractC0266z.o(bundleF, str2)) {
                    try {
                        h.a(bundleF, str2);
                    } catch (IllegalStateException unused) {
                    }
                }
                StringBuilder sbE = D.f.e("Wrong argument type for '", str2, "' in argument savedState. ");
                sbE.append(h.b());
                sbE.append(" expected.");
                throw new IllegalArgumentException(sbE.toString().toString());
            }
        }
        return bundleF;
    }

    public final C0126g b(int i) {
        o.k kVar = this.f2349e;
        C0126g c0126g = kVar.e() == 0 ? null : (C0126g) kVar.b(i);
        if (c0126g != null) {
            return c0126g;
        }
        w wVar = this.f2348c;
        if (wVar != null) {
            return wVar.b(i);
        }
        return null;
    }

    public final Map c() {
        return j1.w.j0((LinkedHashMap) this.f2347b.f2652f);
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03f8  */
    /* JADX WARN: Type inference failed for: r9v9, types: [i1.b, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f0.u d(L.C0011l r28) {
        /*
            Method dump skipped, instruction units count: 1061
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.d(L.l):f0.u");
    }

    public void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, AbstractC0145a.f2556e);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(2);
        i0.l lVar = this.f2347b;
        if (string == null) {
            lVar.f2648a = 0;
            lVar.f2650c = null;
        } else {
            lVar.getClass();
            if (x1.k.z(string)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strConcat = "android-app://androidx.navigation/".concat(string);
            q1.d.e(strConcat, "uriPattern");
            ArrayList arrayListO = U.t.O((LinkedHashMap) lVar.f2652f, new i0.k(new t(strConcat, null, null), 1));
            if (!arrayListO.isEmpty()) {
                StringBuilder sbE = D.f.e("Cannot set route \"", string, "\" for destination ");
                sbE.append((v) lVar.f2649b);
                sbE.append(". Following required arguments are missing: ");
                sbE.append(arrayListO);
                throw new IllegalArgumentException(sbE.toString().toString());
            }
            new i1.f(new C0057d(3, strConcat));
            lVar.f2648a = strConcat.hashCode();
            lVar.f2650c = null;
        }
        lVar.d = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            lVar.f2648a = resourceId;
            lVar.f2650c = null;
            lVar.f2650c = U.t.t(new U.m(context, 1), resourceId);
        }
        this.d = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        i0.l lVar = this.f2347b;
        int i = lVar.f2648a * 31;
        String str = (String) lVar.d;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        for (t tVar : (ArrayList) lVar.f2651e) {
            int i2 = iHashCode * 31;
            String str2 = tVar.f2327a;
            int iHashCode2 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = tVar.f2328b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = tVar.f2329c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        o.k kVar = this.f2349e;
        q1.d.e(kVar, "<this>");
        int i3 = 0;
        while (true) {
            if (!(i3 < kVar.e())) {
                break;
            }
            int i4 = i3 + 1;
            C0126g c0126g = (C0126g) kVar.f(i3);
            int i5 = ((iHashCode * 31) + c0126g.f2287a) * 31;
            C0113A c0113a = c0126g.f2288b;
            iHashCode = i5 + (c0113a != null ? c0113a.hashCode() : 0);
            Bundle bundle = c0126g.f2289c;
            if (bundle != null) {
                iHashCode = AbstractC0266z.h(bundle) + (iHashCode * 31);
            }
            i3 = i4;
        }
        for (String str5 : c().keySet()) {
            int iHashCode4 = (str5.hashCode() + (iHashCode * 31)) * 31;
            Object obj = c().get(str5);
            iHashCode = (obj != null ? obj.hashCode() : 0) + iHashCode4;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        i0.l lVar = this.f2347b;
        String str = (String) lVar.f2650c;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(lVar.f2648a));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = (String) lVar.d;
        if (str2 != null && !x1.k.z(str2)) {
            sb.append(" route=");
            sb.append((String) lVar.d);
        }
        if (this.d != null) {
            sb.append(" label=");
            sb.append(this.d);
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
