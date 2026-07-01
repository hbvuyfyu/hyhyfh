package C;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f27a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f30e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f31f;

    public a(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f27a = f2;
        this.f28b = f3;
        this.f29c = f4;
        this.d = f5;
        this.f30e = f6;
        this.f31f = f7;
    }

    public static a a(int i) {
        s sVar = s.f64k;
        float fE = b.e(Color.red(i));
        float fE2 = b.e(Color.green(i));
        float fE3 = b.e(Color.blue(i));
        float[][] fArr = b.d;
        float[] fArr2 = fArr[0];
        float f2 = (fArr2[2] * fE3) + (fArr2[1] * fE2) + (fArr2[0] * fE);
        float[] fArr3 = fArr[1];
        float f3 = (fArr3[2] * fE3) + (fArr3[1] * fE2) + (fArr3[0] * fE);
        float[] fArr4 = fArr[2];
        float f4 = (fE3 * fArr4[2]) + (fE2 * fArr4[1]) + (fE * fArr4[0]);
        float[][] fArr5 = b.f32a;
        float[] fArr6 = fArr5[0];
        float f5 = (fArr6[2] * f4) + (fArr6[1] * f3) + (fArr6[0] * f2);
        float[] fArr7 = fArr5[1];
        float f6 = (fArr7[2] * f4) + (fArr7[1] * f3) + (fArr7[0] * f2);
        float[] fArr8 = fArr5[2];
        float f7 = (f4 * fArr8[2]) + (f3 * fArr8[1]) + (f2 * fArr8[0]);
        float[] fArr9 = sVar.f70g;
        float f8 = fArr9[0] * f5;
        float f9 = fArr9[1] * f6;
        float f10 = fArr9[2] * f7;
        float fAbs = Math.abs(f8);
        float f11 = sVar.h;
        float fPow = (float) Math.pow(((double) (fAbs * f11)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f9) * f11)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f10) * f11)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f8) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f9) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f10) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f12 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f13 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f14 = fSignum2 * 20.0f;
        float f15 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f14)) / 20.0f;
        float f16 = (((fSignum * 40.0f) + f14) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f17 = fAtan2;
        float f18 = (3.1415927f * f17) / 180.0f;
        float f19 = f16 * sVar.f66b;
        float f20 = sVar.f65a;
        float f21 = sVar.d;
        float fPow4 = ((float) Math.pow(f19 / f20, sVar.f71j * f21)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f22 = f20 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, sVar.f69f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f17) < 20.14d ? f17 + 360.0f : f17)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * sVar.f68e) * sVar.f67c) * ((float) Math.sqrt((f13 * f13) + (f12 * f12)))) / (f15 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f23 = sVar.i * fPow5;
        Math.sqrt((r3 * f21) / f22);
        float f24 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f23 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f18;
        return new a(f17, fPow5, fPow4, f24, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static a b(float f2, float f3, float f4) {
        s sVar = s.f64k;
        float f5 = sVar.d;
        Math.sqrt(((double) f2) / 100.0d);
        float f6 = sVar.f65a + 4.0f;
        float f7 = sVar.i * f3;
        Math.sqrt(((f3 / ((float) Math.sqrt(r1))) * sVar.d) / f6);
        float f8 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((((double) f7) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f4) / 180.0f;
        return new a(f4, f3, f2, f8, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(C.s r20) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C.a.c(C.s):int");
    }
}
