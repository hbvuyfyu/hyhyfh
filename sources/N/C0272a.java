package n;

import java.util.HashMap;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f3211e = new HashMap();

    @Override // n.f
    public final c a(Object obj) {
        return (c) this.f3211e.get(obj);
    }

    @Override // n.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f3211e.remove(obj);
        return objB;
    }
}
