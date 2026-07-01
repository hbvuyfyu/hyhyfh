package l0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3200c;
    public final long d;

    public i(int i, int i2, long j2, long j3) {
        this.f3198a = i;
        this.f3199b = i2;
        this.f3200c = j2;
        this.d = j3;
    }

    public static i a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            i iVar = new i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return iVar;
        } finally {
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f3198a);
            dataOutputStream.writeInt(this.f3199b);
            dataOutputStream.writeLong(this.f3200c);
            dataOutputStream.writeLong(this.d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f3199b == iVar.f3199b && this.f3200c == iVar.f3200c && this.f3198a == iVar.f3198a && this.d == iVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3199b), Long.valueOf(this.f3200c), Integer.valueOf(this.f3198a), Long.valueOf(this.d));
    }
}
