package M0;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f472c;
    public int d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f476j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f473e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f474f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f475g = 1.0f;
    public int h = 1;
    public boolean i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f477k = null;

    public h(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f470a = charSequence;
        this.f471b = textPaint;
        this.f472c = i;
        this.d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f470a == null) {
            this.f470a = "";
        }
        int iMax = Math.max(0, this.f472c);
        CharSequence charSequenceEllipsize = this.f470a;
        int i = this.f474f;
        TextPaint textPaint = this.f471b;
        if (i == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f477k);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        if (this.f476j && this.f474f == 1) {
            this.f473e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f473e);
        builderObtain.setIncludePad(this.i);
        builderObtain.setTextDirection(this.f476j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f477k;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f474f);
        float f2 = this.f475g;
        if (f2 != 1.0f) {
            builderObtain.setLineSpacing(0.0f, f2);
        }
        if (this.f474f > 1) {
            builderObtain.setHyphenationFrequency(this.h);
        }
        return builderObtain.build();
    }
}
