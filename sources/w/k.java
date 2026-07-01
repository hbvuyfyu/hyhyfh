package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import s.AbstractC0316a;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f4098j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4101c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4104g;
    public String h;
    public int i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4098j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4129f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f4098j.get(index)) {
                case 1:
                    this.f4102e = typedArrayObtainStyledAttributes.getFloat(index, this.f4102e);
                    break;
                case 2:
                    this.f4101c = typedArrayObtainStyledAttributes.getInt(index, this.f4101c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = AbstractC0316a.f3569a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f4099a = n.f(typedArrayObtainStyledAttributes, index, this.f4099a);
                    break;
                case 6:
                    this.f4100b = typedArrayObtainStyledAttributes.getInteger(index, this.f4100b);
                    break;
                case 7:
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                    break;
                case 8:
                    this.f4104g = typedArrayObtainStyledAttributes.getInteger(index, this.f4104g);
                    break;
                case 9:
                    this.f4103f = typedArrayObtainStyledAttributes.getFloat(index, this.f4103f);
                    break;
                case 10:
                    int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        this.i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i2 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.h = string;
                        if (string.indexOf("/") > 0) {
                            this.i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
