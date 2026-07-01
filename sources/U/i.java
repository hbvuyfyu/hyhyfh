package U;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f746j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile i f747k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.g f749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f750c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T0.e f753g;
    public final int h;
    public final c i;

    public i(s sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f748a = reentrantReadWriteLock;
        this.f750c = 3;
        h hVar = (h) sVar.f744b;
        this.f752f = hVar;
        int i = sVar.f743a;
        this.h = i;
        this.i = (c) sVar.f745c;
        this.d = new Handler(Looper.getMainLooper());
        this.f749b = new o.g(0);
        this.f753g = new T0.e(5);
        e eVar = new e(this);
        this.f751e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f750c = 0;
            } catch (Throwable th) {
                this.f748a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.a(new d(eVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (f746j) {
            try {
                iVar = f747k;
                if (!(iVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return iVar;
    }

    public final int b() {
        this.f748a.readLock().lock();
        try {
            return this.f750c;
        } finally {
            this.f748a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f748a.writeLock().lock();
        try {
            if (this.f750c == 0) {
                return;
            }
            this.f750c = 0;
            this.f748a.writeLock().unlock();
            e eVar = this.f751e;
            i iVar = eVar.f740a;
            try {
                iVar.f752f.a(new d(eVar));
            } catch (Throwable th) {
                iVar.d(th);
            }
        } finally {
            this.f748a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f748a.writeLock().lock();
        try {
            this.f750c = 2;
            arrayList.addAll(this.f749b);
            this.f749b.clear();
            this.f748a.writeLock().unlock();
            this.d.post(new I.a(arrayList, this.f750c, th));
        } catch (Throwable th2) {
            this.f748a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f A[Catch: all -> 0x0082, TRY_ENTER, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:94:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1 A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #2 {all -> 0x00f7, blocks: (B:59:0x00c1, B:62:0x00c9, B:65:0x00d0, B:44:0x0085), top: B:98:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence e(java.lang.CharSequence r10, int r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: U.i.e(java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public final void f(g gVar) {
        Z0.i.i(gVar, "initCallback cannot be null");
        this.f748a.writeLock().lock();
        try {
            if (this.f750c == 1 || this.f750c == 2) {
                this.d.post(new I.a(Arrays.asList(gVar), this.f750c, (Throwable) null));
            } else {
                this.f749b.add(gVar);
            }
            this.f748a.writeLock().unlock();
        } catch (Throwable th) {
            this.f748a.writeLock().unlock();
            throw th;
        }
    }
}
