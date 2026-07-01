package f0;

import android.net.Uri;
import android.os.Bundle;
import l.AbstractC0266z;

/* JADX INFO: renamed from: f0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124e extends H {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f2286r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0124e(int i, boolean z2) {
        super(z2);
        this.f2286r = i;
    }

    @Override // f0.H
    public final Object a(Bundle bundle, String str) {
        switch (this.f2286r) {
            case 0:
                q1.d.e(bundle, "bundle");
                if (!bundle.containsKey(str) || AbstractC0266z.o(bundle, str)) {
                    return null;
                }
                boolean z2 = bundle.getBoolean(str, false);
                if (z2 || !bundle.getBoolean(str, true)) {
                    return Boolean.valueOf(z2);
                }
                AbstractC0266z.p(str);
                throw null;
            case 1:
                q1.d.e(bundle, "bundle");
                float f2 = bundle.getFloat(str, Float.MIN_VALUE);
                if (f2 != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f2);
                }
                AbstractC0266z.p(str);
                throw null;
            case 2:
                q1.d.e(bundle, "bundle");
                return Integer.valueOf(AbstractC0266z.j(bundle, str));
            case 3:
                q1.d.e(bundle, "bundle");
                long j2 = bundle.getLong(str, Long.MIN_VALUE);
                if (j2 != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j2);
                }
                AbstractC0266z.p(str);
                throw null;
            case 4:
                q1.d.e(bundle, "bundle");
                return Integer.valueOf(AbstractC0266z.j(bundle, str));
            default:
                q1.d.e(bundle, "bundle");
                if (!bundle.containsKey(str) || AbstractC0266z.o(bundle, str)) {
                    return null;
                }
                String string = bundle.getString(str);
                if (string != null) {
                    return string;
                }
                AbstractC0266z.p(str);
                throw null;
        }
    }

    @Override // f0.H
    public final String b() {
        switch (this.f2286r) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            case 4:
                return "reference";
            default:
                return "string";
        }
    }

    @Override // f0.H
    public final Object d(String str) {
        boolean z2;
        int i;
        String strSubstring;
        long j2;
        int i2;
        switch (this.f2286r) {
            case 0:
                q1.d.e(str, "value");
                if (str.equals("true")) {
                    z2 = true;
                } else {
                    if (!str.equals("false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 1:
                q1.d.e(str, "value");
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                q1.d.e(str, "value");
                if (str.startsWith("0x")) {
                    String strSubstring2 = str.substring(2);
                    q1.d.d(strSubstring2, "substring(...)");
                    i = Integer.parseInt(strSubstring2, 16);
                } else {
                    i = Integer.parseInt(str);
                }
                return Integer.valueOf(i);
            case 3:
                q1.d.e(str, "value");
                if (str.endsWith("L")) {
                    strSubstring = str.substring(0, str.length() - 1);
                    q1.d.d(strSubstring, "substring(...)");
                } else {
                    strSubstring = str;
                }
                if (str.startsWith("0x")) {
                    String strSubstring3 = strSubstring.substring(2);
                    q1.d.d(strSubstring3, "substring(...)");
                    j2 = Long.parseLong(strSubstring3, 16);
                } else {
                    j2 = Long.parseLong(strSubstring);
                }
                return Long.valueOf(j2);
            case 4:
                q1.d.e(str, "value");
                if (str.startsWith("0x")) {
                    String strSubstring4 = str.substring(2);
                    q1.d.d(strSubstring4, "substring(...)");
                    i2 = Integer.parseInt(strSubstring4, 16);
                } else {
                    i2 = Integer.parseInt(str);
                }
                return Integer.valueOf(i2);
            default:
                q1.d.e(str, "value");
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // f0.H
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.f2286r) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q1.d.e(str, "key");
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                q1.d.e(str, "key");
                bundle.putFloat(str, fFloatValue);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                q1.d.e(str, "key");
                bundle.putInt(str, iIntValue);
                break;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                q1.d.e(str, "key");
                bundle.putLong(str, jLongValue);
                break;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                q1.d.e(str, "key");
                bundle.putInt(str, iIntValue2);
                break;
            default:
                String str2 = (String) obj;
                q1.d.e(str, "key");
                if (str2 == null) {
                    AbstractC0266z.s(bundle, str);
                } else {
                    bundle.putString(str, str2);
                }
                break;
        }
    }

    @Override // f0.H
    public String f(Object obj) {
        switch (this.f2286r) {
            case 5:
                String str = (String) obj;
                if (str == null) {
                    return "null";
                }
                q1.d.e(str, "s");
                String strEncode = Uri.encode(str, null);
                q1.d.d(strEncode, "encode(...)");
                return strEncode;
            default:
                return super.f(obj);
        }
    }
}
