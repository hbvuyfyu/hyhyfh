package h0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import f0.InterfaceC0125f;
import f0.v;

/* JADX INFO: renamed from: h0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0147b extends v implements InterfaceC0125f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2561g;

    @Override // f0.v
    public final void e(Context context, AttributeSet attributeSet) {
        super.e(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, n.f2588a);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.f2561g = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // f0.v
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof C0147b) && super.equals(obj) && q1.d.a(this.f2561g, ((C0147b) obj).f2561g);
    }

    @Override // f0.v
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f2561g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
