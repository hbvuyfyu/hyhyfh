package j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import f.AbstractC0112a;
import java.io.IOException;
import k.p;
import l.AbstractC0237k0;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f2715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f2716f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2719c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        f2715e = clsArr;
        f2716f = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f2719c = context;
        Object[] objArr = {context};
        this.f2717a = objArr;
        this.f2718b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [j.h] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r4;
        int i;
        XmlResourceParser xmlResourceParser2;
        ?? r8;
        ColorStateList colorStateList;
        int resourceId;
        C0157g c0157g = new C0157g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        while (!z2) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType != 3) {
                    xmlResourceParser2 = xmlResourceParser;
                    r8 = r4;
                    z2 = z2;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if (z3 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        r8 = r4;
                        z3 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            c0157g.f2693b = 0;
                            c0157g.f2694c = 0;
                            c0157g.d = 0;
                            c0157g.f2695e = 0;
                            c0157g.f2696f = r4;
                            c0157g.f2697g = r4;
                        } else if (name2.equals("item")) {
                            if (!c0157g.h) {
                                p pVar = c0157g.f2714z;
                                if (pVar == null || !pVar.f2877b.hasSubMenu()) {
                                    c0157g.h = r4;
                                    c0157g.b(c0157g.f2692a.add(c0157g.f2693b, c0157g.i, c0157g.f2698j, c0157g.f2699k));
                                } else {
                                    c0157g.h = r4;
                                    c0157g.b(c0157g.f2692a.addSubMenu(c0157g.f2693b, c0157g.i, c0157g.f2698j, c0157g.f2699k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            ?? r82 = r4;
                            z2 = r82 == true ? 1 : 0;
                            r8 = r82;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                        r8 = r4;
                        z2 = z2;
                    }
                }
                eventType = xmlResourceParser2.next();
                r4 = r8;
                i = 2;
                z2 = z2;
                z3 = z3;
            } else {
                if (!z3) {
                    String name3 = xmlResourceParser.getName();
                    boolean zEquals = name3.equals("group");
                    h hVar = c0157g.f2691E;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = hVar.f2719c.obtainStyledAttributes(attributeSet, AbstractC0112a.f2235p);
                        c0157g.f2693b = ObtainStyledAttributes.getResourceId(r4, 0);
                        c0157g.f2694c = ObtainStyledAttributes.getInt(3, 0);
                        c0157g.d = ObtainStyledAttributes.getInt(4, 0);
                        c0157g.f2695e = ObtainStyledAttributes.getInt(5, 0);
                        c0157g.f2696f = ObtainStyledAttributes.getBoolean(2, r4);
                        c0157g.f2697g = ObtainStyledAttributes.getBoolean(0, r4);
                        ObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = hVar.f2719c;
                            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0112a.f2236q);
                            c0157g.i = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                            c0157g.f2698j = (typedArrayObtainStyledAttributes.getInt(5, c0157g.f2694c) & (-65536)) | (typedArrayObtainStyledAttributes.getInt(6, c0157g.d) & 65535);
                            c0157g.f2699k = typedArrayObtainStyledAttributes.getText(7);
                            c0157g.f2700l = typedArrayObtainStyledAttributes.getText(8);
                            c0157g.f2701m = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes.getString(9);
                            c0157g.f2702n = string == null ? (char) 0 : string.charAt(0);
                            c0157g.f2703o = typedArrayObtainStyledAttributes.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes.getString(10);
                            c0157g.f2704p = string2 == null ? (char) 0 : string2.charAt(0);
                            c0157g.f2705q = typedArrayObtainStyledAttributes.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                                c0157g.f2706r = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c0157g.f2706r = c0157g.f2695e;
                            }
                            c0157g.f2707s = typedArrayObtainStyledAttributes.getBoolean(3, false);
                            c0157g.f2708t = typedArrayObtainStyledAttributes.getBoolean(4, c0157g.f2696f);
                            c0157g.f2709u = typedArrayObtainStyledAttributes.getBoolean(1, c0157g.f2697g);
                            c0157g.f2710v = typedArrayObtainStyledAttributes.getInt(21, -1);
                            c0157g.f2713y = typedArrayObtainStyledAttributes.getString(12);
                            c0157g.f2711w = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                            c0157g.f2712x = typedArrayObtainStyledAttributes.getString(15);
                            String string3 = typedArrayObtainStyledAttributes.getString(14);
                            boolean z4 = string3 != null;
                            if (z4 && c0157g.f2711w == 0 && c0157g.f2712x == null) {
                                c0157g.f2714z = (p) c0157g.a(string3, f2716f, hVar.f2718b);
                            } else {
                                if (z4) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c0157g.f2714z = null;
                            }
                            c0157g.f2687A = typedArrayObtainStyledAttributes.getText(17);
                            c0157g.f2688B = typedArrayObtainStyledAttributes.getText(22);
                            if (typedArrayObtainStyledAttributes.hasValue(19)) {
                                c0157g.f2690D = AbstractC0237k0.b(typedArrayObtainStyledAttributes.getInt(19, -1), c0157g.f2690D);
                            } else {
                                c0157g.f2690D = null;
                            }
                            if (typedArrayObtainStyledAttributes.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0)) == 0 || (colorStateList = Z0.i.v(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes.getColorStateList(18);
                                }
                                c0157g.f2689C = colorStateList;
                            } else {
                                c0157g.f2689C = null;
                            }
                            typedArrayObtainStyledAttributes.recycle();
                            c0157g.h = false;
                            xmlResourceParser2 = xmlResourceParser;
                            r8 = 1;
                        } else if (name3.equals("menu")) {
                            r8 = 1;
                            c0157g.h = true;
                            SubMenu subMenuAddSubMenu = c0157g.f2692a.addSubMenu(c0157g.f2693b, c0157g.i, c0157g.f2698j, c0157g.f2699k);
                            c0157g.b(subMenuAddSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            b(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            r8 = 1;
                            str = name3;
                            z3 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r4 = r8;
                        i = 2;
                        z2 = z2;
                        z3 = z3;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                r8 = r4;
                z2 = z2;
            }
            eventType = xmlResourceParser2.next();
            r4 = r8;
            i = 2;
            z2 = z2;
            z3 = z3;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof k.m)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z2 = false;
        try {
            try {
                layout = this.f2719c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof k.m) {
                    k.m mVar = (k.m) menu;
                    if (!mVar.f2838p) {
                        mVar.w();
                        z2 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z2) {
                    ((k.m) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z2) {
                ((k.m) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
