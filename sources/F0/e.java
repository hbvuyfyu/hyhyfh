package F0;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a */
    public final int f141a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f142b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CarouselLayoutManager f143c;

    public e(int i) {
        this.f141a = i;
    }

    public final int a() {
        switch (this.f142b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f143c;
                if (carouselLayoutManager.B0()) {
                    return carouselLayoutManager.f3244n;
                }
                return 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(CarouselLayoutManager carouselLayoutManager, int i) {
        this(1);
        this.f142b = i;
        switch (i) {
            case 1:
                this.f143c = carouselLayoutManager;
                this(0);
                break;
            default:
                this.f143c = carouselLayoutManager;
                break;
        }
    }
}
