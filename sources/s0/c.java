package s0;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3575a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f3576b;

    public c(ViewGroup viewGroup) {
        this.f3576b = viewGroup;
    }

    @Override // s0.m, s0.j
    public final void a() {
        t.b(this.f3576b, false);
    }

    @Override // s0.m, s0.j
    public final void b(l lVar) {
        t.b(this.f3576b, false);
        this.f3575a = true;
    }

    @Override // s0.j
    public final void c(l lVar) {
        if (!this.f3575a) {
            t.b(this.f3576b, false);
        }
        lVar.x(this);
    }

    @Override // s0.m, s0.j
    public final void d() {
        t.b(this.f3576b, true);
    }
}
