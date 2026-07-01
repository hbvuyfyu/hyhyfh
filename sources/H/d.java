package H;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f174c;

    public final void a(c cVar) {
        synchronized (this) {
            while (this.f174c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.f173b == cVar) {
                return;
            }
            this.f173b = cVar;
            if (this.f172a) {
                cVar.a();
            }
        }
    }
}
