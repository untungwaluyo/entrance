package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import z.e;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f681a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f682b;

    /* renamed from: c  reason: collision with root package name */
    public int f683c;

    /* renamed from: d  reason: collision with root package name */
    public float f684d;

    /* renamed from: e  reason: collision with root package name */
    public String f685e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f686f;

    /* renamed from: g  reason: collision with root package name */
    public int f687g;

    public b(b bVar, Object obj) {
        bVar.getClass();
        this.f682b = bVar.f682b;
        b(obj);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [E.b, java.lang.Object] */
    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.f891d);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        int i6 = 0;
        boolean z9 = false;
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z9 = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i6 = 6;
            } else if (index == 3) {
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                i6 = 3;
            } else if (index == 2) {
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                i6 = 4;
            } else {
                if (index == 7) {
                    obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    obj = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                    i6 = 2;
                } else if (index == 6) {
                    obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                    i6 = 1;
                } else if (index == 9) {
                    obj = obtainStyledAttributes.getString(index);
                    i6 = 5;
                } else if (index == 8) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = obtainStyledAttributes.getInt(index, -1);
                    }
                    obj = Integer.valueOf(resourceId);
                    i6 = 8;
                }
                i6 = 7;
            }
        }
        if (!(str == null || obj == null)) {
            ? obj2 = new Object();
            obj2.f682b = i6;
            obj2.f681a = z9;
            obj2.b(obj);
            hashMap.put(str, obj2);
        }
        obtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (e.d(this.f682b)) {
            case 0:
            case 7:
                this.f683c = ((Integer) obj).intValue();
                return;
            case 1:
                this.f684d = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.f687g = ((Integer) obj).intValue();
                return;
            case 4:
                this.f685e = (String) obj;
                return;
            case 5:
                this.f686f = ((Boolean) obj).booleanValue();
                return;
            case 6:
                this.f684d = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }
}
