package W0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class C extends S.b {
    public static final Parcelable.Creator<C> CREATOR = new D0.g(7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f825c;
    public boolean d;

    public C(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f825c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f825c) + "}";
    }

    @Override // S.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.f825c, parcel, i);
        parcel.writeInt(this.d ? 1 : 0);
    }
}
