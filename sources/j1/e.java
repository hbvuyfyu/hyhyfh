package j1;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final f f2732a;

    /* JADX INFO: renamed from: b */
    public final int f2733b;

    /* JADX INFO: renamed from: c */
    public final int f2734c;

    public e(f fVar, int i, int i2) {
        this.f2732a = fVar;
        this.f2733b = i;
        U.t.m(i, i2, fVar.a());
        this.f2734c = i2 - i;
    }

    @Override // j1.b
    public final int a() {
        return this.f2734c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f2734c;
        if (i >= 0 && i < i2) {
            return this.f2732a.get(this.f2733b + i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }
}
