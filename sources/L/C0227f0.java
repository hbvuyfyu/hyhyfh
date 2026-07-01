package l;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: l.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0227f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3058a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3059b = -1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3060c = -1.0f;
    public float d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3061e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3062f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f3063g;
    public final Context h;

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public C0227f0(TextView textView) {
        this.f3063g = textView;
        this.h = textView.getContext();
        new C0223d0();
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public final boolean b() {
        return !(this.f3063g instanceof C0262x);
    }
}
