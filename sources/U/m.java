package U;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a */
    public final Context f761a;

    public m(Context context, int i) {
        switch (i) {
            case 1:
                this.f761a = context;
                break;
            default:
                this.f761a = context.getApplicationContext();
                break;
        }
    }

    @Override // U.h
    public void a(Z0.i iVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0025a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new k(this, iVar, threadPoolExecutor, 0));
    }
}
