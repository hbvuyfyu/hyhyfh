package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: w.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0364g {

    /* JADX INFO: renamed from: a */
    public final float f4017a;

    /* JADX INFO: renamed from: b */
    public final float f4018b;

    /* JADX INFO: renamed from: c */
    public final float f4019c;
    public final float d;

    /* JADX INFO: renamed from: e */
    public final int f4020e;

    public C0364g(Context context, XmlResourceParser xmlResourceParser) {
        this.f4017a = Float.NaN;
        this.f4018b = Float.NaN;
        this.f4019c = Float.NaN;
        this.d = Float.NaN;
        this.f4020e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f4131j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4020e);
                this.f4020e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == 2) {
                this.f4018b = typedArrayObtainStyledAttributes.getDimension(index, this.f4018b);
            } else if (index == 3) {
                this.f4019c = typedArrayObtainStyledAttributes.getDimension(index, this.f4019c);
            } else if (index == 4) {
                this.f4017a = typedArrayObtainStyledAttributes.getDimension(index, this.f4017a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
