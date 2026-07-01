package U;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public static final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f787c = 0;

    public y(v vVar, int i) {
        this.f786b = vVar;
        this.f785a = i;
    }

    public final int a(int i) {
        V.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.d;
        int i2 = iA + aVarB.f292a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final V.a b() {
        ThreadLocal threadLocal = d;
        V.a aVar = (V.a) threadLocal.get();
        if (aVar == null) {
            aVar = new V.a();
            threadLocal.set(aVar);
        }
        V.b bVar = (V.b) this.f786b.f778a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i = iA + bVar.f292a;
            int i2 = (this.f785a * 4) + ((ByteBuffer) bVar.d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) bVar.d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.d;
            aVar.d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f292a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                aVar.f293b = i4;
                aVar.f294c = ((ByteBuffer) aVar.d).getShort(i4);
                return aVar;
            }
            aVar.f292a = 0;
            aVar.f293b = 0;
            aVar.f294c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        V.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.d).getInt(iA + aVarB.f292a) : 0));
        sb.append(", codepoints:");
        V.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + aVarB2.f292a;
            i = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
