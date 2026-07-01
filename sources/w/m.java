package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f4108n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4111c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4114g;
    public int h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4118m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4108n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f4108n.get(index)) {
                case 1:
                    this.f4109a = typedArrayObtainStyledAttributes.getFloat(index, this.f4109a);
                    break;
                case 2:
                    this.f4110b = typedArrayObtainStyledAttributes.getFloat(index, this.f4110b);
                    break;
                case 3:
                    this.f4111c = typedArrayObtainStyledAttributes.getFloat(index, this.f4111c);
                    break;
                case 4:
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                    break;
                case 5:
                    this.f4112e = typedArrayObtainStyledAttributes.getFloat(index, this.f4112e);
                    break;
                case 6:
                    this.f4113f = typedArrayObtainStyledAttributes.getDimension(index, this.f4113f);
                    break;
                case 7:
                    this.f4114g = typedArrayObtainStyledAttributes.getDimension(index, this.f4114g);
                    break;
                case 8:
                    this.i = typedArrayObtainStyledAttributes.getDimension(index, this.i);
                    break;
                case 9:
                    this.f4115j = typedArrayObtainStyledAttributes.getDimension(index, this.f4115j);
                    break;
                case 10:
                    this.f4116k = typedArrayObtainStyledAttributes.getDimension(index, this.f4116k);
                    break;
                case 11:
                    this.f4117l = true;
                    this.f4118m = typedArrayObtainStyledAttributes.getDimension(index, this.f4118m);
                    break;
                case 12:
                    this.h = n.f(typedArrayObtainStyledAttributes, index, this.h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
