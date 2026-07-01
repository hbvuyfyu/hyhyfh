package z0;

import M0.m;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.xver.app.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import w0.AbstractC0368a;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0382c {

    /* JADX INFO: renamed from: a */
    public final C0381b f4254a;

    /* JADX INFO: renamed from: b */
    public final C0381b f4255b;

    /* JADX INFO: renamed from: c */
    public final float f4256c;
    public final float d;

    /* JADX INFO: renamed from: e */
    public final float f4257e;

    /* JADX INFO: renamed from: f */
    public final float f4258f;

    /* JADX INFO: renamed from: g */
    public final float f4259g;
    public final float h;
    public final int i;

    /* JADX INFO: renamed from: j */
    public final int f4260j;

    /* JADX INFO: renamed from: k */
    public final int f4261k;

    public C0382c(Context context, C0381b c0381b) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        C0381b c0381b2 = new C0381b();
        c0381b2.i = 255;
        c0381b2.f4238k = -2;
        c0381b2.f4239l = -2;
        c0381b2.f4240m = -2;
        c0381b2.f4247t = Boolean.TRUE;
        this.f4255b = c0381b2;
        int i = c0381b.f4231a;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e2);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayG = m.g(context, attributeSet, AbstractC0368a.f4138a, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f4256c = typedArrayG.getDimensionPixelSize(4, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f4260j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayG.getDimensionPixelSize(14, -1);
        this.f4257e = typedArrayG.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f4259g = typedArrayG.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f4258f = typedArrayG.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayG.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f4261k = typedArrayG.getInt(24, 1);
        C0381b c0381b3 = this.f4255b;
        int i2 = c0381b.i;
        c0381b3.i = i2 == -2 ? 255 : i2;
        int i3 = c0381b.f4238k;
        if (i3 != -2) {
            c0381b3.f4238k = i3;
        } else if (typedArrayG.hasValue(23)) {
            this.f4255b.f4238k = typedArrayG.getInt(23, 0);
        } else {
            this.f4255b.f4238k = -1;
        }
        String str = c0381b.f4237j;
        if (str != null) {
            this.f4255b.f4237j = str;
        } else if (typedArrayG.hasValue(7)) {
            this.f4255b.f4237j = typedArrayG.getString(7);
        }
        C0381b c0381b4 = this.f4255b;
        c0381b4.f4242o = c0381b.f4242o;
        CharSequence charSequence = c0381b.f4243p;
        c0381b4.f4243p = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C0381b c0381b5 = this.f4255b;
        int i4 = c0381b.f4244q;
        c0381b5.f4244q = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = c0381b.f4245r;
        c0381b5.f4245r = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = c0381b.f4247t;
        c0381b5.f4247t = Boolean.valueOf(bool == null || bool.booleanValue());
        C0381b c0381b6 = this.f4255b;
        int i6 = c0381b.f4239l;
        c0381b6.f4239l = i6 == -2 ? typedArrayG.getInt(21, -2) : i6;
        C0381b c0381b7 = this.f4255b;
        int i7 = c0381b.f4240m;
        c0381b7.f4240m = i7 == -2 ? typedArrayG.getInt(22, -2) : i7;
        C0381b c0381b8 = this.f4255b;
        Integer num = c0381b.f4234e;
        c0381b8.f4234e = Integer.valueOf(num == null ? typedArrayG.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        C0381b c0381b9 = this.f4255b;
        Integer num2 = c0381b.f4235f;
        c0381b9.f4235f = Integer.valueOf(num2 == null ? typedArrayG.getResourceId(6, 0) : num2.intValue());
        C0381b c0381b10 = this.f4255b;
        Integer num3 = c0381b.f4236g;
        c0381b10.f4236g = Integer.valueOf(num3 == null ? typedArrayG.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        C0381b c0381b11 = this.f4255b;
        Integer num4 = c0381b.h;
        c0381b11.h = Integer.valueOf(num4 == null ? typedArrayG.getResourceId(16, 0) : num4.intValue());
        C0381b c0381b12 = this.f4255b;
        Integer num5 = c0381b.f4232b;
        c0381b12.f4232b = Integer.valueOf(num5 == null ? i.x(context, typedArrayG, 1).getDefaultColor() : num5.intValue());
        C0381b c0381b13 = this.f4255b;
        Integer num6 = c0381b.d;
        c0381b13.d = Integer.valueOf(num6 == null ? typedArrayG.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = c0381b.f4233c;
        if (num7 != null) {
            this.f4255b.f4233c = num7;
        } else if (typedArrayG.hasValue(9)) {
            this.f4255b.f4233c = Integer.valueOf(i.x(context, typedArrayG, 9).getDefaultColor());
        } else {
            int iIntValue = this.f4255b.d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, AbstractC0368a.f4134C);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListX = i.x(context, typedArrayObtainStyledAttributes, 3);
            i.x(context, typedArrayObtainStyledAttributes, 4);
            i.x(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i8 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i8, 0);
            typedArrayObtainStyledAttributes.getString(i8);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            i.x(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, AbstractC0368a.f4153s);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f4255b.f4233c = Integer.valueOf(colorStateListX.getDefaultColor());
        }
        C0381b c0381b14 = this.f4255b;
        Integer num8 = c0381b.f4246s;
        c0381b14.f4246s = Integer.valueOf(num8 == null ? typedArrayG.getInt(2, 8388661) : num8.intValue());
        C0381b c0381b15 = this.f4255b;
        Integer num9 = c0381b.f4248u;
        c0381b15.f4248u = Integer.valueOf(num9 == null ? typedArrayG.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        C0381b c0381b16 = this.f4255b;
        Integer num10 = c0381b.f4249v;
        c0381b16.f4249v = Integer.valueOf(num10 == null ? typedArrayG.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        C0381b c0381b17 = this.f4255b;
        Integer num11 = c0381b.f4250w;
        c0381b17.f4250w = Integer.valueOf(num11 == null ? typedArrayG.getDimensionPixelOffset(18, 0) : num11.intValue());
        C0381b c0381b18 = this.f4255b;
        Integer num12 = c0381b.f4251x;
        c0381b18.f4251x = Integer.valueOf(num12 == null ? typedArrayG.getDimensionPixelOffset(25, 0) : num12.intValue());
        C0381b c0381b19 = this.f4255b;
        Integer num13 = c0381b.f4252y;
        c0381b19.f4252y = Integer.valueOf(num13 == null ? typedArrayG.getDimensionPixelOffset(19, c0381b19.f4250w.intValue()) : num13.intValue());
        C0381b c0381b20 = this.f4255b;
        Integer num14 = c0381b.f4253z;
        c0381b20.f4253z = Integer.valueOf(num14 == null ? typedArrayG.getDimensionPixelOffset(26, c0381b20.f4251x.intValue()) : num14.intValue());
        C0381b c0381b21 = this.f4255b;
        Integer num15 = c0381b.f4229C;
        c0381b21.f4229C = Integer.valueOf(num15 == null ? typedArrayG.getDimensionPixelOffset(20, 0) : num15.intValue());
        C0381b c0381b22 = this.f4255b;
        Integer num16 = c0381b.f4227A;
        c0381b22.f4227A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C0381b c0381b23 = this.f4255b;
        Integer num17 = c0381b.f4228B;
        c0381b23.f4228B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C0381b c0381b24 = this.f4255b;
        Boolean bool2 = c0381b.f4230D;
        c0381b24.f4230D = Boolean.valueOf(bool2 == null ? typedArrayG.getBoolean(0, false) : bool2.booleanValue());
        typedArrayG.recycle();
        Locale locale = c0381b.f4241n;
        if (locale == null) {
            this.f4255b.f4241n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f4255b.f4241n = locale;
        }
        this.f4254a = c0381b;
    }
}
