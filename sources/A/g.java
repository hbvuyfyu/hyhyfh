package A;

import android.app.Notification;
import android.app.Service;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Service f2a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f5e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f6f;
    public Bundle h;
    public final String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Notification f9k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7g = true;

    public g(Service service, String str) {
        Notification notification = new Notification();
        this.f9k = notification;
        this.f2a = service;
        this.i = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f10l = new ArrayList();
        this.f8j = true;
    }

    public static CharSequence b(String str) {
        return str.length() > 5120 ? str.subSequence(0, 5120) : str;
    }

    public final Notification a() {
        new ArrayList();
        Bundle bundle = new Bundle();
        Service service = this.f2a;
        String str = this.i;
        Notification.Builder builderA = l.a(service, str);
        Notification notification = this.f9k;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f5e).setContentText(this.f6f).setContentInfo(null).setContentIntent(null).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        j.b(builderA, null);
        builderA.setSubText(null).setUsesChronometer(false).setPriority(0);
        Iterator it = this.f3b.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        Bundle bundle2 = this.h;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        builderA.setShowWhen(this.f7g);
        h.i(builderA, false);
        h.g(builderA, null);
        h.j(builderA, null);
        h.h(builderA, false);
        i.b(builderA, null);
        i.c(builderA, 0);
        i.f(builderA, 0);
        i.d(builderA, null);
        i.e(builderA, notification.sound, notification.audioAttributes);
        ArrayList arrayList = this.f10l;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                i.a(builderA, (String) it2.next());
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2.size() > 0) {
            if (this.h == null) {
                this.h = new Bundle();
            }
            Bundle bundle3 = this.h.getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (arrayList2.size() > 0) {
                Integer.toString(0);
                if (arrayList2.get(0) != null) {
                    throw new ClassCastException();
                }
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (this.h == null) {
                this.h = new Bundle();
            }
            this.h.putBundle("android.car.EXTENSIONS", bundle3);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
        }
        builderA.setExtras(this.h);
        k.e(builderA, null);
        l.b(builderA, 0);
        l.e(builderA, null);
        l.f(builderA, null);
        l.g(builderA, 0L);
        l.d(builderA, 0);
        if (!TextUtils.isEmpty(str)) {
            builderA.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it3 = this.f4c.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            throw new ClassCastException();
        }
        m.a(builderA, this.f8j);
        m.b(builderA, null);
        return builderA.build();
    }
}
