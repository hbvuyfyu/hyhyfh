package l;

import L.C0003d;
import L.InterfaceC0002c;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: l.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0182H {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0002c cVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                cVar = new A0.c(clipData, 3);
            } else {
                C0003d c0003d = new C0003d();
                c0003d.f317b = clipData;
                c0003d.f318c = 3;
                cVar = c0003d;
            }
            L.S.e(textView, cVar.k());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0002c cVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            cVar = new A0.c(clipData, 3);
        } else {
            C0003d c0003d = new C0003d();
            c0003d.f317b = clipData;
            c0003d.f318c = 3;
            cVar = c0003d;
        }
        L.S.e(view, cVar.k());
        return true;
    }
}
