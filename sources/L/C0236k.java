package l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: l.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0236k implements Parcelable {
    public static final Parcelable.Creator<C0236k> CREATOR = new G0.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3072a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3072a);
    }
}
