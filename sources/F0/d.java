package F0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.xver.app.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n0.E;

/* JADX INFO: loaded from: classes.dex */
public final class d extends E {

    /* JADX INFO: renamed from: a */
    public final Paint f139a;

    /* JADX INFO: renamed from: b */
    public final List f140b;

    public d() {
        Paint paint = new Paint();
        this.f139a = paint;
        this.f140b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // n0.E
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        int iE;
        int iF;
        int iG;
        int iD;
        Paint paint = this.f139a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        Iterator it = this.f140b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).getClass();
            ThreadLocal threadLocal = D.a.f78a;
            float f2 = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f2)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f2)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f2)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f2))));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).A0()) {
                e eVar = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f1841q;
                switch (eVar.f142b) {
                    case 0:
                        iG = 0;
                        break;
                    default:
                        iG = eVar.f143c.G();
                        break;
                }
                float f3 = iG;
                e eVar2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f1841q;
                switch (eVar2.f142b) {
                    case 0:
                        iD = eVar2.f143c.f3245o;
                        break;
                    default:
                        CarouselLayoutManager carouselLayoutManager = eVar2.f143c;
                        iD = carouselLayoutManager.f3245o - carouselLayoutManager.D();
                        break;
                }
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f3, 0.0f, iD, paint);
            } else {
                canvas2 = canvas;
                e eVar3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f1841q;
                switch (eVar3.f142b) {
                    case 0:
                        iE = eVar3.f143c.E();
                        break;
                    default:
                        iE = 0;
                        break;
                }
                float f4 = iE;
                e eVar4 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f1841q;
                switch (eVar4.f142b) {
                    case 0:
                        CarouselLayoutManager carouselLayoutManager2 = eVar4.f143c;
                        iF = carouselLayoutManager2.f3244n - carouselLayoutManager2.F();
                        break;
                    default:
                        iF = eVar4.f143c.f3244n;
                        break;
                }
                canvas2.drawLine(f4, 0.0f, iF, 0.0f, paint);
            }
            canvas = canvas2;
        }
    }
}
