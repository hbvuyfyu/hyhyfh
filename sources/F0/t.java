package f0;

import L.C0011l;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x1.c f2321q = new x1.c("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x1.c f2322r = new x1.c("\\{(.+?)\\}");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x1.c f2323s = new x1.c("http[s]?://");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x1.c f2324t = new x1.c(".*");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x1.c f2325u = new x1.c("([^/]*?|)");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x1.c f2326v = new x1.c("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2329c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i1.f f2331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i1.f f2332g;
    public final Object h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i1.f f2336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f2337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i1.f f2338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2339p;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.t.<init>(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        int i = 0;
        for (C0011l c0011lA = x1.c.a(f2322r, str); c0011lA != null; c0011lA = c0011lA.r()) {
            x1.a aVarB = ((x1.b) c0011lA.d).b(1);
            q1.d.b(aVarB);
            arrayList.add(aVarB.f4186a);
            if (c0011lA.l().f3927a > i) {
                String strSubstring = str.substring(i, c0011lA.l().f3927a);
                q1.d.d(strSubstring, "substring(...)");
                String strQuote = Pattern.quote(strSubstring);
                q1.d.d(strQuote, "quote(...)");
                sb.append(strQuote);
            }
            String strPattern = f2325u.f4189a.pattern();
            q1.d.d(strPattern, "pattern(...)");
            sb.append(strPattern);
            i = c0011lA.l().f3928b + 1;
        }
        if (i < str.length()) {
            String strSubstring2 = str.substring(i);
            q1.d.d(strSubstring2, "substring(...)");
            String strQuote2 = Pattern.quote(strSubstring2);
            q1.d.d(strQuote2, "quote(...)");
            sb.append(strQuote2);
        }
    }

    public static void f(Bundle bundle, String str, String str2, C0127h c0127h) {
        if (c0127h == null) {
            q1.d.e(str, "key");
            bundle.putString(str, str2);
        } else {
            H h = c0127h.f2290a;
            q1.d.e(str, "key");
            h.e(bundle, str, h.d(str2));
        }
    }

    public static String g(String str) {
        return (x1.k.x(str, "\\Q") && x1.k.x(str, "\\E")) ? x1.k.A(str, ".*", "\\E.*\\Q") : x1.k.x(str, "\\.\\*") ? x1.k.A(str, "\\.\\*", ".*") : str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [i1.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [i1.b, java.lang.Object] */
    public final ArrayList b() {
        ArrayList arrayList = this.d;
        Collection collectionValues = ((Map) this.h.getValue()).values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            j1.p.l0(((s) it.next()).f2320b, arrayList2);
        }
        return j1.j.u0(j1.j.u0(arrayList, arrayList2), (List) this.f2334k.getValue());
    }

    public final boolean c(C0011l c0011l, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(j1.l.k0(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            String strDecode = null;
            if (i < 0) {
                j1.k.j0();
                throw null;
            }
            String str = (String) obj;
            x1.a aVarB = ((x1.b) c0011l.d).b(i2);
            if (aVarB != null) {
                strDecode = Uri.decode(aVarB.f4186a);
                q1.d.d(strDecode, "decode(...)");
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                f(bundle, str, strDecode, (C0127h) linkedHashMap.get(str));
                arrayList2.add(i1.g.f2667c);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v0, types: [i1.b, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(android.net.Uri r20, android.os.Bundle r21, java.util.LinkedHashMap r22) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.t.d(android.net.Uri, android.os.Bundle, java.util.LinkedHashMap):boolean");
    }

    public final boolean e() {
        return ((Boolean) this.f2332g.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof t)) {
            t tVar = (t) obj;
            if (q1.d.a(this.f2327a, tVar.f2327a) && q1.d.a(this.f2328b, tVar.f2328b) && q1.d.a(this.f2329c, tVar.f2329c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2327a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f2328b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f2329c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
