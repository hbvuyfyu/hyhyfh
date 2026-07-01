package L;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0005f b(View view, C0005f c0005f) {
        ContentInfo contentInfoT = c0005f.f326a.t();
        Objects.requireNonNull(contentInfoT);
        ContentInfo contentInfoG = D0.a.g(contentInfoT);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? c0005f : new C0005f(new A0.c(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, InterfaceC0017s interfaceC0017s) {
        if (interfaceC0017s == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new P(interfaceC0017s));
        }
    }
}
