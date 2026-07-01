package T0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r {
    public static final RectF h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f721c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f724g;

    public p(float f2, float f3, float f4, float f5) {
        this.f720b = f2;
        this.f721c = f3;
        this.d = f4;
        this.f722e = f5;
    }

    @Override // T0.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f727a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = h;
        rectF.set(this.f720b, this.f721c, this.d, this.f722e);
        path.arcTo(rectF, this.f723f, this.f724g, false);
        path.transform(matrix);
    }
}
