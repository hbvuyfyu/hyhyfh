package n0;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: n0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0287o implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f3412e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M0.n f3413f = new M0.n(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f3414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3416c;
    public ArrayList d;

    public static W c(RecyclerView recyclerView, int i, long j2) {
        int iN = recyclerView.f1656e.n();
        for (int i2 = 0; i2 < iN; i2++) {
            W wI = RecyclerView.I(recyclerView.f1656e.m(i2));
            if (wI.f3287c == i && !wI.f()) {
                return null;
            }
        }
        N n2 = recyclerView.f1652b;
        try {
            recyclerView.P();
            W wI2 = n2.i(i, j2);
            if (wI2 != null) {
                if (!wI2.e() || wI2.f()) {
                    n2.a(wI2, false);
                } else {
                    n2.f(wI2.f3285a);
                }
            }
            recyclerView.Q(false);
            return wI2;
        } catch (Throwable th) {
            recyclerView.Q(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.f1676p && this.f3415b == 0) {
            this.f3415b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0285m c0285m = recyclerView.b0;
        c0285m.f3405a = i;
        c0285m.f3406b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r15) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.RunnableC0287o.b(long):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f3414a;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3416c);
        } finally {
            this.f3415b = 0L;
            Trace.endSection();
        }
    }
}
