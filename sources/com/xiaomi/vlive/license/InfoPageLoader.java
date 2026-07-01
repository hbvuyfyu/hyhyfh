package com.xiaomi.vlive.license;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.xver.app.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InfoPageLoader {

    public class LoadThread extends Thread {
        private Activity activity;

        public LoadThread(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String strDoHttpGet = LicenseChecker.doHttpGet(LicenseChecker.getServerUrl() + "/api/content/ENversion/info?lang=en");
            if (strDoHttpGet != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strDoHttpGet);
                    Activity activity = this.activity;
                    activity.runOnUiThread(new UpdateUI(activity, jSONObject));
                } catch (Exception unused) {
                }
            }
        }
    }

    public class UpdateUI implements Runnable {
        private Activity activity;
        private JSONObject data;

        public UpdateUI(Activity activity, JSONObject jSONObject) {
            this.activity = activity;
            this.data = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById;
            View viewFindViewById2;
            View viewFindViewById3;
            View viewFindViewById4;
            View viewFindViewById5;
            View viewFindViewById6;
            Activity activity = this.activity;
            JSONObject jSONObject = this.data;
            String strOptString = jSONObject.optString("app_name");
            if (strOptString.length() != 0 && (viewFindViewById6 = activity.findViewById(R.id.info_app_name)) != null) {
                ((TextView) viewFindViewById6).setText(strOptString);
            }
            String strOptString2 = jSONObject.optString("description");
            if (strOptString2.length() != 0 && (viewFindViewById5 = activity.findViewById(R.id.info_app_desc)) != null) {
                ((TextView) viewFindViewById5).setText(strOptString2);
            }
            String strOptString3 = jSONObject.optString("purchase_link");
            if (strOptString3.length() != 0 && (viewFindViewById4 = activity.findViewById(R.id.info_purchase)) != null) {
                ((TextView) viewFindViewById4).setText(strOptString3);
            }
            String strOptString4 = jSONObject.optString("support_contact");
            if (strOptString4.length() != 0 && (viewFindViewById3 = activity.findViewById(R.id.info_support)) != null) {
                ((TextView) viewFindViewById3).setText(strOptString4);
            }
            String strOptString5 = jSONObject.optString("channel");
            if (strOptString5.length() != 0 && (viewFindViewById2 = activity.findViewById(R.id.info_channel)) != null) {
                ((TextView) viewFindViewById2).setText(strOptString5);
            }
            if (jSONObject.optString("app_version").length() != 0 && (viewFindViewById = activity.findViewById(R.id.info_about)) != null) {
                ((TextView) viewFindViewById).setText(jSONObject.optString("app_name") + " v" + jSONObject.optString("app_version") + "\nAll rights reserved\n\nPowered by Verifus Technologies");
            }
            Activity activity2 = this.activity;
            View viewFindViewById7 = activity2.findViewById(R.id.info_purchase);
            if (viewFindViewById7 != null) {
                ((TextView) viewFindViewById7).setText("@VerifusKeybot");
            }
            View viewFindViewById8 = activity2.findViewById(R.id.info_support);
            if (viewFindViewById8 != null) {
                ((TextView) viewFindViewById8).setText("@VerifusSup");
            }
            View viewFindViewById9 = activity2.findViewById(R.id.info_channel);
            if (viewFindViewById9 != null) {
                ((TextView) viewFindViewById9).setText("@Verifus2");
            }
        }
    }

    public static void load(Activity activity) {
        new LoadThread(activity).start();
    }
}
