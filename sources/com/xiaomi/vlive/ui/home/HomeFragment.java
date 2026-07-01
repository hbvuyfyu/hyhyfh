package com.xiaomi.vlive.ui.home;

import C.j;
import U.t;
import U.v;
import Y.AbstractComponentCallbacksC0051x;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.B;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import c0.e;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.license.HomeInfoLoader;
import com.xiaomi.vlive.ui.home.HomeFragment;
import com.xver.app.R;
import g.AbstractActivityC0141i;
import g1.c;
import l.AbstractC0266z;
import q1.b;
import q1.d;
import q1.i;

/* JADX INFO: loaded from: classes.dex */
public class HomeFragment extends AbstractComponentCallbacksC0051x {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public j f2149W;

    @Override // Y.AbstractComponentCallbacksC0051x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        V vC = c();
        T tI = i();
        e eVarA = a();
        d.e(tI, "factory");
        v vVar = new v(vC, tI, eVarA);
        b bVarA = i.a(c.class);
        String strS = t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        int i = R.id.contact;
        TextView textView = (TextView) AbstractC0266z.i(viewInflate, R.id.contact);
        if (textView != null) {
            i = R.id.notice;
            TextView textView2 = (TextView) AbstractC0266z.i(viewInflate, R.id.notice);
            if (textView2 != null) {
                i = R.id.textView;
                if (((TextView) AbstractC0266z.i(viewInflate, R.id.textView)) != null) {
                    i = R.id.textView3;
                    if (((TextView) AbstractC0266z.i(viewInflate, R.id.textView3)) != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        this.f2149W = new j(constraintLayout, textView, textView2);
                        AbstractActivityC0141i abstractActivityC0141iG = G();
                        HomeInfoLoader.load(abstractActivityC0141iG);
                        App app = (App) abstractActivityC0141iG.getApplication();
                        final int i2 = 0;
                        app.h.d(l(), new B(this) { // from class: g1.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HomeFragment f2558b;

                            {
                                this.f2558b = this;
                            }

                            @Override // androidx.lifecycle.B
                            public final void a(Object obj) {
                                String str = (String) obj;
                                switch (i2) {
                                    case 0:
                                        HomeFragment homeFragment = this.f2558b;
                                        ((TextView) homeFragment.f2149W.f48b).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment.f2149W.f48b).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                    default:
                                        HomeFragment homeFragment2 = this.f2558b;
                                        ((TextView) homeFragment2.f2149W.f49c).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment2.f2149W.f49c).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                }
                            }
                        });
                        final int i3 = 1;
                        app.i.d(l(), new B(this) { // from class: g1.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HomeFragment f2558b;

                            {
                                this.f2558b = this;
                            }

                            @Override // androidx.lifecycle.B
                            public final void a(Object obj) {
                                String str = (String) obj;
                                switch (i3) {
                                    case 0:
                                        HomeFragment homeFragment = this.f2558b;
                                        ((TextView) homeFragment.f2149W.f48b).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment.f2149W.f48b).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                    default:
                                        HomeFragment homeFragment2 = this.f2558b;
                                        ((TextView) homeFragment2.f2149W.f49c).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment2.f2149W.f49c).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                }
                            }
                        });
                        return constraintLayout;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final void v() {
        this.f1153D = true;
        this.f2149W = null;
    }
}
