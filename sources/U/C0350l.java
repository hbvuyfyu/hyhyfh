package u;

import java.util.ArrayList;

/* JADX INFO: renamed from: u.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0353o f3903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3904b;

    public static long a(C0344f c0344f, long j2) {
        AbstractC0353o abstractC0353o = c0344f.d;
        if (abstractC0353o instanceof C0348j) {
            return j2;
        }
        ArrayList arrayList = c0344f.f3898k;
        int size = arrayList.size();
        long jMin = j2;
        for (int i = 0; i < size; i++) {
            InterfaceC0342d interfaceC0342d = (InterfaceC0342d) arrayList.get(i);
            if (interfaceC0342d instanceof C0344f) {
                C0344f c0344f2 = (C0344f) interfaceC0342d;
                if (c0344f2.d != abstractC0353o) {
                    jMin = Math.min(jMin, a(c0344f2, ((long) c0344f2.f3895f) + j2));
                }
            }
        }
        if (c0344f != abstractC0353o.i) {
            return jMin;
        }
        long j3 = abstractC0353o.j();
        C0344f c0344f3 = abstractC0353o.h;
        long j4 = j2 - j3;
        return Math.min(Math.min(jMin, a(c0344f3, j4)), j4 - ((long) c0344f3.f3895f));
    }

    public static long b(C0344f c0344f, long j2) {
        AbstractC0353o abstractC0353o = c0344f.d;
        if (abstractC0353o instanceof C0348j) {
            return j2;
        }
        ArrayList arrayList = c0344f.f3898k;
        int size = arrayList.size();
        long jMax = j2;
        for (int i = 0; i < size; i++) {
            InterfaceC0342d interfaceC0342d = (InterfaceC0342d) arrayList.get(i);
            if (interfaceC0342d instanceof C0344f) {
                C0344f c0344f2 = (C0344f) interfaceC0342d;
                if (c0344f2.d != abstractC0353o) {
                    jMax = Math.max(jMax, b(c0344f2, ((long) c0344f2.f3895f) + j2));
                }
            }
        }
        if (c0344f != abstractC0353o.h) {
            return jMax;
        }
        long j3 = abstractC0353o.j();
        C0344f c0344f3 = abstractC0353o.i;
        long j4 = j2 + j3;
        return Math.max(Math.max(jMax, b(c0344f3, j4)), j4 - ((long) c0344f3.f3895f));
    }
}
