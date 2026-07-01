package f0;

import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2313b = new LinkedHashMap();

    @Override // androidx.lifecycle.Q
    public final void b() {
        LinkedHashMap linkedHashMap = this.f2313b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((V) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        long jIdentityHashCode = ((long) System.identityHashCode(this)) & 4294967295L;
        if (jIdentityHashCode >= 0) {
            strConcat = Long.toString(jIdentityHashCode, 16);
            q1.d.d(strConcat, "toString(...)");
        } else {
            long j2 = 16;
            long j3 = ((jIdentityHashCode >>> 1) / j2) << 1;
            long j4 = jIdentityHashCode - (j3 * j2);
            if (j4 >= j2) {
                j4 -= j2;
                j3++;
            }
            String string = Long.toString(j3, 16);
            q1.d.d(string, "toString(...)");
            String string2 = Long.toString(j4, 16);
            q1.d.d(string2, "toString(...)");
            strConcat = string.concat(string2);
        }
        sb.append(strConcat);
        sb.append("} ViewModelStores (");
        Iterator it = this.f2313b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String string3 = sb.toString();
        q1.d.d(string3, "toString(...)");
        return string3;
    }
}
