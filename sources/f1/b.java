package f1;

import Y.AbstractComponentCallbacksC0051x;
import android.widget.RadioGroup;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import com.xiaomi.vlive.ui.settings.SettingsFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractComponentCallbacksC0051x f2364b;

    public /* synthetic */ b(int i, AbstractComponentCallbacksC0051x abstractComponentCallbacksC0051x) {
        this.f2363a = i;
        this.f2364b = abstractComponentCallbacksC0051x;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        switch (this.f2363a) {
            case 0:
                ControllerFragment controllerFragment = (ControllerFragment) this.f2364b;
                if (i == controllerFragment.f2123W.f2185f.getId()) {
                    controllerFragment.f2123W.h.setText("File path:");
                    controllerFragment.f2123W.f2195r.setButtonText("SELECT FILE");
                    String string = controllerFragment.f2124X.f2109a.getString("PlayFileMp4", "");
                    if (!string.isEmpty()) {
                        string = "File loaded";
                    }
                    controllerFragment.f2123W.f2188k.setText(string);
                    controllerFragment.f2124X.f2109a.edit().putInt("PlayFileType", 1).apply();
                } else if (i == controllerFragment.f2123W.f2186g.getId()) {
                    controllerFragment.f2123W.h.setText("RTMP URL:");
                    controllerFragment.f2123W.f2195r.setButtonText("Save");
                    controllerFragment.f2123W.f2188k.setText(controllerFragment.f2124X.f2109a.getString("PlayRtmpUrl", "rtmp://"));
                    controllerFragment.f2124X.f2109a.edit().putInt("PlayFileType", 2).apply();
                }
                break;
            case 1:
                ControllerFragment controllerFragment2 = (ControllerFragment) this.f2364b;
                if (i == controllerFragment2.f2123W.f2197t.getId()) {
                    controllerFragment2.f2124X.f2109a.edit().putInt("PlayAutoColor_mode", 1).apply();
                } else if (i == controllerFragment2.f2123W.f2198u.getId()) {
                    controllerFragment2.f2124X.f2109a.edit().putInt("PlayAutoColor_mode", 2).apply();
                }
                break;
            default:
                SettingsFragment settingsFragment = (SettingsFragment) this.f2364b;
                if (i == settingsFragment.f2150W.f2215o.getId()) {
                    settingsFragment.f2150W.f2222v.setText("Red = frame 1\nGreen = frame 2\nBlue = frame 3\nYellow = frame 4");
                } else if (i == settingsFragment.f2150W.f2216p.getId()) {
                    settingsFragment.f2150W.f2222v.setText("In development...");
                } else if (i == settingsFragment.f2150W.f2217q.getId()) {
                    settingsFragment.f2150W.f2222v.setText("Auto color by screen");
                }
                break;
        }
    }
}
