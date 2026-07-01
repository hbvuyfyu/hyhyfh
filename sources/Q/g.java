package q;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import l.AbstractC0266z;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Future {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f3514e = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC0266z f3515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f3516g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f3517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C0307c f3518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f3519c;

    static {
        AbstractC0266z eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g.class, C0307c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f3515f = eVar;
        if (th != null) {
            f3514e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f3516g = new Object();
    }

    public static void b(g gVar) {
        f fVar;
        C0307c c0307c;
        do {
            fVar = gVar.f3519c;
        } while (!f3515f.c(gVar, fVar, f.f3511c));
        while (fVar != null) {
            Thread thread = fVar.f3512a;
            if (thread != null) {
                fVar.f3512a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f3513b;
        }
        do {
            c0307c = gVar.f3518b;
        } while (!f3515f.a(gVar, c0307c));
        C0307c c0307c2 = null;
        while (c0307c != null) {
            C0307c c0307c3 = c0307c.f3506a;
            c0307c.f3506a = c0307c2;
            c0307c2 = c0307c;
            c0307c = c0307c3;
        }
        while (c0307c2 != null) {
            c0307c2 = c0307c2.f3506a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                f3514e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof C0305a) {
            CancellationException cancellationException = ((C0305a) obj).f3504a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof AbstractC0306b) {
            ((AbstractC0306b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f3516g) {
            return null;
        }
        return obj;
    }

    public static Object d(g gVar) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = gVar.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        Object obj = this.f3517a;
        if (obj != null) {
            return false;
        }
        if (!f3515f.b(this, obj, d ? new C0305a(z2, new CancellationException("Future.cancel() was called.")) : z2 ? C0305a.f3502b : C0305a.f3503c)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(f fVar) {
        fVar.f3512a = null;
        while (true) {
            f fVar2 = this.f3519c;
            if (fVar2 == f.f3511c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f3513b;
                if (fVar2.f3512a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f3513b = fVar4;
                    if (fVar3.f3512a == null) {
                        break;
                    }
                } else if (!f3515f.c(this, fVar2, fVar4)) {
                    break;
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f3517a;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar = this.f3519c;
            f fVar2 = f.f3511c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    AbstractC0266z abstractC0266z = f3515f;
                    abstractC0266z.r(fVar3, fVar);
                    if (abstractC0266z.c(this, fVar, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f3517a;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(fVar3);
                    } else {
                        fVar = this.f3519c;
                    }
                } while (fVar != fVar2);
            }
            return c(this.f3517a);
        }
        while (nanos > 0) {
            Object obj3 = this.f3517a;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strC = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strC2 = D.f.c(strC, " (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z2 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strC3 = strC2 + jConvert + " " + lowerCase;
                if (z2) {
                    strC3 = D.f.c(strC3, ",");
                }
                strC2 = D.f.c(strC3, " ");
            }
            if (z2) {
                strC2 = strC2 + nanos2 + " nanoseconds ";
            }
            strC = D.f.c(strC2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(D.f.c(strC, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strC + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3517a instanceof C0305a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3517a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3517a instanceof C0305a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3517a;
            if (obj2 != null) {
                return c(obj2);
            }
            f fVar = this.f3519c;
            f fVar2 = f.f3511c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    AbstractC0266z abstractC0266z = f3515f;
                    abstractC0266z.r(fVar3, fVar);
                    if (abstractC0266z.c(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3517a;
                            } else {
                                e(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    fVar = this.f3519c;
                } while (fVar != fVar2);
            }
            return c(this.f3517a);
        }
        throw new InterruptedException();
    }
}
