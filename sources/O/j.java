package o;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p.AbstractC0303a;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f3485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3486c;

    public j(int i) {
        this.f3484a = i == 0 ? AbstractC0303a.f3494a : new int[i];
        this.f3485b = i == 0 ? AbstractC0303a.f3495b : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.f3486c * 2;
        Object[] objArr = this.f3485b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i) {
        int i2 = this.f3486c;
        int[] iArr = this.f3484a;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i);
            q1.d.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f3484a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3485b, i * 2);
            q1.d.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3485b = objArrCopyOf;
        }
        if (this.f3486c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i, Object obj) {
        int i2 = this.f3486c;
        if (i2 == 0) {
            return -1;
        }
        int iA = AbstractC0303a.a(i2, i, this.f3484a);
        if (iA < 0 || q1.d.a(obj, this.f3485b[iA << 1])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f3484a[i3] == i) {
            if (q1.d.a(obj, this.f3485b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f3484a[i4] == i; i4--) {
            if (q1.d.a(obj, this.f3485b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final void clear() {
        if (this.f3486c > 0) {
            this.f3484a = AbstractC0303a.f3494a;
            this.f3485b = AbstractC0303a.f3495b;
            this.f3486c = 0;
        }
        if (this.f3486c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i = this.f3486c;
        if (i == 0) {
            return -1;
        }
        int iA = AbstractC0303a.a(i, 0, this.f3484a);
        if (iA < 0 || this.f3485b[iA << 1] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.f3484a[i2] == 0) {
            if (this.f3485b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.f3484a[i3] == 0; i3--) {
            if (this.f3485b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof j) {
                int i = this.f3486c;
                if (i != ((j) obj).f3486c) {
                    return false;
                }
                j jVar = (j) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objF = f(i2);
                    Object objI = i(i2);
                    Object obj2 = jVar.get(objF);
                    if (objI == null) {
                        if (obj2 != null || !jVar.containsKey(objF)) {
                            return false;
                        }
                    } else if (!objI.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f3486c != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.f3486c;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objF2 = f(i4);
                Object objI2 = i(i4);
                Object obj3 = ((Map) obj).get(objF2);
                if (objI2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!objI2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        if (i < 0 || i >= this.f3486c) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        return this.f3485b[i << 1];
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f3486c)) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        Object[] objArr = this.f3485b;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.f3484a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                j1.i.i0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.f3485b;
                j1.i.j0(objArr2, objArr2, i3, i5 << 1, i2 << 1);
            }
            Object[] objArr3 = this.f3485b;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            q1.d.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f3484a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3485b, i7 << 1);
            q1.d.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3485b = objArrCopyOf;
            if (i2 != this.f3486c) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                j1.i.i0(0, 0, i, iArr, this.f3484a);
                j1.i.j0(objArr, this.f3485b, 0, 0, i3);
            }
            if (i < i4) {
                int i8 = i + 1;
                j1.i.i0(i, i8, i2, iArr, this.f3484a);
                j1.i.j0(objArr, this.f3485b, i3, i8 << 1, i2 << 1);
            }
        }
        if (i2 != this.f3486c) {
            throw new ConcurrentModificationException();
        }
        this.f3486c = i4;
        return obj;
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f3485b[(iD << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f3485b[(iD << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        if (i < 0 || i >= this.f3486c) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f3485b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f3484a;
        Object[] objArr = this.f3485b;
        int i = this.f3486c;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i) {
        if (i < 0 || i >= this.f3486c) {
            throw new IllegalArgumentException(D.f.b("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        return this.f3485b[(i << 1) + 1];
    }

    public final boolean isEmpty() {
        return this.f3486c <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.f3486c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(iHashCode, obj) : e();
        if (iC >= 0) {
            int i2 = (iC << 1) + 1;
            Object[] objArr = this.f3485b;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iC;
        int[] iArr = this.f3484a;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            q1.d.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f3484a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3485b, i4 << 1);
            q1.d.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3485b = objArrCopyOf;
            if (i != this.f3486c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.f3484a;
            int i5 = i3 + 1;
            j1.i.i0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.f3485b;
            j1.i.j0(objArr2, objArr2, i5 << 1, i3 << 1, this.f3486c << 1);
        }
        int i6 = this.f3486c;
        if (i == i6) {
            int[] iArr3 = this.f3484a;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.f3485b;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.f3486c = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return g(iD);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f3486c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3486c * 28);
        sb.append('{');
        int i = this.f3486c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objI = i(i2);
            if (objI != sb) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        q1.d.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !q1.d.a(obj2, i(iD))) {
            return false;
        }
        g(iD);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !q1.d.a(obj2, i(iD))) {
            return false;
        }
        h(iD, obj3);
        return true;
    }
}
