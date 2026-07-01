package f0;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f2277b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2278a = new LinkedHashMap();

    public final void a(K k2) {
        String strB = U.t.B(k2.getClass());
        if (strB.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f2278a;
        K k3 = (K) linkedHashMap.get(strB);
        if (q1.d.a(k3, k2)) {
            return;
        }
        boolean z2 = false;
        if (k3 != null && k3.f2276b) {
            z2 = true;
        }
        if (z2) {
            throw new IllegalStateException(("Navigator " + k2 + " is replacing an already attached " + k3).toString());
        }
        if (!k2.f2276b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + k2 + " is already attached to another NavController").toString());
    }

    public final K b(String str) {
        q1.d.e(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        K k2 = (K) this.f2278a.get(str);
        if (k2 != null) {
            return k2;
        }
        throw new IllegalStateException(D.f.d("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
