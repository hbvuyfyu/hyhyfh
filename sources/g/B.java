package g;

import L.C0011l;
import L.S;
import L.Y;
import Y.AbstractC0035g;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import f.AbstractC0112a;
import j.AbstractC0151a;
import j.C0153c;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import l.C0168A;
import l.C0170B;
import l.C0172C;
import l.C0180G;
import l.C0184I;
import l.C0205T;
import l.C0212W0;
import l.C0228g;
import l.C0229g0;
import l.C0238l;
import l.C0252s;
import l.C0258v;
import l.C0262x;
import l.InterfaceC0233i0;
import l.InterfaceC0235j0;
import l.b1;
import l.d1;

/* JADX INFO: loaded from: classes.dex */
public final class B extends p implements k.k, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0 */
    public static final o.j f2393h0 = new o.j(0);

    /* JADX INFO: renamed from: i0 */
    public static final int[] f2394i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0 */
    public static final boolean f2395j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    public ViewGroup f2396A;

    /* JADX INFO: renamed from: B */
    public TextView f2397B;

    /* JADX INFO: renamed from: C */
    public View f2398C;

    /* JADX INFO: renamed from: D */
    public boolean f2399D;

    /* JADX INFO: renamed from: E */
    public boolean f2400E;

    /* JADX INFO: renamed from: F */
    public boolean f2401F;
    public boolean G;

    /* JADX INFO: renamed from: H */
    public boolean f2402H;

    /* JADX INFO: renamed from: I */
    public boolean f2403I;

    /* JADX INFO: renamed from: J */
    public boolean f2404J;

    /* JADX INFO: renamed from: K */
    public boolean f2405K;

    /* JADX INFO: renamed from: L */
    public A[] f2406L;

    /* JADX INFO: renamed from: M */
    public A f2407M;

    /* JADX INFO: renamed from: N */
    public boolean f2408N;

    /* JADX INFO: renamed from: O */
    public boolean f2409O;

    /* JADX INFO: renamed from: P */
    public boolean f2410P;

    /* JADX INFO: renamed from: Q */
    public boolean f2411Q;

    /* JADX INFO: renamed from: R */
    public Configuration f2412R;

    /* JADX INFO: renamed from: S */
    public final int f2413S;

    /* JADX INFO: renamed from: T */
    public int f2414T;

    /* JADX INFO: renamed from: U */
    public int f2415U;

    /* JADX INFO: renamed from: V */
    public boolean f2416V;

    /* JADX INFO: renamed from: W */
    public x f2417W;

    /* JADX INFO: renamed from: X */
    public x f2418X;

    /* JADX INFO: renamed from: Y */
    public boolean f2419Y;

    /* JADX INFO: renamed from: Z */
    public int f2420Z;
    public boolean b0;

    /* JADX INFO: renamed from: c0 */
    public Rect f2422c0;

    /* JADX INFO: renamed from: d0 */
    public Rect f2423d0;

    /* JADX INFO: renamed from: e0 */
    public E f2424e0;

    /* JADX INFO: renamed from: f0 */
    public OnBackInvokedDispatcher f2425f0;

    /* JADX INFO: renamed from: g0 */
    public OnBackInvokedCallback f2426g0;

    /* JADX INFO: renamed from: j */
    public final Object f2427j;

    /* JADX INFO: renamed from: k */
    public final Context f2428k;

    /* JADX INFO: renamed from: l */
    public Window f2429l;

    /* JADX INFO: renamed from: m */
    public w f2430m;

    /* JADX INFO: renamed from: n */
    public final Object f2431n;

    /* JADX INFO: renamed from: o */
    public L f2432o;

    /* JADX INFO: renamed from: p */
    public j.h f2433p;

    /* JADX INFO: renamed from: q */
    public CharSequence f2434q;

    /* JADX INFO: renamed from: r */
    public InterfaceC0233i0 f2435r;

    /* JADX INFO: renamed from: s */
    public r f2436s;

    /* JADX INFO: renamed from: t */
    public r f2437t;

    /* JADX INFO: renamed from: u */
    public AbstractC0151a f2438u;

    /* JADX INFO: renamed from: v */
    public ActionBarContextView f2439v;

    /* JADX INFO: renamed from: w */
    public PopupWindow f2440w;

    /* JADX INFO: renamed from: x */
    public q f2441x;

    /* JADX INFO: renamed from: z */
    public boolean f2443z;

    /* JADX INFO: renamed from: y */
    public Y f2442y = null;

    /* JADX INFO: renamed from: a0 */
    public final q f2421a0 = new q(this, 0);

    public B(Context context, Window window, InterfaceC0142j interfaceC0142j, Object obj) {
        AbstractActivityC0141i abstractActivityC0141i = null;
        this.f2413S = -100;
        this.f2428k = context;
        this.f2431n = interfaceC0142j;
        this.f2427j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AbstractActivityC0141i)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        abstractActivityC0141i = (AbstractActivityC0141i) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (abstractActivityC0141i != null) {
                this.f2413S = ((B) abstractActivityC0141i.l()).f2413S;
            }
        }
        if (this.f2413S == -100) {
            o.j jVar = f2393h0;
            Integer num = (Integer) jVar.get(this.f2427j.getClass().getName());
            if (num != null) {
                this.f2413S = num.intValue();
                jVar.remove(this.f2427j.getClass().getName());
            }
        }
        if (window != null) {
            l(window);
        }
        C0258v.d();
    }

    public static H.g m(Context context) {
        H.g gVar;
        H.g gVar2;
        if (Build.VERSION.SDK_INT >= 33 || (gVar = p.f2536c) == null) {
            return null;
        }
        H.g gVarB = u.b(context.getApplicationContext().getResources().getConfiguration());
        H.h hVar = gVar.f177a;
        if (hVar.f178a.isEmpty()) {
            gVar2 = H.g.f176b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < gVarB.f177a.f178a.size() + hVar.f178a.size()) {
                Locale locale = i < hVar.f178a.size() ? hVar.f178a.get(i) : gVarB.f177a.f178a.get(i - hVar.f178a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            gVar2 = new H.g(new H.h(H.f.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return gVar2.f177a.f178a.isEmpty() ? gVarB : gVar2;
    }

    public static Configuration s(Context context, int i, H.g gVar, Configuration configuration, boolean z2) {
        int i2 = i != 1 ? i != 2 ? z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            u.d(configuration2, gVar);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.f2420Z = (1 << i) | this.f2420Z;
        if (this.f2419Y) {
            return;
        }
        View decorView = this.f2429l.getDecorView();
        q qVar = this.f2421a0;
        WeakHashMap weakHashMap = S.f299a;
        decorView.postOnAnimation(qVar);
        this.f2419Y = true;
    }

    public final int B(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f2418X == null) {
                            this.f2418X = new x(this, context);
                        }
                        return this.f2418X.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).f();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean C() {
        InterfaceC0235j0 interfaceC0235j0;
        C0212W0 c0212w0;
        boolean z2 = this.f2408N;
        this.f2408N = false;
        A aY = y(0);
        if (!aY.f2389m) {
            AbstractC0151a abstractC0151a = this.f2438u;
            if (abstractC0151a != null) {
                abstractC0151a.a();
                return true;
            }
            z();
            L l2 = this.f2432o;
            if (l2 == null || (interfaceC0235j0 = l2.i) == null || (c0212w0 = ((b1) interfaceC0235j0).f3043a.f1417L) == null || c0212w0.f3016b == null) {
                return false;
            }
            C0212W0 c0212w02 = ((b1) interfaceC0235j0).f3043a.f1417L;
            k.o oVar = c0212w02 == null ? null : c0212w02.f3016b;
            if (oVar != null) {
                oVar.collapseActionView();
            }
        } else if (!z2) {
            r(aY, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0176, code lost:
    
        if (r3.f2819f.getCount() > 0) goto L198;
     */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(g.A r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.D(g.A, android.view.KeyEvent):void");
    }

    public final boolean E(A a2, int i, KeyEvent keyEvent) {
        k.m mVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((a2.f2387k || F(a2, keyEvent)) && (mVar = a2.h) != null) {
            return mVar.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(g.A r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.F(g.A, android.view.KeyEvent):boolean");
    }

    public final void G() {
        if (this.f2443z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f2425f0 != null && (y(0).f2389m || this.f2438u != null)) {
                z2 = true;
            }
            if (z2 && this.f2426g0 == null) {
                this.f2426g0 = v.b(this.f2425f0, this);
            } else {
                if (z2 || (onBackInvokedCallback = this.f2426g0) == null) {
                    return;
                }
                v.c(this.f2425f0, onBackInvokedCallback);
                this.f2426g0 = null;
            }
        }
    }

    @Override // g.p
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2428k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof B) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // g.p
    public final void c() {
        String strC;
        this.f2409O = true;
        k(false, true);
        w();
        Object obj = this.f2427j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = A.c.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                L l2 = this.f2432o;
                if (l2 == null) {
                    this.b0 = true;
                } else {
                    l2.k0(true);
                }
            }
            synchronized (p.h) {
                p.e(this);
                p.f2539g.add(new WeakReference(this));
            }
        }
        this.f2412R = new Configuration(this.f2428k.getResources().getConfiguration());
        this.f2410P = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x004d  */
    @Override // g.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2427j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = g.p.h
            monitor-enter(r0)
            g.p.e(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.f2419Y
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f2429l
            android.view.View r0 = r0.getDecorView()
            g.q r1 = r3.f2421a0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f2411Q = r0
            int r0 = r3.f2413S
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f2427j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            o.j r0 = g.B.f2393h0
            java.lang.Object r1 = r3.f2427j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f2413S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            o.j r0 = g.B.f2393h0
            java.lang.Object r1 = r3.f2427j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            g.x r0 = r3.f2417W
            if (r0 == 0) goto L63
            r0.c()
        L63:
            g.x r3 = r3.f2418X
            if (r3 == 0) goto L6a
            r3.c()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.d():void");
    }

    @Override // g.p
    public final boolean f(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f2404J && i == 108) {
            return false;
        }
        if (this.f2401F && i == 1) {
            this.f2401F = false;
        }
        if (i == 1) {
            G();
            this.f2404J = true;
            return true;
        }
        if (i == 2) {
            G();
            this.f2399D = true;
            return true;
        }
        if (i == 5) {
            G();
            this.f2400E = true;
            return true;
        }
        if (i == 10) {
            G();
            this.f2402H = true;
            return true;
        }
        if (i == 108) {
            G();
            this.f2401F = true;
            return true;
        }
        if (i != 109) {
            return this.f2429l.requestFeature(i);
        }
        G();
        this.G = true;
        return true;
    }

    @Override // g.p
    public final void g(int i) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2396A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2428k).inflate(i, viewGroup);
        this.f2430m.a(this.f2429l.getCallback());
    }

    @Override // g.p
    public final void h(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2396A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2430m.a(this.f2429l.getCallback());
    }

    @Override // g.p
    public final void i(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2396A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2430m.a(this.f2429l.getCallback());
    }

    @Override // g.p
    public final void j(CharSequence charSequence) {
        this.f2434q = charSequence;
        InterfaceC0233i0 interfaceC0233i0 = this.f2435r;
        if (interfaceC0233i0 != null) {
            interfaceC0233i0.setWindowTitle(charSequence);
            return;
        }
        L l2 = this.f2432o;
        if (l2 == null) {
            TextView textView = this.f2397B;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        b1 b1Var = (b1) l2.i;
        if (b1Var.f3048g) {
            return;
        }
        b1Var.h = charSequence;
        if ((b1Var.f3044b & 8) != 0) {
            Toolbar toolbar = b1Var.f3043a;
            toolbar.setTitle(charSequence);
            if (b1Var.f3048g) {
                S.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(boolean r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.k(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(android.view.Window r8) {
        /*
            r7 = this;
            android.view.Window r0 = r7.f2429l
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L80
            android.view.Window$Callback r0 = r8.getCallback()
            boolean r2 = r0 instanceof g.w
            if (r2 != 0) goto L7a
            g.w r1 = new g.w
            r1.<init>(r7, r0)
            r7.f2430m = r1
            r8.setCallback(r1)
            int[] r0 = g.B.f2394i0
            android.content.Context r1 = r7.f2428k
            r2 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0)
            r3 = 0
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r0.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            l.v r4 = l.C0258v.a()
            monitor-enter(r4)
            l.K0 r5 = r4.f3149a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r1 = r5.d(r1, r3, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r7
        L3f:
            r1 = r2
        L40:
            if (r1 == 0) goto L45
            r8.setBackgroundDrawable(r1)
        L45:
            r0.recycle()
            r7.f2429l = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.f2425f0
            if (r8 != 0) goto L79
            if (r8 == 0) goto L5f
            android.window.OnBackInvokedCallback r0 = r7.f2426g0
            if (r0 == 0) goto L5f
            g.v.c(r8, r0)
            r7.f2426g0 = r2
        L5f:
            java.lang.Object r8 = r7.f2427j
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto L74
            android.app.Activity r8 = (android.app.Activity) r8
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = g.v.a(r8)
            r7.f2425f0 = r8
            goto L76
        L74:
            r7.f2425f0 = r2
        L76:
            r7.H()
        L79:
            return
        L7a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        L80:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.l(android.view.Window):void");
    }

    public final void n(int i, A a2, k.m mVar) {
        if (mVar == null) {
            if (a2 == null && i >= 0) {
                A[] aArr = this.f2406L;
                if (i < aArr.length) {
                    a2 = aArr[i];
                }
            }
            if (a2 != null) {
                mVar = a2.h;
            }
        }
        if ((a2 == null || a2.f2389m) && !this.f2411Q) {
            w wVar = this.f2430m;
            Window.Callback callback = this.f2429l.getCallback();
            wVar.getClass();
            try {
                wVar.d = true;
                callback.onPanelClosed(i, mVar);
            } finally {
                wVar.d = false;
            }
        }
    }

    public final void o(k.m mVar) {
        C0238l c0238l;
        if (this.f2405K) {
            return;
        }
        this.f2405K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2435r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f1363e).f3043a.f1423a;
        if (actionMenuView != null && (c0238l = actionMenuView.f1387t) != null) {
            c0238l.e();
            C0228g c0228g = c0238l.f3092u;
            if (c0228g != null && c0228g.b()) {
                c0228g.i.dismiss();
            }
        }
        Window.Callback callback = this.f2429l.getCallback();
        if (callback != null && !this.f2411Q) {
            callback.onPanelClosed(108, mVar);
        }
        this.f2405K = false;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        E e2;
        Context c0153c;
        View c0180g;
        if (this.f2424e0 == null) {
            int[] iArr = AbstractC0112a.f2229j;
            Context context2 = this.f2428k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f2424e0 = new E();
            } else {
                try {
                    this.f2424e0 = (E) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f2424e0 = new E();
                }
            }
        }
        e2 = this.f2424e0;
        int i = d1.f3057a;
        e2.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0112a.f2243x, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        c0153c = (resourceId == 0 || ((context instanceof C0153c) && ((C0153c) context).f2674a == resourceId)) ? context : new C0153c(context, resourceId);
        str.getClass();
        View view2 = null;
        switch (str) {
            case "RatingBar":
                c0180g = new C0180G(c0153c, attributeSet);
                break;
            case "CheckedTextView":
                c0180g = new C0252s(c0153c, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                c0180g = new C0172C(c0153c, attributeSet);
                break;
            case "TextView":
                c0180g = e2.e(c0153c, attributeSet);
                break;
            case "ImageButton":
                c0180g = new C0168A(c0153c, attributeSet, com.xver.app.R.attr.imageButtonStyle);
                break;
            case "SeekBar":
                c0180g = new C0184I(c0153c, attributeSet);
                break;
            case "Spinner":
                c0180g = new C0205T(c0153c, attributeSet);
                break;
            case "RadioButton":
                c0180g = e2.d(c0153c, attributeSet);
                break;
            case "ToggleButton":
                c0180g = new C0229g0(c0153c, attributeSet);
                break;
            case "ImageView":
                c0180g = new C0170B(c0153c, attributeSet, 0);
                break;
            case "AutoCompleteTextView":
                c0180g = e2.a(c0153c, attributeSet);
                break;
            case "CheckBox":
                c0180g = e2.c(c0153c, attributeSet);
                break;
            case "EditText":
                c0180g = new C0262x(c0153c, attributeSet);
                break;
            case "Button":
                c0180g = e2.b(c0153c, attributeSet);
                break;
            default:
                c0180g = null;
                break;
        }
        if (c0180g == null && context != c0153c) {
            Object[] objArr = e2.f2451a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c0153c;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = E.d;
                        if (i2 < 3) {
                            View viewF = e2.f(c0153c, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View viewF2 = e2.f(c0153c, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c0180g = view2;
        }
        if (c0180g != null) {
            Context context3 = c0180g.getContext();
            if ((context3 instanceof ContextWrapper) && c0180g.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, E.f2449c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c0180g.setOnClickListener(new D(c0180g, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return c0180g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0048, code lost:
    
        if (r6.n() != false) goto L89;
     */
    @Override // k.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(k.m r6) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.p(k.m):void");
    }

    @Override // k.k
    public final boolean q(k.m mVar, MenuItem menuItem) {
        A a2;
        Window.Callback callback = this.f2429l.getCallback();
        if (callback != null && !this.f2411Q) {
            k.m mVarK = mVar.k();
            A[] aArr = this.f2406L;
            int length = aArr != null ? aArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    a2 = aArr[i];
                    if (a2 != null && a2.h == mVarK) {
                        break;
                    }
                    i++;
                } else {
                    a2 = null;
                    break;
                }
            }
            if (a2 != null) {
                return callback.onMenuItemSelected(a2.f2380a, menuItem);
            }
        }
        return false;
    }

    public final void r(A a2, boolean z2) {
        z zVar;
        InterfaceC0233i0 interfaceC0233i0;
        C0238l c0238l;
        if (z2 && a2.f2380a == 0 && (interfaceC0233i0 = this.f2435r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0233i0;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f1363e).f3043a.f1423a;
            if (actionMenuView != null && (c0238l = actionMenuView.f1387t) != null && c0238l.n()) {
                o(a2.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f2428k.getSystemService("window");
        if (windowManager != null && a2.f2389m && (zVar = a2.f2383e) != null) {
            windowManager.removeView(zVar);
            if (z2) {
                n(a2.f2380a, a2, null);
            }
        }
        a2.f2387k = false;
        a2.f2388l = false;
        a2.f2389m = false;
        a2.f2384f = null;
        a2.f2390n = true;
        if (this.f2407M == a2) {
            this.f2407M = null;
        }
        if (a2.f2380a == 0) {
            H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.t(android.view.KeyEvent):boolean");
    }

    public final void u(int i) {
        A aY = y(i);
        if (aY.h != null) {
            Bundle bundle = new Bundle();
            aY.h.t(bundle);
            if (bundle.size() > 0) {
                aY.f2392p = bundle;
            }
            aY.h.w();
            aY.h.clear();
        }
        aY.f2391o = true;
        aY.f2390n = true;
        if ((i == 108 || i == 0) && this.f2435r != null) {
            A aY2 = y(0);
            aY2.f2387k = false;
            F(aY2, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        int i = 1;
        int i2 = 0;
        if (this.f2443z) {
            return;
        }
        int[] iArr = AbstractC0112a.f2229j;
        Context context = this.f2428k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            f(10);
        }
        this.f2403I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.f2429l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f2404J) {
            viewGroup = this.f2402H ? (ViewGroup) layoutInflaterFrom.inflate(com.xver.app.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.xver.app.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f2403I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.xver.app.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.f2401F = false;
        } else if (this.f2401F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.xver.app.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0153c(context, typedValue.resourceId) : context).inflate(com.xver.app.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0233i0 interfaceC0233i0 = (InterfaceC0233i0) viewGroup.findViewById(com.xver.app.R.id.decor_content_parent);
            this.f2435r = interfaceC0233i0;
            interfaceC0233i0.setWindowCallback(this.f2429l.getCallback());
            if (this.G) {
                ((ActionBarOverlayLayout) this.f2435r).j(109);
            }
            if (this.f2399D) {
                ((ActionBarOverlayLayout) this.f2435r).j(2);
            }
            if (this.f2400E) {
                ((ActionBarOverlayLayout) this.f2435r).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f2401F + ", windowActionBarOverlay: " + this.G + ", android:windowIsFloating: " + this.f2403I + ", windowActionModeOverlay: " + this.f2402H + ", windowNoTitle: " + this.f2404J + " }");
        }
        r rVar = new r(this, i2);
        WeakHashMap weakHashMap = S.f299a;
        L.G.u(viewGroup, rVar);
        if (this.f2435r == null) {
            this.f2397B = (TextView) viewGroup.findViewById(com.xver.app.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.xver.app.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f2429l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2429l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new r(this, i));
        this.f2396A = viewGroup;
        Object obj = this.f2427j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2434q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0233i0 interfaceC0233i02 = this.f2435r;
            if (interfaceC0233i02 != null) {
                interfaceC0233i02.setWindowTitle(title);
            } else {
                L l2 = this.f2432o;
                if (l2 != null) {
                    b1 b1Var = (b1) l2.i;
                    if (!b1Var.f3048g) {
                        b1Var.h = title;
                        if ((b1Var.f3044b & 8) != 0) {
                            Toolbar toolbar = b1Var.f3043a;
                            toolbar.setTitle(title);
                            if (b1Var.f3048g) {
                                S.i(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f2397B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f2396A.findViewById(R.id.content);
        View decorView = this.f2429l.getDecorView();
        contentFrameLayout2.f1403g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f2443z = true;
        A aY = y(0);
        if (this.f2411Q || aY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.f2429l == null) {
            Object obj = this.f2427j;
            if (obj instanceof Activity) {
                l(((Activity) obj).getWindow());
            }
        }
        if (this.f2429l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final AbstractC0035g x(Context context) {
        if (this.f2417W == null) {
            if (C0011l.f347e == null) {
                Context applicationContext = context.getApplicationContext();
                C0011l.f347e = new C0011l(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f2417W = new x(this, C0011l.f347e);
        }
        return this.f2417W;
    }

    public final A y(int i) {
        A[] aArr = this.f2406L;
        if (aArr == null || aArr.length <= i) {
            A[] aArr2 = new A[i + 1];
            if (aArr != null) {
                System.arraycopy(aArr, 0, aArr2, 0, aArr.length);
            }
            this.f2406L = aArr2;
            aArr = aArr2;
        }
        A a2 = aArr[i];
        if (a2 != null) {
            return a2;
        }
        A a3 = new A();
        a3.f2380a = i;
        a3.f2390n = false;
        aArr[i] = a3;
        return a3;
    }

    public final void z() {
        v();
        if (this.f2401F && this.f2432o == null) {
            Object obj = this.f2427j;
            if (obj instanceof Activity) {
                this.f2432o = new L((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.f2432o = new L((Dialog) obj);
            }
            L l2 = this.f2432o;
            if (l2 != null) {
                l2.k0(this.b0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
