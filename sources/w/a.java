package W;

import U.x;
import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f805a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f807c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f807c;
        return cls != null ? new x(cls, charSequence) : super.newEditable(charSequence);
    }
}
