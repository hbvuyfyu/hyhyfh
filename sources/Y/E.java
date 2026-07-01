package Y;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: loaded from: classes.dex */
public final class E implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f955a;

    public E(S s2) {
        this.f955a = s2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        Y yF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        S s2 = this.f955a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, s2);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, X.a.f942a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = AbstractComponentCallbacksC0051x.class.isAssignableFrom(K.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051xB = resourceId != -1 ? s2.B(resourceId) : null;
                    if (abstractComponentCallbacksC0051xB == null && string != null) {
                        abstractComponentCallbacksC0051xB = s2.C(string);
                    }
                    if (abstractComponentCallbacksC0051xB == null && id != -1) {
                        abstractComponentCallbacksC0051xB = s2.B(id);
                    }
                    if (abstractComponentCallbacksC0051xB == null) {
                        K kE = s2.E();
                        context.getClassLoader();
                        abstractComponentCallbacksC0051xB = kE.a(attributeValue);
                        abstractComponentCallbacksC0051xB.f1180n = true;
                        abstractComponentCallbacksC0051xB.f1189w = resourceId != 0 ? resourceId : id;
                        abstractComponentCallbacksC0051xB.f1190x = id;
                        abstractComponentCallbacksC0051xB.f1191y = string;
                        abstractComponentCallbacksC0051xB.f1181o = true;
                        abstractComponentCallbacksC0051xB.f1185s = s2;
                        B b2 = s2.f1009u;
                        abstractComponentCallbacksC0051xB.f1186t = b2;
                        abstractComponentCallbacksC0051xB.y(b2.f947f, attributeSet, abstractComponentCallbacksC0051xB.f1171b);
                        yF = s2.a(abstractComponentCallbacksC0051xB);
                        if (S.H(2)) {
                            Log.v("FragmentManager", "Fragment " + abstractComponentCallbacksC0051xB + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (abstractComponentCallbacksC0051xB.f1181o) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        abstractComponentCallbacksC0051xB.f1181o = true;
                        abstractComponentCallbacksC0051xB.f1185s = s2;
                        B b3 = s2.f1009u;
                        abstractComponentCallbacksC0051xB.f1186t = b3;
                        abstractComponentCallbacksC0051xB.y(b3.f947f, attributeSet, abstractComponentCallbacksC0051xB.f1171b);
                        yF = s2.f(abstractComponentCallbacksC0051xB);
                        if (S.H(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + abstractComponentCallbacksC0051xB + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    Z.c cVar = Z.d.f1205a;
                    Z.d.b(new Z.a(abstractComponentCallbacksC0051xB, "Attempting to use <fragment> tag to add fragment " + abstractComponentCallbacksC0051xB + " to container " + viewGroup));
                    Z.d.a(abstractComponentCallbacksC0051xB).getClass();
                    abstractComponentCallbacksC0051xB.f1154E = viewGroup;
                    yF.k();
                    yF.j();
                    View view2 = abstractComponentCallbacksC0051xB.f1155F;
                    if (view2 == null) {
                        throw new IllegalStateException(D.f.d("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (abstractComponentCallbacksC0051xB.f1155F.getTag() == null) {
                        abstractComponentCallbacksC0051xB.f1155F.setTag(string);
                    }
                    abstractComponentCallbacksC0051xB.f1155F.addOnAttachStateChangeListener(new D(this, yF));
                    return abstractComponentCallbacksC0051xB.f1155F;
                }
            }
        }
        return null;
    }
}
