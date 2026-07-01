package h0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import f0.v;

/* JADX INFO: loaded from: classes.dex */
public final class k extends v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2584g;

    @Override // f0.v
    public final void e(Context context, AttributeSet attributeSet) {
        super.e(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, n.f2589b);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.f2584g = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // f0.v
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof k) && super.equals(obj) && q1.d.a(this.f2584g, ((k) obj).f2584g);
    }

    @Override // f0.v
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f2584g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // f0.v
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" class=");
        String str = this.f2584g;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
