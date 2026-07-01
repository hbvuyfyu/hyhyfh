package f0;

/* JADX INFO: renamed from: f0.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0115C extends C0119G {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Class f2256s;

    public C0115C(Class cls) {
        super(0, cls);
        if (cls.isEnum()) {
            this.f2256s = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // f0.C0119G, f0.H
    public final String b() {
        return this.f2256s.getName();
    }

    @Override // f0.C0119G
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum d(String str) {
        Object obj;
        q1.d.e(str, "value");
        Class cls = this.f2256s;
        Object[] enumConstants = cls.getEnumConstants();
        q1.d.d(enumConstants, "getEnumConstants(...)");
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            String strName = ((Enum) obj).name();
            if (strName == null ? false : strName.equalsIgnoreCase(str)) {
                break;
            }
            i++;
        }
        Enum r4 = (Enum) obj;
        if (r4 != null) {
            return r4;
        }
        StringBuilder sbE = D.f.e("Enum value ", str, " not found for type ");
        sbE.append(cls.getName());
        sbE.append('.');
        throw new IllegalArgumentException(sbE.toString());
    }
}
