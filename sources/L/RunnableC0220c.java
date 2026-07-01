package l;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: l.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0220c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f3056b;

    public /* synthetic */ RunnableC0220c(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f3055a = i;
        this.f3056b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3055a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f3056b;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f1379w = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f1380x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3056b;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f1379w = actionBarOverlayLayout2.d.animate().translationY(-actionBarOverlayLayout2.d.getHeight()).setListener(actionBarOverlayLayout2.f1380x);
                break;
        }
    }
}
