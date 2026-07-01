package k1;

import L.D;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends D implements Iterator, r1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2897e;

    public a(c cVar, int i) {
        this.f2897e = i;
        q1.d.e(cVar, "map");
        this.d = cVar;
        this.f293b = -1;
        this.f294c = cVar.h;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2897e) {
            case 0:
                b();
                int i = this.f292a;
                c cVar = (c) this.d;
                if (i >= cVar.f2905f) {
                    throw new NoSuchElementException();
                }
                this.f292a = i + 1;
                this.f293b = i;
                b bVar = new b(cVar, i);
                e();
                return bVar;
            case 1:
                b();
                int i2 = this.f292a;
                c cVar2 = (c) this.d;
                if (i2 >= cVar2.f2905f) {
                    throw new NoSuchElementException();
                }
                this.f292a = i2 + 1;
                this.f293b = i2;
                Object obj = cVar2.f2901a[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.f292a;
                c cVar3 = (c) this.d;
                if (i3 >= cVar3.f2905f) {
                    throw new NoSuchElementException();
                }
                this.f292a = i3 + 1;
                this.f293b = i3;
                Object[] objArr = cVar3.f2902b;
                q1.d.b(objArr);
                Object obj2 = objArr[this.f293b];
                e();
                return obj2;
        }
    }
}
