package U;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f777b;

    public u(int i) {
        this.f776a = new SparseArray(i);
    }

    public final void a(y yVar, int i, int i2) {
        int iA = yVar.a(i);
        SparseArray sparseArray = this.f776a;
        u uVar = sparseArray == null ? null : (u) sparseArray.get(iA);
        if (uVar == null) {
            uVar = new u(1);
            sparseArray.put(yVar.a(i), uVar);
        }
        if (i2 > i) {
            uVar.a(yVar, i + 1, i2);
        } else {
            uVar.f777b = yVar;
        }
    }
}
