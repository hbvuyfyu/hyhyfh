package B0;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import z0.C0380a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26b;

    public /* synthetic */ a(int i, Object obj) {
        this.f25a = i;
        this.f26b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C0380a c0380a;
        switch (this.f25a) {
            case 0:
                throw null;
            default:
                C0.a aVar = (C0.a) this.f26b;
                ImageView imageView = aVar.f511n;
                if (imageView.getVisibility() != 0 || (c0380a = aVar.f500F) == null) {
                    return;
                }
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                c0380a.setBounds(rect);
                c0380a.h(imageView, null);
                return;
        }
    }
}
