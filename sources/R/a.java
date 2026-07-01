package R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f592c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f595g;
    public float h;
    public int i;

    public final float a(long j2) {
        if (j2 < this.f593e) {
            return 0.0f;
        }
        long j3 = this.f595g;
        if (j3 < 0 || j2 < j3) {
            return g.b((j2 - r0) / this.f590a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.h;
        return (g.b((j2 - j3) / this.i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
