package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4107c;
    public float d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4130g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.f4107c = typedArrayObtainStyledAttributes.getFloat(index, this.f4107c);
            } else if (index == 0) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.f4105a);
                this.f4105a = i2;
                this.f4105a = n.d[i2];
            } else if (index == 4) {
                this.f4106b = typedArrayObtainStyledAttributes.getInt(index, this.f4106b);
            } else if (index == 3) {
                this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
