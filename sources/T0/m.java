package T0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t[] f708a = new t[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f709b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f710c = new Matrix[4];
    public final PointF d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f711e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f712f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f713g = new t();
    public final float[] h = new float[2];
    public final float[] i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f714j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f715k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f716l = true;

    public m() {
        for (int i = 0; i < 4; i++) {
            this.f708a[i] = new t();
            this.f709b[i] = new Matrix();
            this.f710c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(k kVar, float f2, RectF rectF, A0.c cVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        t[] tVarArr;
        int i;
        char c2;
        float[] fArr;
        float f3;
        char c3;
        int i2;
        m mVar = this;
        path.rewind();
        Path path2 = mVar.f711e;
        path2.rewind();
        Path path3 = mVar.f712f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = mVar.f710c;
            matrixArr2 = mVar.f709b;
            tVarArr = mVar.f708a;
            i = 4;
            c2 = 0;
            fArr = mVar.h;
            if (i3 >= 4) {
                break;
            }
            c cVar2 = i3 != 1 ? i3 != 2 ? i3 != 3 ? kVar.f702f : kVar.f701e : kVar.h : kVar.f703g;
            Z0.i iVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? kVar.f699b : kVar.f698a : kVar.d : kVar.f700c;
            t tVar = tVarArr[i3];
            iVar.getClass();
            iVar.z(tVar, f2, cVar2.a(rectF));
            int i4 = i3 + 1;
            float f4 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = mVar.d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f4);
            t tVar2 = tVarArr[i2];
            fArr[0] = tVar2.f729b;
            fArr[1] = tVar2.f730c;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f4);
            i3 = i4;
        }
        int i5 = 0;
        while (i5 < i) {
            t tVar3 = tVarArr[i5];
            tVar3.getClass();
            fArr[c2] = 0.0f;
            fArr[1] = tVar3.f728a;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 0) {
                path.moveTo(fArr[c2], fArr[1]);
            } else {
                path.lineTo(fArr[c2], fArr[1]);
            }
            tVarArr[i5].b(matrixArr2[i5], path);
            if (cVar != null) {
                t tVar4 = tVarArr[i5];
                Matrix matrix = matrixArr2[i5];
                g gVar = (g) cVar.f21b;
                BitSet bitSet = gVar.d;
                tVar4.getClass();
                f3 = 0.0f;
                bitSet.set(i5, (boolean) c2);
                tVar4.a(tVar4.f731e);
                gVar.f672b[i5] = new n(new ArrayList(tVar4.f733g), new Matrix(matrix));
            } else {
                f3 = 0.0f;
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            t tVar5 = tVarArr[i5];
            fArr[0] = tVar5.f729b;
            fArr[1] = tVar5.f730c;
            matrixArr2[i5].mapPoints(fArr);
            t tVar6 = tVarArr[i7];
            tVar6.getClass();
            float[] fArr2 = mVar.i;
            fArr2[0] = f3;
            fArr2[1] = tVar6.f728a;
            matrixArr2[i7].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr2;
            t[] tVarArr2 = tVarArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, f3);
            t tVar7 = tVarArr2[i5];
            fArr[0] = tVar7.f729b;
            fArr[1] = tVar7.f730c;
            matrixArr3[i5].mapPoints(fArr);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            t tVar8 = mVar.f713g;
            tVar8.d(0.0f, 270.0f, 0.0f);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? kVar.f704j : kVar.i : kVar.f706l : kVar.f705k).getClass();
            tVar8.c(fMax, 0.0f);
            Path path4 = mVar.f714j;
            path4.reset();
            tVar8.b(matrixArr[i5], path4);
            if (mVar.f716l && (mVar.b(path4, i5) || mVar.b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = tVar8.f728a;
                matrixArr[i5].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                tVar8.b(matrixArr[i5], path2);
            } else {
                tVar8.b(matrixArr[i5], path);
            }
            if (cVar != null) {
                Matrix matrix2 = matrixArr[i5];
                g gVar2 = (g) cVar.f21b;
                c3 = 0;
                gVar2.d.set(i5 + 4, false);
                tVar8.a(tVar8.f731e);
                gVar2.f673c[i5] = new n(new ArrayList(tVar8.f733g), new Matrix(matrix2));
            } else {
                c3 = 0;
            }
            c2 = c3;
            i5 = i6;
            tVarArr = tVarArr2;
            matrixArr2 = matrixArr3;
            i = 4;
            mVar = this;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.f715k;
        path2.reset();
        this.f708a[i].b(this.f709b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
