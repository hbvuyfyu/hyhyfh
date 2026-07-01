package q1;

import androidx.lifecycle.Q;
import j0.AbstractC0158a;
import j1.w;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l.AbstractC0266z;
import p1.l;
import p1.m;
import p1.n;
import p1.o;
import p1.p;
import p1.q;
import p1.r;
import p1.s;
import p1.t;
import p1.u;
import p1.v;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v1.a, a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f3524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f3525c;
    public static final LinkedHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f3526a;

    static {
        List listAsList = Arrays.asList(p1.a.class, l.class, p.class, AbstractC0158a.class, q.class, r.class, s.class, t.class, u.class, v.class, p1.b.class, p1.c.class, p1.d.class, p1.e.class, p1.f.class, p1.g.class, p1.h.class, p1.i.class, p1.j.class, p1.k.class, m.class, n.class, o.class);
        d.d(listAsList, "asList(...)");
        ArrayList arrayList = new ArrayList(j1.l.k0(listAsList, 10));
        int i = 0;
        for (Object obj : listAsList) {
            int i2 = i + 1;
            if (i < 0) {
                j1.k.j0();
                throw null;
            }
            arrayList.add(new i1.d((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f3524b = w.i0(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        d.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            d.b(str);
            sb.append(x1.k.C(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f3524b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f3525c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(w.h0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), x1.k.C((String) entry2.getValue()));
        }
        d = linkedHashMap;
    }

    public b(Class cls) {
        d.e(cls, "jClass");
        this.f3526a = cls;
    }

    @Override // q1.a
    public final Class a() {
        return this.f3526a;
    }

    public final String b() {
        String str;
        Class cls = this.f3526a;
        d.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return x1.k.B(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return x1.k.B(simpleName, enclosingConstructor.getName() + '$');
        }
        int iIndexOf = simpleName.indexOf(36, 0);
        if (iIndexOf == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iIndexOf + 1, simpleName.length());
        d.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Q q2) {
        Class clsL = this.f3526a;
        d.e(clsL, "jClass");
        Map map = f3524b;
        d.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsL);
        if (num == null) {
            if (clsL.isPrimitive()) {
                clsL = AbstractC0266z.l(i.a(clsL));
            }
            return clsL.isInstance(q2);
        }
        int iIntValue = num.intValue();
        if (q2 instanceof i1.a) {
            return (q2 instanceof c ? ((c) q2).b() : q2 instanceof p1.a ? 0 : q2 instanceof l ? 1 : -1) == iIntValue;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && AbstractC0266z.l(this).equals(AbstractC0266z.l((v1.a) obj));
    }

    public final int hashCode() {
        return AbstractC0266z.l(this).hashCode();
    }

    public final String toString() {
        return this.f3526a.toString() + " (Kotlin reflection is not available)";
    }
}
