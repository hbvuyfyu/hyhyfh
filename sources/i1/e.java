package i1;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2660c = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile p1.a f2661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f2662b;

    @Override // i1.b
    public final Object getValue() {
        Object obj = this.f2662b;
        g gVar = g.f2666b;
        if (obj != gVar) {
            return obj;
        }
        p1.a aVar = this.f2661a;
        if (aVar != null) {
            Object objA = aVar.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2660c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != gVar) {
                }
            }
            this.f2661a = null;
            return objA;
        }
        return this.f2662b;
    }

    public final String toString() {
        return this.f2662b != g.f2666b ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
