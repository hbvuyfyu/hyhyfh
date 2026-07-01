package com.xiaomi.vlive.license;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class InfoTelegramClickListener implements View.OnClickListener {
    private final Activity activity;
    private final String url;

    public InfoTelegramClickListener(Activity activity, String str) {
        this.activity = activity;
        this.url = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.activity.startActivity(Intent.createChooser(new Intent("android.intent.action.VIEW", Uri.parse(this.url)), null));
        } catch (Exception unused) {
        }
    }
}
