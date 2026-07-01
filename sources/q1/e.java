package q1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3528a;

    public e(int i) {
        this.f3528a = i;
    }

    @Override // q1.c
    public final int b() {
        return this.f3528a;
    }

    public final String toString() {
        i.f3531a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        d.d(string, "renderLambdaToString(...)");
        return string;
    }
}
