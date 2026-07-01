package H0;

import M.f;
import M.k;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.xver.app.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends T.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f182q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Chip chip, Chip chip2) {
        super(chip2);
        this.f182q = chip;
    }

    @Override // T.b
    public final void l(ArrayList arrayList) {
        e eVar;
        arrayList.add(0);
        Rect rect = Chip.f1843w;
        Chip chip = this.f182q;
        if (!chip.c() || (eVar = chip.f1846e) == null || !eVar.f195I || chip.h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // T.b
    public final void o(int i, k kVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f405a;
        if (i != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f1843w);
            return;
        }
        Chip chip = this.f182q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            accessibilityNodeInfo.setContentDescription(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        kVar.b(f.f395e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
