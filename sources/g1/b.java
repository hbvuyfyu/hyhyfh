package g1;

import U.t;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2559a;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2559a) {
            case 0:
                t.q("chattr -i /data/camera");
                t.q("rm -r /data/camera");
                t.q("rm -r /data/samera");
                t.g("Removed");
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
