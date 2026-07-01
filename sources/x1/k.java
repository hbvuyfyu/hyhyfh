package x1;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends j {
    public static String A(String str, String str2, String str3) {
        q1.d.e(str, "<this>");
        int iY = y(str, str2, 0, false);
        if (iY < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iY);
            sb.append(str3);
            i2 = iY + length;
            if (iY >= str.length()) {
                break;
            }
            iY = y(str, str2, iY + i, false);
        } while (iY > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }

    public static String B(String str, String str2) {
        q1.d.e(str2, "delimiter");
        int iY = y(str, str2, 0, false);
        if (iY == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iY, str.length());
        q1.d.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String C(String str) {
        q1.d.e(str, "<this>");
        q1.d.e(str, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, str.length() - 1);
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        q1.d.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean x(String str, String str2) {
        return y(str, str2, 0, false) >= 0;
    }

    public static final int y(String str, String str2, int i, boolean z2) {
        char upperCase;
        char upperCase2;
        String str3;
        String str4;
        boolean z3;
        boolean zRegionMatches;
        q1.d.e(str, "<this>");
        q1.d.e(str2, "string");
        if (!z2) {
            return str.indexOf(str2, i);
        }
        int length = str.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        int i2 = new u1.c(i, length, 1).f3928b;
        if (str == null || str2 == null) {
            if (i <= i2) {
                while (true) {
                    int length3 = str2.length();
                    q1.d.e(str, "other");
                    if (i >= 0 && str2.length() - length3 >= 0 && i <= str.length() - length3) {
                        for (int i3 = 0; i3 < length3; i3++) {
                            char cCharAt = str2.charAt(i3);
                            char cCharAt2 = str.charAt(i + i3);
                            if (cCharAt == cCharAt2 || (z2 && ((upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(cCharAt2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                            }
                        }
                        return i;
                    }
                    if (i == i2) {
                        break;
                    }
                    i++;
                }
            }
        } else if (i <= i2) {
            int i4 = i;
            while (true) {
                int length4 = str2.length();
                q1.d.e(str2, "<this>");
                q1.d.e(str, "other");
                if (z2) {
                    str3 = str;
                    str4 = str2;
                    z3 = z2;
                    zRegionMatches = str4.regionMatches(z3, 0, str3, i4, length4);
                } else {
                    zRegionMatches = str2.regionMatches(0, str, i4, length4);
                    str3 = str;
                    str4 = str2;
                    z3 = z2;
                }
                if (zRegionMatches) {
                    return i4;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
                str2 = str4;
                z2 = z3;
                str = str3;
            }
        }
        return -1;
    }

    public static boolean z(CharSequence charSequence) {
        q1.d.e(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }
}
