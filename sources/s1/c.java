package s1;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3652b = new b();

    @Override // s1.a
    public final Random a() {
        Object obj = this.f3652b.get();
        q1.d.d(obj, "get(...)");
        return (Random) obj;
    }
}
