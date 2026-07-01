package O0;

import android.content.Context;
import android.view.SubMenu;
import k.o;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k.m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f524A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Class f525z;

    public d(Context context, Class cls, int i) {
        super(context);
        this.f525z = cls;
        this.f524A = i;
    }

    @Override // k.m
    public final o a(int i, int i2, int i3, CharSequence charSequence) {
        int size = this.f2830f.size() + 1;
        int i4 = this.f524A;
        if (size <= i4) {
            w();
            o oVarA = super.a(i, i2, i3, charSequence);
            oVarA.f(true);
            v();
            return oVarA;
        }
        String simpleName = this.f525z.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + i4 + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // k.m, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f525z.getSimpleName().concat(" does not support submenus"));
    }
}
