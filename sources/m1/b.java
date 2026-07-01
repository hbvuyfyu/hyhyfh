package m1;

import j1.f;
import java.io.Serializable;
import q1.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f3210a;

    public b(Enum[] enumArr) {
        this.f3210a = enumArr;
    }

    @Override // j1.b
    public final int a() {
        return this.f3210a.length;
    }

    @Override // j1.b, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        d.e(r3, "element");
        Enum[] enumArr = this.f3210a;
        int iOrdinal = r3.ordinal();
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.f3210a;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + length);
    }

    @Override // j1.f, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        d.e(r3, "element");
        int iOrdinal = r3.ordinal();
        Enum[] enumArr = this.f3210a;
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // j1.f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r2 = (Enum) obj;
        d.e(r2, "element");
        return indexOf(r2);
    }
}
