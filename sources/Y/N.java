package Y;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new G0.b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f972b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f971a);
        parcel.writeInt(this.f972b);
    }
}
