package n;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import g6.V;
import h.C1014a;
import java.io.IOException;
import o.k;
import o.n;
import org.xmlpull.v1.XmlPullParserException;
import p.C1524f0;

public final class h extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    public static final Class[] f20721e;

    /* renamed from: f  reason: collision with root package name */
    public static final Class[] f20722f;

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f20723a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f20724b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f20725c;

    /* renamed from: d  reason: collision with root package name */
    public Object f20726d;

    static {
        Class[] clsArr = {Context.class};
        f20721e = clsArr;
        f20722f = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f20725c = context;
        Object[] objArr = {context};
        this.f20723a = objArr;
        this.f20724b = objArr;
    }

    public static Object a(Object obj) {
        if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        boolean z9;
        int i6;
        char c9;
        char c10;
        ColorStateList colorStateList;
        AttributeSet attributeSet2 = attributeSet;
        C1430g gVar = new C1430g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            z9 = true;
            i6 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
                XmlResourceParser xmlResourceParser2 = xmlResourceParser;
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType != z9) {
                if (eventType != i6) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z11 && name2.equals(str)) {
                            XmlResourceParser xmlResourceParser3 = xmlResourceParser;
                            z11 = false;
                            str = null;
                            eventType = xmlResourceParser.next();
                            z9 = true;
                            i6 = 2;
                        } else if (name2.equals("group")) {
                            gVar.f20698b = 0;
                            gVar.f20699c = 0;
                            gVar.f20700d = 0;
                            gVar.f20701e = 0;
                            gVar.f20702f = z9;
                            gVar.f20703g = z9;
                        } else if (name2.equals("item")) {
                            if (!gVar.f20704h) {
                                n nVar = gVar.f20720z;
                                if (nVar == null || !nVar.f21111b.hasSubMenu()) {
                                    gVar.f20704h = z9;
                                    gVar.b(gVar.f20697a.add(gVar.f20698b, gVar.f20705i, gVar.j, gVar.f20706k));
                                } else {
                                    gVar.f20704h = z9;
                                    gVar.b(gVar.f20697a.addSubMenu(gVar.f20698b, gVar.f20705i, gVar.j, gVar.f20706k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            XmlResourceParser xmlResourceParser4 = xmlResourceParser;
                            z10 = true;
                            eventType = xmlResourceParser.next();
                            z9 = true;
                            i6 = 2;
                        }
                    }
                } else if (!z11) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    h hVar = gVar.f20696E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = hVar.f20725c.obtainStyledAttributes(attributeSet2, C1014a.f16820q);
                        gVar.f20698b = obtainStyledAttributes.getResourceId(z9 ? 1 : 0, 0);
                        gVar.f20699c = obtainStyledAttributes.getInt(3, 0);
                        gVar.f20700d = obtainStyledAttributes.getInt(4, 0);
                        gVar.f20701e = obtainStyledAttributes.getInt(5, 0);
                        gVar.f20702f = obtainStyledAttributes.getBoolean(2, z9);
                        gVar.f20703g = obtainStyledAttributes.getBoolean(0, z9);
                        obtainStyledAttributes.recycle();
                    } else if (name3.equals("item")) {
                        V W8 = V.W(hVar.f20725c, attributeSet2, C1014a.f16821r);
                        TypedArray typedArray = (TypedArray) W8.f16483c;
                        gVar.f20705i = typedArray.getResourceId(2, 0);
                        gVar.j = (typedArray.getInt(5, gVar.f20699c) & -65536) | (typedArray.getInt(6, gVar.f20700d) & 65535);
                        gVar.f20706k = typedArray.getText(7);
                        gVar.f20707l = typedArray.getText(8);
                        gVar.f20708m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        if (string == null) {
                            c9 = 0;
                        } else {
                            c9 = string.charAt(0);
                        }
                        gVar.f20709n = c9;
                        gVar.f20710o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        if (string2 == null) {
                            c10 = 0;
                        } else {
                            c10 = string2.charAt(0);
                        }
                        gVar.f20711p = c10;
                        gVar.f20712q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            gVar.f20713r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            gVar.f20713r = gVar.f20701e;
                        }
                        gVar.f20714s = typedArray.getBoolean(3, false);
                        gVar.f20715t = typedArray.getBoolean(4, gVar.f20702f);
                        gVar.f20716u = typedArray.getBoolean(1, gVar.f20703g);
                        gVar.f20717v = typedArray.getInt(21, -1);
                        gVar.f20719y = typedArray.getString(12);
                        gVar.f20718w = typedArray.getResourceId(13, 0);
                        gVar.x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        if (string3 != null && gVar.f20718w == 0 && gVar.x == null) {
                            gVar.f20720z = (n) gVar.a(string3, f20722f, hVar.f20724b);
                        } else {
                            gVar.f20720z = null;
                        }
                        gVar.f20692A = typedArray.getText(17);
                        gVar.f20693B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            gVar.f20695D = C1524f0.c(typedArray.getInt(19, -1), gVar.f20695D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            gVar.f20695D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            gVar.f20694C = W8.P(18);
                        } else {
                            gVar.f20694C = colorStateList;
                        }
                        W8.Z();
                        gVar.f20704h = false;
                        XmlResourceParser xmlResourceParser5 = xmlResourceParser;
                        eventType = xmlResourceParser.next();
                        z9 = true;
                        i6 = 2;
                    } else {
                        if (name3.equals("menu")) {
                            gVar.f20704h = true;
                            SubMenu addSubMenu = gVar.f20697a.addSubMenu(gVar.f20698b, gVar.f20705i, gVar.j, gVar.f20706k);
                            gVar.b(addSubMenu.getItem());
                            b(xmlResourceParser, attributeSet2, addSubMenu);
                        } else {
                            XmlResourceParser xmlResourceParser6 = xmlResourceParser;
                            str = name3;
                            z11 = true;
                        }
                        eventType = xmlResourceParser.next();
                        z9 = true;
                        i6 = 2;
                    }
                }
                XmlResourceParser xmlResourceParser7 = xmlResourceParser;
                eventType = xmlResourceParser.next();
                z9 = true;
                i6 = 2;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public final void inflate(int i6, Menu menu) {
        if (!(menu instanceof k)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z9 = false;
        try {
            XmlResourceParser layout = this.f20725c.getResources().getLayout(i6);
            AttributeSet asAttributeSet = Xml.asAttributeSet(layout);
            if (menu instanceof k) {
                k kVar = (k) menu;
                if (!kVar.f21072p) {
                    kVar.y();
                    z9 = true;
                }
            }
            b(layout, asAttributeSet, menu);
            if (z9) {
                ((k) menu).x();
            }
            layout.close();
        } catch (XmlPullParserException e9) {
            throw new InflateException("Error inflating menu XML", e9);
        } catch (IOException e10) {
            throw new InflateException("Error inflating menu XML", e10);
        } catch (Throwable th) {
            if (0 != 0) {
                ((k) menu).x();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
