package f1;

import U.t;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2368b;

    public /* synthetic */ d(int i, Object obj) {
        this.f2367a = i;
        this.f2368b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        View view;
        WindowManager windowManager;
        switch (this.f2367a) {
            case 0:
                ControllerFragment controllerFragment = (ControllerFragment) this.f2368b;
                if (z2) {
                    if (!Settings.canDrawOverlays(controllerFragment.f2125Y)) {
                        controllerFragment.f2123W.f2200w.setOnCheckedChangeListener(null);
                        controllerFragment.f2123W.f2200w.setChecked(false);
                        controllerFragment.f2124X.f2109a.edit().putBoolean("FloatingTool", false).apply();
                        controllerFragment.f2123W.f2200w.setOnCheckedChangeListener(controllerFragment.f2133h0);
                        t.g("Enable overlay");
                        controllerFragment.f2148y0.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + controllerFragment.f2125Y.getPackageName())));
                    } else {
                        App.h();
                        controllerFragment.f2124X.f2109a.edit().putBoolean("FloatingTool", true).apply();
                    }
                    break;
                } else {
                    d1.e eVar = App.f2108l;
                    if (eVar != null && (view = eVar.f2171b) != null && (windowManager = eVar.f2170a) != null) {
                        windowManager.removeViewImmediate(view);
                        eVar.f2171b = null;
                        break;
                    }
                }
                break;
            case 1:
                ControllerFragment controllerFragment2 = (ControllerFragment) this.f2368b;
                if (!z2) {
                    controllerFragment2.f2124X.f2109a.edit().putBoolean("PlayAutoRotate", false).apply();
                    t.i(Boolean.FALSE);
                    t.g("Disabled");
                } else {
                    controllerFragment2.f2124X.f2109a.edit().putBoolean("PlayAutoRotate", true).apply();
                    t.i(Boolean.TRUE);
                    t.g("Correction on");
                }
                break;
            case 2:
                ControllerFragment controllerFragment3 = (ControllerFragment) this.f2368b;
                if (!z2) {
                    controllerFragment3.f2124X.g(false);
                    t.e(Boolean.FALSE);
                    t.g("Disabled");
                } else {
                    controllerFragment3.f2124X.g(true);
                    t.e(Boolean.TRUE);
                    t.g("Loop enabled");
                }
                break;
            case 3:
                break;
            default:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) this.f2368b).i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
                }
                break;
        }
    }
}
