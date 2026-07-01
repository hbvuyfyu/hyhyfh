package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import f.AbstractC0112a;

/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1306b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0112a.f2239t);
        this.f1306b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f1305a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
