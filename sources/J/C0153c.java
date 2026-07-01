package j;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.xver.app.R;

/* JADX INFO: renamed from: j.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153c extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f2673f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f2675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f2676c;
    public Configuration d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f2677e;

    public C0153c(Context context, int i) {
        super(context);
        this.f2674a = i;
    }

    public final void a(Configuration configuration) {
        if (this.f2677e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f2675b == null) {
            this.f2675b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2675b.setTo(theme);
            }
        }
        this.f2675b.applyStyle(this.f2674a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.res.Resources getResources() {
        /*
            r3 = this;
            android.content.res.Resources r0 = r3.f2677e
            if (r0 != 0) goto L32
            android.content.res.Configuration r0 = r3.d
            if (r0 == 0) goto L2c
            android.content.res.Configuration r1 = j.C0153c.f2673f
            if (r1 != 0) goto L16
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            j.C0153c.f2673f = r1
        L16:
            android.content.res.Configuration r1 = j.C0153c.f2673f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1f
            goto L2c
        L1f:
            android.content.res.Configuration r0 = r3.d
            android.content.Context r0 = r3.createConfigurationContext(r0)
            android.content.res.Resources r0 = r0.getResources()
            r3.f2677e = r0
            goto L32
        L2c:
            android.content.res.Resources r0 = super.getResources()
            r3.f2677e = r0
        L32:
            android.content.res.Resources r3 = r3.f2677e
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: j.C0153c.getResources():android.content.res.Resources");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f2676c == null) {
            this.f2676c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f2676c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f2675b;
        if (theme != null) {
            return theme;
        }
        if (this.f2674a == 0) {
            this.f2674a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f2675b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.f2674a != i) {
            this.f2674a = i;
            b();
        }
    }
}
