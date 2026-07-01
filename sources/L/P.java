package L;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class P implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0017s f298a;

    public P(InterfaceC0017s interfaceC0017s) {
        this.f298a = interfaceC0017s;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0005f c0005f = new C0005f(new A0.c(contentInfo));
        C0005f c0005fA = ((R.p) this.f298a).a(view, c0005f);
        if (c0005fA == null) {
            return null;
        }
        if (c0005fA == c0005f) {
            return contentInfo;
        }
        ContentInfo contentInfoT = c0005fA.f326a.t();
        Objects.requireNonNull(contentInfoT);
        return D0.a.g(contentInfoT);
    }
}
