package com.xiaomi.vlive.license;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class UITranslator {

    public class TranslateRunnable implements Runnable {
        private Activity activity;

        public TranslateRunnable(Activity activity) {
            this.activity = activity;
        }

        private void setColorDirect(int i, int i2) {
            try {
                View viewFindViewById = this.activity.findViewById(i);
                if (viewFindViewById != null) {
                    ((TextView) viewFindViewById).setTextColor(i2);
                }
            } catch (Throwable unused) {
            }
        }

        private void setTextDirect(int i, String str) {
            try {
                View viewFindViewById = this.activity.findViewById(i);
                if (viewFindViewById != null) {
                    ((TextView) viewFindViewById).setText(str);
                }
            } catch (Throwable unused) {
            }
        }

        private void setTextSafe(int i, String str) {
            try {
                View viewFindViewById = this.activity.findViewById(i);
                if (viewFindViewById != null) {
                    viewFindViewById.getClass();
                }
            } catch (Exception unused) {
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            setTextDirect(R.id.start_hook, "REPLACE CAMERA");
            setColorDirect(R.id.start_hook, -12954280);
            setTextDirect(R.id.filetypetxt, "File path:");
            setTextDirect(R.id.file_type_mp4, "Video / Image");
            setTextDirect(R.id.file_type_rtmp, "RTMP Stream");
            setTextDirect(R.id.camera_preview, "PREVIEW");
            setTextDirect(R.id.switchfloatingwindow, "Floating window");
            setTextDirect(R.id.auto_rotate, "Image correction");
            setTextDirect(R.id.play_loop, "Loop playback");
            LicenseStatusUpdater.update(this.activity);
        }
    }

    public static void translate(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.postDelayed(new TranslateRunnable(activity), 1000L);
        decorView.postDelayed(new TranslateRunnable(activity), 3000L);
        decorView.postDelayed(new TranslateRunnable(activity), 5000L);
        decorView.postDelayed(new TranslateRunnable(activity), 8000L);
    }
}
