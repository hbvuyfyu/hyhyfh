package l;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: l.Q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0201Q0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2999a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof AbstractC0204S0) {
            return;
        }
        context.getResources();
        int i = d1.f3057a;
    }
}
