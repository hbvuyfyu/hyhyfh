package M;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo.CollectionItemInfo f404a;

    public j(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f404a = collectionItemInfo;
    }

    public static j a(boolean z2, int i, int i2, int i3, int i4) {
        return new j(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z2));
    }
}
