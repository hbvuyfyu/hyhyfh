package l0;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3179c;
    public final File d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3181f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f3182g;
    public byte[] h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f3177a = executor;
        this.f3178b = eVar;
        this.f3180e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        this.f3179c = i >= 31 ? f.d : (i == 29 || i == 30) ? f.f3192e : null;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f3178b.o();
            return null;
        }
    }

    public final void b(final int i, final Serializable serializable) {
        this.f3177a.execute(new Runnable() { // from class: l0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3174a.f3178b.l(i, serializable);
            }
        });
    }
}
