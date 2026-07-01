package g;

import b.InterfaceC0096b;
import com.xiaomi.vlive.MainActivity;

/* JADX INFO: renamed from: g.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140h implements InterfaceC0096b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2522a;

    public C0140h(MainActivity mainActivity) {
        this.f2522a = mainActivity;
    }

    @Override // b.InterfaceC0096b
    public final void a() {
        MainActivity mainActivity = this.f2522a;
        p pVarL = mainActivity.l();
        pVarL.a();
        ((C.j) mainActivity.f1258e.f49c).b("androidx:appcompat");
        pVarL.c();
    }
}
