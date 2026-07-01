package O0;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import g.C0137e;
import j.AbstractC0151a;
import k.o;
import l.C0212W0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f527b;

    public /* synthetic */ e(int i, Object obj) {
        this.f526a = i;
        this.f527b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f526a) {
            case 0:
                o itemData = ((c) view).getItemData();
                C0.b bVar = (C0.b) this.f527b;
                if (!bVar.f533E.q(itemData, bVar.f532D, 0)) {
                    itemData.setChecked(true);
                }
                break;
            case 1:
                com.google.android.material.datepicker.j jVar = (com.google.android.material.datepicker.j) this.f527b;
                int i = jVar.f1889a0;
                if (i == 2) {
                    jVar.M(1);
                } else if (i == 1) {
                    jVar.M(2);
                }
                break;
            case 2:
                C0137e c0137e = (C0137e) this.f527b;
                Button button = c0137e.f2502f;
                c0137e.f2516v.obtainMessage(1, c0137e.f2499b).sendToTarget();
                break;
            case 3:
                ((AbstractC0151a) this.f527b).a();
                break;
            default:
                C0212W0 c0212w0 = ((Toolbar) this.f527b).f1417L;
                o oVar = c0212w0 == null ? null : c0212w0.f3016b;
                if (oVar != null) {
                    oVar.collapseActionView();
                }
                break;
        }
    }
}
