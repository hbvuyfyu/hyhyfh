package K;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f289c;

    public c(int i) {
        super(i);
        this.f289c = new Object();
    }

    @Override // K.b
    public final Object a() {
        Object objA;
        synchronized (this.f289c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // K.b
    public final boolean c(Object obj) {
        boolean zC;
        synchronized (this.f289c) {
            zC = super.c(obj);
        }
        return zC;
    }
}
