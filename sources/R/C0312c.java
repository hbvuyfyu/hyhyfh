package r;

import C.j;
import L.C0011l;
import java.util.Arrays;
import t.C0320c;

/* JADX INFO: renamed from: r.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0312c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f3543q;
    public final C0313d d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0011l f3553m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0311b f3556p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3544a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3545b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3546c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3547e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3548f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3550j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3551k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3552l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0315f[] f3554n = new C0315f[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3555o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0311b[] f3549g = new C0311b[32];

    public C0312c() {
        s();
        C0011l c0011l = new C0011l();
        c0011l.f349b = new K.b();
        c0011l.f350c = new K.b();
        c0011l.d = new C0315f[32];
        this.f3553m = c0011l;
        C0313d c0313d = new C0313d(c0011l);
        c0313d.f3557f = new C0315f[128];
        c0313d.f3558g = new C0315f[128];
        c0313d.h = 0;
        c0313d.i = new j(c0313d);
        this.d = c0313d;
        this.f3556p = new C0311b(c0011l);
    }

    public static int n(Object obj) {
        C0315f c0315f = ((C0320c) obj).i;
        if (c0315f != null) {
            return (int) (c0315f.f3563e + 0.5f);
        }
        return 0;
    }

    public final C0315f a(int i) {
        K.b bVar = (K.b) this.f3553m.f350c;
        int i2 = bVar.f288b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = bVar.f287a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            bVar.f288b = i3;
            obj = obj2;
        }
        C0315f c0315f = (C0315f) obj;
        if (c0315f == null) {
            c0315f = new C0315f(i);
            c0315f.f3568l = i;
        } else {
            c0315f.c();
            c0315f.f3568l = i;
        }
        int i4 = this.f3555o;
        int i5 = this.f3544a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.f3544a = i6;
            this.f3554n = (C0315f[]) Arrays.copyOf(this.f3554n, i6);
        }
        C0315f[] c0315fArr = this.f3554n;
        int i7 = this.f3555o;
        this.f3555o = i7 + 1;
        c0315fArr[i7] = c0315f;
        return c0315f;
    }

    public final void b(C0315f c0315f, C0315f c0315f2, int i, float f2, C0315f c0315f3, C0315f c0315f4, int i2, int i3) {
        C0311b c0311bL = l();
        if (c0315f2 == c0315f3) {
            c0311bL.d.g(c0315f, 1.0f);
            c0311bL.d.g(c0315f4, 1.0f);
            c0311bL.d.g(c0315f2, -2.0f);
        } else if (f2 == 0.5f) {
            c0311bL.d.g(c0315f, 1.0f);
            c0311bL.d.g(c0315f2, -1.0f);
            c0311bL.d.g(c0315f3, -1.0f);
            c0311bL.d.g(c0315f4, 1.0f);
            if (i > 0 || i2 > 0) {
                c0311bL.f3540b = (-i) + i2;
            }
        } else if (f2 <= 0.0f) {
            c0311bL.d.g(c0315f, -1.0f);
            c0311bL.d.g(c0315f2, 1.0f);
            c0311bL.f3540b = i;
        } else if (f2 >= 1.0f) {
            c0311bL.d.g(c0315f4, -1.0f);
            c0311bL.d.g(c0315f3, 1.0f);
            c0311bL.f3540b = -i2;
        } else {
            float f3 = 1.0f - f2;
            c0311bL.d.g(c0315f, f3 * 1.0f);
            c0311bL.d.g(c0315f2, f3 * (-1.0f));
            c0311bL.d.g(c0315f3, (-1.0f) * f2);
            c0311bL.d.g(c0315f4, 1.0f * f2);
            if (i > 0 || i2 > 0) {
                c0311bL.f3540b = (i2 * f2) + ((-i) * f3);
            }
        }
        if (i3 != 8) {
            c0311bL.a(this, i3);
        }
        c(c0311bL);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(r.C0311b r18) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C0312c.c(r.b):void");
    }

    public final void d(C0315f c0315f, int i) {
        int i2 = c0315f.f3562c;
        if (i2 == -1) {
            c0315f.d(this, i);
            for (int i3 = 0; i3 < this.f3546c + 1; i3++) {
                C0315f c0315f2 = ((C0315f[]) this.f3553m.d)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C0311b c0311bL = l();
            c0311bL.f3539a = c0315f;
            float f2 = i;
            c0315f.f3563e = f2;
            c0311bL.f3540b = f2;
            c0311bL.f3542e = true;
            c(c0311bL);
            return;
        }
        C0311b c0311b = this.f3549g[i2];
        if (c0311b.f3542e) {
            c0311b.f3540b = i;
            return;
        }
        if (c0311b.d.d() == 0) {
            c0311b.f3542e = true;
            c0311b.f3540b = i;
            return;
        }
        C0311b c0311bL2 = l();
        if (i < 0) {
            c0311bL2.f3540b = i * (-1);
            c0311bL2.d.g(c0315f, 1.0f);
        } else {
            c0311bL2.f3540b = i;
            c0311bL2.d.g(c0315f, -1.0f);
        }
        c(c0311bL2);
    }

    public final void e(C0315f c0315f, C0315f c0315f2, int i, int i2) {
        if (i2 == 8 && c0315f2.f3564f && c0315f.f3562c == -1) {
            c0315f.d(this, c0315f2.f3563e + i);
            return;
        }
        C0311b c0311bL = l();
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            c0311bL.f3540b = i;
        }
        if (z2) {
            c0311bL.d.g(c0315f, 1.0f);
            c0311bL.d.g(c0315f2, -1.0f);
        } else {
            c0311bL.d.g(c0315f, -1.0f);
            c0311bL.d.g(c0315f2, 1.0f);
        }
        if (i2 != 8) {
            c0311bL.a(this, i2);
        }
        c(c0311bL);
    }

    public final void f(C0315f c0315f, C0315f c0315f2, int i, int i2) {
        C0311b c0311bL = l();
        C0315f c0315fM = m();
        c0315fM.d = 0;
        c0311bL.b(c0315f, c0315f2, c0315fM, i);
        if (i2 != 8) {
            c0311bL.d.g(j(i2), (int) (c0311bL.d.c(c0315fM) * (-1.0f)));
        }
        c(c0311bL);
    }

    public final void g(C0315f c0315f, C0315f c0315f2, int i, int i2) {
        C0311b c0311bL = l();
        C0315f c0315fM = m();
        c0315fM.d = 0;
        c0311bL.c(c0315f, c0315f2, c0315fM, i);
        if (i2 != 8) {
            c0311bL.d.g(j(i2), (int) (c0311bL.d.c(c0315fM) * (-1.0f)));
        }
        c(c0311bL);
    }

    public final void h(C0311b c0311b) {
        int i;
        if (c0311b.f3542e) {
            c0311b.f3539a.d(this, c0311b.f3540b);
        } else {
            C0311b[] c0311bArr = this.f3549g;
            int i2 = this.f3551k;
            c0311bArr[i2] = c0311b;
            C0315f c0315f = c0311b.f3539a;
            c0315f.f3562c = i2;
            this.f3551k = i2 + 1;
            c0315f.e(this, c0311b);
        }
        if (this.f3545b) {
            int i3 = 0;
            while (i3 < this.f3551k) {
                if (this.f3549g[i3] == null) {
                    System.out.println("WTF");
                }
                C0311b c0311b2 = this.f3549g[i3];
                if (c0311b2 != null && c0311b2.f3542e) {
                    c0311b2.f3539a.d(this, c0311b2.f3540b);
                    ((K.b) this.f3553m.f349b).b(c0311b2);
                    this.f3549g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f3551k;
                        if (i4 >= i) {
                            break;
                        }
                        C0311b[] c0311bArr2 = this.f3549g;
                        int i6 = i4 - 1;
                        C0311b c0311b3 = c0311bArr2[i4];
                        c0311bArr2[i6] = c0311b3;
                        C0315f c0315f2 = c0311b3.f3539a;
                        if (c0315f2.f3562c == i4) {
                            c0315f2.f3562c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f3549g[i5] = null;
                    }
                    this.f3551k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f3545b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.f3551k; i++) {
            C0311b c0311b = this.f3549g[i];
            c0311b.f3539a.f3563e = c0311b.f3540b;
        }
    }

    public final C0315f j(int i) {
        if (this.f3550j + 1 >= this.f3548f) {
            o();
        }
        C0315f c0315fA = a(4);
        int i2 = this.f3546c + 1;
        this.f3546c = i2;
        this.f3550j++;
        c0315fA.f3561b = i2;
        c0315fA.d = i;
        ((C0315f[]) this.f3553m.d)[i2] = c0315fA;
        C0313d c0313d = this.d;
        c0313d.i.f48b = c0315fA;
        float[] fArr = c0315fA.h;
        Arrays.fill(fArr, 0.0f);
        fArr[c0315fA.d] = 1.0f;
        c0313d.j(c0315fA);
        return c0315fA;
    }

    public final C0315f k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f3550j + 1 >= this.f3548f) {
            o();
        }
        if (!(obj instanceof C0320c)) {
            return null;
        }
        C0320c c0320c = (C0320c) obj;
        C0315f c0315f = c0320c.i;
        if (c0315f == null) {
            c0320c.k();
            c0315f = c0320c.i;
        }
        int i = c0315f.f3561b;
        C0011l c0011l = this.f3553m;
        if (i != -1 && i <= this.f3546c && ((C0315f[]) c0011l.d)[i] != null) {
            return c0315f;
        }
        if (i != -1) {
            c0315f.c();
        }
        int i2 = this.f3546c + 1;
        this.f3546c = i2;
        this.f3550j++;
        c0315f.f3561b = i2;
        c0315f.f3568l = 1;
        ((C0315f[]) c0011l.d)[i2] = c0315f;
        return c0315f;
    }

    public final C0311b l() {
        Object obj;
        C0011l c0011l = this.f3553m;
        K.b bVar = (K.b) c0011l.f349b;
        int i = bVar.f288b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = bVar.f287a;
            obj = objArr[i2];
            objArr[i2] = null;
            bVar.f288b = i2;
        } else {
            obj = null;
        }
        C0311b c0311b = (C0311b) obj;
        if (c0311b == null) {
            return new C0311b(c0011l);
        }
        c0311b.f3539a = null;
        c0311b.d.b();
        c0311b.f3540b = 0.0f;
        c0311b.f3542e = false;
        return c0311b;
    }

    public final C0315f m() {
        if (this.f3550j + 1 >= this.f3548f) {
            o();
        }
        C0315f c0315fA = a(3);
        int i = this.f3546c + 1;
        this.f3546c = i;
        this.f3550j++;
        c0315fA.f3561b = i;
        ((C0315f[]) this.f3553m.d)[i] = c0315fA;
        return c0315fA;
    }

    public final void o() {
        int i = this.f3547e * 2;
        this.f3547e = i;
        this.f3549g = (C0311b[]) Arrays.copyOf(this.f3549g, i);
        C0011l c0011l = this.f3553m;
        c0011l.d = (C0315f[]) Arrays.copyOf((C0315f[]) c0011l.d, this.f3547e);
        int i2 = this.f3547e;
        this.i = new boolean[i2];
        this.f3548f = i2;
        this.f3552l = i2;
    }

    public final void p() {
        C0313d c0313d = this.d;
        if (c0313d.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(c0313d);
            return;
        }
        for (int i = 0; i < this.f3551k; i++) {
            if (!this.f3549g[i].f3542e) {
                q(c0313d);
                return;
            }
        }
        i();
    }

    public final void q(C0313d c0313d) {
        int i = 0;
        while (true) {
            if (i >= this.f3551k) {
                break;
            }
            C0311b c0311b = this.f3549g[i];
            int i2 = 1;
            if (c0311b.f3539a.f3568l != 1) {
                float f2 = 0.0f;
                if (c0311b.f3540b < 0.0f) {
                    boolean z2 = false;
                    int i3 = 0;
                    while (!z2) {
                        i3 += i2;
                        float f3 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.f3551k) {
                            C0311b c0311b2 = this.f3549g[i6];
                            if (c0311b2.f3539a.f3568l != i2 && !c0311b2.f3542e && c0311b2.f3540b < f2) {
                                int iD = c0311b2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    C0315f c0315fE = c0311b2.d.e(i8);
                                    float fC = c0311b2.d.c(c0315fE);
                                    if (fC > f2) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = c0315fE.f3565g[i9] / fC;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = c0315fE.f3561b;
                                                i4 = i6;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f2 = 0.0f;
                                }
                            }
                            i6++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            C0311b c0311b3 = this.f3549g[i4];
                            c0311b3.f3539a.f3562c = -1;
                            c0311b3.g(((C0315f[]) this.f3553m.d)[i5]);
                            C0315f c0315f = c0311b3.f3539a;
                            c0315f.f3562c = i4;
                            c0315f.e(this, c0311b3);
                        } else {
                            z2 = true;
                        }
                        if (i3 > this.f3550j / 2) {
                            z2 = true;
                        }
                        f2 = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        r(c0313d);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0092 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(r.C0311b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.f3550j
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lb0
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.f3550j
            int r6 = r6 * 2
            if (r4 < r6) goto L1f
            goto Lb0
        L1f:
            r.f r6 = r1.f3539a
            if (r6 == 0) goto L29
            boolean[] r7 = r0.i
            int r6 = r6.f3561b
            r7[r6] = r5
        L29:
            boolean[] r6 = r0.i
            r.f r6 = r1.d(r6)
            if (r6 == 0) goto L3d
            boolean[] r7 = r0.i
            int r8 = r6.f3561b
            boolean r9 = r7[r8]
            if (r9 == 0) goto L3b
            goto Lb0
        L3b:
            r7[r8] = r5
        L3d:
            if (r6 == 0) goto Lac
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L45:
            int r11 = r0.f3551k
            if (r9 >= r11) goto L97
            r.b[] r11 = r0.f3549g
            r11 = r11[r9]
            r.f r12 = r11.f3539a
            int r12 = r12.f3568l
            if (r12 != r5) goto L54
            goto L92
        L54:
            boolean r12 = r11.f3542e
            if (r12 == 0) goto L59
            goto L92
        L59:
            r.a r12 = r11.d
            int r13 = r12.h
            r15 = -1
            if (r13 != r15) goto L61
            goto L7a
        L61:
            r2 = 0
        L62:
            if (r13 == r15) goto L7a
            int r5 = r12.f3532a
            if (r2 >= r5) goto L7a
            int[] r5 = r12.f3535e
            r5 = r5[r13]
            int r14 = r6.f3561b
            if (r5 != r14) goto L72
            r14 = 1
            goto L7b
        L72:
            int[] r5 = r12.f3536f
            r13 = r5[r13]
            int r2 = r2 + 1
            r5 = 1
            goto L62
        L7a:
            r14 = 0
        L7b:
            if (r14 == 0) goto L92
            r.a r2 = r11.d
            float r2 = r2.c(r6)
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L92
            float r5 = r11.f3540b
            float r5 = -r5
            float r5 = r5 / r2
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L92
            r8 = r5
            r10 = r9
        L92:
            int r9 = r9 + 1
            r2 = 0
            r5 = 1
            goto L45
        L97:
            if (r10 <= r7) goto Lad
            r.b[] r2 = r0.f3549g
            r2 = r2[r10]
            r.f r5 = r2.f3539a
            r5.f3562c = r7
            r2.g(r6)
            r.f r5 = r2.f3539a
            r5.f3562c = r10
            r5.e(r0, r2)
            goto Lad
        Lac:
            r3 = 1
        Lad:
            r2 = 0
            goto L13
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C0312c.r(r.b):void");
    }

    public final void s() {
        for (int i = 0; i < this.f3551k; i++) {
            C0311b c0311b = this.f3549g[i];
            if (c0311b != null) {
                ((K.b) this.f3553m.f349b).b(c0311b);
            }
            this.f3549g[i] = null;
        }
    }

    public final void t() {
        C0011l c0011l;
        int i = 0;
        while (true) {
            c0011l = this.f3553m;
            C0315f[] c0315fArr = (C0315f[]) c0011l.d;
            if (i >= c0315fArr.length) {
                break;
            }
            C0315f c0315f = c0315fArr[i];
            if (c0315f != null) {
                c0315f.c();
            }
            i++;
        }
        K.b bVar = (K.b) c0011l.f350c;
        C0315f[] c0315fArr2 = this.f3554n;
        int length = this.f3555o;
        bVar.getClass();
        if (length > c0315fArr2.length) {
            length = c0315fArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            C0315f c0315f2 = c0315fArr2[i2];
            int i3 = bVar.f288b;
            Object[] objArr = bVar.f287a;
            if (i3 < objArr.length) {
                objArr[i3] = c0315f2;
                bVar.f288b = i3 + 1;
            }
        }
        this.f3555o = 0;
        Arrays.fill((C0315f[]) c0011l.d, (Object) null);
        this.f3546c = 0;
        C0313d c0313d = this.d;
        c0313d.h = 0;
        c0313d.f3540b = 0.0f;
        this.f3550j = 1;
        for (int i4 = 0; i4 < this.f3551k; i4++) {
            C0311b c0311b = this.f3549g[i4];
        }
        s();
        this.f3551k = 0;
        this.f3556p = new C0311b(c0011l);
    }
}
