package com.xiaomi.vlive.license;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class InfoContactLinks {
    public static void attach(View view) {
        Activity activityUnwrapActivity;
        if (view == null || (activityUnwrapActivity = unwrapActivity(view.getContext())) == null) {
            return;
        }
        hook(view, R.id.info_purchase, activityUnwrapActivity, "https://t.me/VerifusKeybot");
        hook(view, R.id.info_support, activityUnwrapActivity, "https://t.me/VerifusSup");
        hook(view, R.id.info_channel, activityUnwrapActivity, "https://t.me/Verifus2");
        hook(view, R.id.info_product_camera, activityUnwrapActivity, "https://t.me/VerifusKeybot");
        hook(view, R.id.info_product_converter, activityUnwrapActivity, "https://t.me/VerifusKeybot");
        hook(view, R.id.info_product_pro, activityUnwrapActivity, "https://t.me/Verifus2");
    }

    public static void attachActivity(Activity activity) {
        View viewFindViewById;
        if (activity == null || (viewFindViewById = activity.findViewById(android.R.id.content)) == null) {
            return;
        }
        attach(viewFindViewById);
    }

    private static void hook(View view, int i, Activity activity, String str) {
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            ViewParent parent = viewFindViewById.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setOnClickListener(null);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setLongClickable(false);
                }
                viewGroup.setOnClickListener(new InfoTelegramClickListener(activity, str));
                viewGroup.setClickable(true);
                viewGroup.setFocusable(true);
            }
        }
    }

    private static Activity unwrapActivity(Context context) {
        while (context == null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }
}
