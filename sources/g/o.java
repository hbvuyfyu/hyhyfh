package g;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
