package l;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: l.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0200Q extends View.BaseSavedState {
    public static final Parcelable.Creator<C0200Q> CREATOR = new G0.b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2998a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f2998a ? (byte) 1 : (byte) 0);
    }
}
