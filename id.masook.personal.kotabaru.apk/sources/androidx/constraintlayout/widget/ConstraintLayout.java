package androidx.constraintlayout.widget;

import B.d;
import B.e;
import B.h;
import E.f;
import E.o;
import E.p;
import E.q;
import E.s;
import E.t;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import z.C1894c;

public class ConstraintLayout extends ViewGroup {

    /* renamed from: p  reason: collision with root package name */
    public static t f7162p;

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f7163a = new SparseArray();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7164b = new ArrayList(4);

    /* renamed from: c  reason: collision with root package name */
    public final e f7165c = new e();

    /* renamed from: d  reason: collision with root package name */
    public int f7166d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f7167e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f7168f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public int f7169g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7170h = true;

    /* renamed from: i  reason: collision with root package name */
    public int f7171i = 257;
    public o j = null;

    /* renamed from: k  reason: collision with root package name */
    public c f7172k = null;

    /* renamed from: l  reason: collision with root package name */
    public int f7173l = -1;

    /* renamed from: m  reason: collision with root package name */
    public HashMap f7174m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    public final SparseArray f7175n = new SparseArray();

    /* renamed from: o  reason: collision with root package name */
    public final f f7176o = new f(this, this);

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i(attributeSet, 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, E.e] */
    public static E.e g() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f721a = -1;
        marginLayoutParams.f723b = -1;
        marginLayoutParams.f725c = -1.0f;
        marginLayoutParams.f727d = true;
        marginLayoutParams.f729e = -1;
        marginLayoutParams.f730f = -1;
        marginLayoutParams.f732g = -1;
        marginLayoutParams.f733h = -1;
        marginLayoutParams.f735i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f738k = -1;
        marginLayoutParams.f740l = -1;
        marginLayoutParams.f742m = -1;
        marginLayoutParams.f744n = -1;
        marginLayoutParams.f746o = -1;
        marginLayoutParams.f748p = -1;
        marginLayoutParams.f750q = 0;
        marginLayoutParams.f751r = 0.0f;
        marginLayoutParams.f752s = -1;
        marginLayoutParams.f753t = -1;
        marginLayoutParams.f754u = -1;
        marginLayoutParams.f755v = -1;
        marginLayoutParams.f756w = Integer.MIN_VALUE;
        marginLayoutParams.x = Integer.MIN_VALUE;
        marginLayoutParams.f757y = Integer.MIN_VALUE;
        marginLayoutParams.f758z = Integer.MIN_VALUE;
        marginLayoutParams.f696A = Integer.MIN_VALUE;
        marginLayoutParams.f697B = Integer.MIN_VALUE;
        marginLayoutParams.f698C = Integer.MIN_VALUE;
        marginLayoutParams.f699D = 0;
        marginLayoutParams.f700E = 0.5f;
        marginLayoutParams.f701F = 0.5f;
        marginLayoutParams.f702G = null;
        marginLayoutParams.f703H = -1.0f;
        marginLayoutParams.f704I = -1.0f;
        marginLayoutParams.f705J = 0;
        marginLayoutParams.f706K = 0;
        marginLayoutParams.f707L = 0;
        marginLayoutParams.f708M = 0;
        marginLayoutParams.f709N = 0;
        marginLayoutParams.f710O = 0;
        marginLayoutParams.f711P = 0;
        marginLayoutParams.Q = 0;
        marginLayoutParams.f712R = 1.0f;
        marginLayoutParams.f713S = 1.0f;
        marginLayoutParams.f714T = -1;
        marginLayoutParams.f715U = -1;
        marginLayoutParams.f716V = -1;
        marginLayoutParams.f717W = false;
        marginLayoutParams.f718X = false;
        marginLayoutParams.f719Y = null;
        marginLayoutParams.f720Z = 0;
        marginLayoutParams.f722a0 = true;
        marginLayoutParams.f724b0 = true;
        marginLayoutParams.f726c0 = false;
        marginLayoutParams.f728d0 = false;
        marginLayoutParams.e0 = false;
        marginLayoutParams.f731f0 = -1;
        marginLayoutParams.g0 = -1;
        marginLayoutParams.f734h0 = -1;
        marginLayoutParams.f736i0 = -1;
        marginLayoutParams.f737j0 = Integer.MIN_VALUE;
        marginLayoutParams.f739k0 = Integer.MIN_VALUE;
        marginLayoutParams.f741l0 = 0.5f;
        marginLayoutParams.f749p0 = new d();
        return marginLayoutParams;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, E.t] */
    public static t getSharedValues() {
        if (f7162p == null) {
            ? obj = new Object();
            new SparseIntArray();
            new HashMap();
            f7162p = obj;
        }
        return f7162p;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof E.e;
    }

    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f7164b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((E.c) arrayList.get(i6)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i10 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i11 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f9 = (float) i10;
                        float f10 = (float) i11;
                        float f11 = (float) (i10 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        float f12 = f10;
                        float f13 = f10;
                        float f14 = f11;
                        float f15 = f9;
                        Paint paint2 = paint;
                        canvas2.drawLine(f9, f12, f14, f13, paint);
                        float parseInt4 = (float) (i11 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f16 = f11;
                        float f17 = parseInt4;
                        canvas2.drawLine(f16, f13, f14, f17, paint);
                        float f18 = parseInt4;
                        float f19 = f15;
                        canvas2.drawLine(f16, f18, f19, f17, paint);
                        float f20 = f15;
                        canvas2.drawLine(f20, f18, f19, f13, paint);
                        paint.setColor(-16711936);
                        float f21 = f11;
                        Paint paint3 = paint;
                        canvas2.drawLine(f20, f13, f21, parseInt4, paint);
                        canvas2.drawLine(f20, parseInt4, f21, f13, paint);
                    }
                }
            }
        }
    }

    public final void forceLayout() {
        this.f7170h = true;
        super.forceLayout();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, java.lang.Object, E.e] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f721a = -1;
        marginLayoutParams.f723b = -1;
        marginLayoutParams.f725c = -1.0f;
        marginLayoutParams.f727d = true;
        marginLayoutParams.f729e = -1;
        marginLayoutParams.f730f = -1;
        marginLayoutParams.f732g = -1;
        marginLayoutParams.f733h = -1;
        marginLayoutParams.f735i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f738k = -1;
        marginLayoutParams.f740l = -1;
        marginLayoutParams.f742m = -1;
        marginLayoutParams.f744n = -1;
        marginLayoutParams.f746o = -1;
        marginLayoutParams.f748p = -1;
        marginLayoutParams.f750q = 0;
        marginLayoutParams.f751r = 0.0f;
        marginLayoutParams.f752s = -1;
        marginLayoutParams.f753t = -1;
        marginLayoutParams.f754u = -1;
        marginLayoutParams.f755v = -1;
        marginLayoutParams.f756w = Integer.MIN_VALUE;
        marginLayoutParams.x = Integer.MIN_VALUE;
        marginLayoutParams.f757y = Integer.MIN_VALUE;
        marginLayoutParams.f758z = Integer.MIN_VALUE;
        marginLayoutParams.f696A = Integer.MIN_VALUE;
        marginLayoutParams.f697B = Integer.MIN_VALUE;
        marginLayoutParams.f698C = Integer.MIN_VALUE;
        marginLayoutParams.f699D = 0;
        marginLayoutParams.f700E = 0.5f;
        marginLayoutParams.f701F = 0.5f;
        marginLayoutParams.f702G = null;
        marginLayoutParams.f703H = -1.0f;
        marginLayoutParams.f704I = -1.0f;
        marginLayoutParams.f705J = 0;
        marginLayoutParams.f706K = 0;
        marginLayoutParams.f707L = 0;
        marginLayoutParams.f708M = 0;
        marginLayoutParams.f709N = 0;
        marginLayoutParams.f710O = 0;
        marginLayoutParams.f711P = 0;
        marginLayoutParams.Q = 0;
        marginLayoutParams.f712R = 1.0f;
        marginLayoutParams.f713S = 1.0f;
        marginLayoutParams.f714T = -1;
        marginLayoutParams.f715U = -1;
        marginLayoutParams.f716V = -1;
        marginLayoutParams.f717W = false;
        marginLayoutParams.f718X = false;
        marginLayoutParams.f719Y = null;
        marginLayoutParams.f720Z = 0;
        marginLayoutParams.f722a0 = true;
        marginLayoutParams.f724b0 = true;
        marginLayoutParams.f726c0 = false;
        marginLayoutParams.f728d0 = false;
        marginLayoutParams.e0 = false;
        marginLayoutParams.f731f0 = -1;
        marginLayoutParams.g0 = -1;
        marginLayoutParams.f734h0 = -1;
        marginLayoutParams.f736i0 = -1;
        marginLayoutParams.f737j0 = Integer.MIN_VALUE;
        marginLayoutParams.f739k0 = Integer.MIN_VALUE;
        marginLayoutParams.f741l0 = 0.5f;
        marginLayoutParams.f749p0 = new d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f889b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            int i9 = E.d.f695a.get(index);
            switch (i9) {
                case 1:
                    marginLayoutParams.f716V = obtainStyledAttributes.getInt(index, marginLayoutParams.f716V);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f748p);
                    marginLayoutParams.f748p = resourceId;
                    if (resourceId != -1) {
                        break;
                    } else {
                        marginLayoutParams.f748p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 3:
                    marginLayoutParams.f750q = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f750q);
                    break;
                case 4:
                    float f9 = obtainStyledAttributes.getFloat(index, marginLayoutParams.f751r) % 360.0f;
                    marginLayoutParams.f751r = f9;
                    if (f9 >= 0.0f) {
                        break;
                    } else {
                        marginLayoutParams.f751r = (360.0f - f9) % 360.0f;
                        break;
                    }
                case 5:
                    marginLayoutParams.f721a = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f721a);
                    break;
                case 6:
                    marginLayoutParams.f723b = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f723b);
                    break;
                case 7:
                    marginLayoutParams.f725c = obtainStyledAttributes.getFloat(index, marginLayoutParams.f725c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f729e);
                    marginLayoutParams.f729e = resourceId2;
                    if (resourceId2 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f729e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f730f);
                    marginLayoutParams.f730f = resourceId3;
                    if (resourceId3 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f730f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f732g);
                    marginLayoutParams.f732g = resourceId4;
                    if (resourceId4 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f732g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f733h);
                    marginLayoutParams.f733h = resourceId5;
                    if (resourceId5 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f733h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f735i);
                    marginLayoutParams.f735i = resourceId6;
                    if (resourceId6 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f735i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.j);
                    marginLayoutParams.j = resourceId7;
                    if (resourceId7 != -1) {
                        break;
                    } else {
                        marginLayoutParams.j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f738k);
                    marginLayoutParams.f738k = resourceId8;
                    if (resourceId8 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f738k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f740l);
                    marginLayoutParams.f740l = resourceId9;
                    if (resourceId9 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f740l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f742m);
                    marginLayoutParams.f742m = resourceId10;
                    if (resourceId10 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f742m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f752s);
                    marginLayoutParams.f752s = resourceId11;
                    if (resourceId11 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f752s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f753t);
                    marginLayoutParams.f753t = resourceId12;
                    if (resourceId12 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f753t = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f754u);
                    marginLayoutParams.f754u = resourceId13;
                    if (resourceId13 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f754u = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f755v);
                    marginLayoutParams.f755v = resourceId14;
                    if (resourceId14 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f755v = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 21:
                    marginLayoutParams.f756w = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f756w);
                    break;
                case 22:
                    marginLayoutParams.x = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.x);
                    break;
                case 23:
                    marginLayoutParams.f757y = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f757y);
                    break;
                case 24:
                    marginLayoutParams.f758z = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f758z);
                    break;
                case 25:
                    marginLayoutParams.f696A = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f696A);
                    break;
                case 26:
                    marginLayoutParams.f697B = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f697B);
                    break;
                case 27:
                    marginLayoutParams.f717W = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f717W);
                    break;
                case 28:
                    marginLayoutParams.f718X = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f718X);
                    break;
                case 29:
                    marginLayoutParams.f700E = obtainStyledAttributes.getFloat(index, marginLayoutParams.f700E);
                    break;
                case 30:
                    marginLayoutParams.f701F = obtainStyledAttributes.getFloat(index, marginLayoutParams.f701F);
                    break;
                case 31:
                    marginLayoutParams.f707L = obtainStyledAttributes.getInt(index, 0);
                    break;
                case 32:
                    marginLayoutParams.f708M = obtainStyledAttributes.getInt(index, 0);
                    break;
                case 33:
                    try {
                        marginLayoutParams.f709N = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f709N);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f709N) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f709N = -2;
                            break;
                        }
                    }
                case 34:
                    try {
                        marginLayoutParams.f711P = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f711P);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f711P) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f711P = -2;
                            break;
                        }
                    }
                case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                    marginLayoutParams.f712R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.f712R));
                    marginLayoutParams.f707L = 2;
                    break;
                case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                    try {
                        marginLayoutParams.f710O = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f710O);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f710O) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f710O = -2;
                            break;
                        }
                    }
                case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                    try {
                        marginLayoutParams.Q = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.Q);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.Q) != -2) {
                            break;
                        } else {
                            marginLayoutParams.Q = -2;
                            break;
                        }
                    }
                case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                    marginLayoutParams.f713S = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.f713S));
                    marginLayoutParams.f708M = 2;
                    break;
                default:
                    switch (i9) {
                        case 44:
                            o.h(marginLayoutParams, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            marginLayoutParams.f703H = obtainStyledAttributes.getFloat(index, marginLayoutParams.f703H);
                            break;
                        case 46:
                            marginLayoutParams.f704I = obtainStyledAttributes.getFloat(index, marginLayoutParams.f704I);
                            break;
                        case 47:
                            marginLayoutParams.f705J = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            marginLayoutParams.f706K = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            marginLayoutParams.f714T = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f714T);
                            break;
                        case 50:
                            marginLayoutParams.f715U = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f715U);
                            break;
                        case 51:
                            marginLayoutParams.f719Y = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f744n);
                            marginLayoutParams.f744n = resourceId15;
                            if (resourceId15 != -1) {
                                break;
                            } else {
                                marginLayoutParams.f744n = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f746o);
                            marginLayoutParams.f746o = resourceId16;
                            if (resourceId16 != -1) {
                                break;
                            } else {
                                marginLayoutParams.f746o = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 54:
                            marginLayoutParams.f699D = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f699D);
                            break;
                        case 55:
                            marginLayoutParams.f698C = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f698C);
                            break;
                        default:
                            switch (i9) {
                                case 64:
                                    o.g(marginLayoutParams, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    o.g(marginLayoutParams, obtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    marginLayoutParams.f720Z = obtainStyledAttributes.getInt(index, marginLayoutParams.f720Z);
                                    break;
                                case 67:
                                    marginLayoutParams.f727d = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f727d);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        marginLayoutParams.a();
        return marginLayoutParams;
    }

    public int getMaxHeight() {
        return this.f7169g;
    }

    public int getMaxWidth() {
        return this.f7168f;
    }

    public int getMinHeight() {
        return this.f7167e;
    }

    public int getMinWidth() {
        return this.f7166d;
    }

    public int getOptimizationLevel() {
        return this.f7165c.f256D0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb = new StringBuilder();
        e eVar = this.f7165c;
        if (eVar.j == null) {
            int id3 = getId();
            if (id3 != -1) {
                eVar.j = getContext().getResources().getResourceEntryName(id3);
            } else {
                eVar.j = "parent";
            }
        }
        if (eVar.f228h0 == null) {
            eVar.f228h0 = eVar.j;
        }
        Iterator it = eVar.f265q0.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            View view = dVar.f225f0;
            if (view != null) {
                if (dVar.j == null && (id2 = view.getId()) != -1) {
                    dVar.j = getContext().getResources().getResourceEntryName(id2);
                }
                if (dVar.f228h0 == null) {
                    dVar.f228h0 = dVar.j;
                }
            }
        }
        eVar.n(sb);
        return sb.toString();
    }

    public final d h(View view) {
        if (view == this) {
            return this.f7165c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof E.e) {
            return ((E.e) view.getLayoutParams()).f749p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof E.e) {
            return ((E.e) view.getLayoutParams()).f749p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i6) {
        e eVar = this.f7165c;
        eVar.f225f0 = this;
        f fVar = this.f7176o;
        eVar.f269u0 = fVar;
        eVar.f267s0.f475h = fVar;
        this.f7163a.put(getId(), this);
        this.j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f889b, i6, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == 16) {
                    this.f7166d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7166d);
                } else if (index == 17) {
                    this.f7167e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7167e);
                } else if (index == 14) {
                    this.f7168f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7168f);
                } else if (index == 15) {
                    this.f7169g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7169g);
                } else if (index == 113) {
                    this.f7171i = obtainStyledAttributes.getInt(index, this.f7171i);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f7172k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        o oVar = new o();
                        this.j = oVar;
                        oVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.j = null;
                    }
                    this.f7173l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        eVar.f256D0 = this.f7171i;
        C1894c.f24562q = eVar.W(512);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r10) {
        /*
            r9 = this;
            io.sentry.internal.debugmeta.c r0 = new io.sentry.internal.debugmeta.c
            android.content.Context r1 = r9.getContext()
            r2 = 5
            r3 = 0
            r0.<init>((int) r2, (boolean) r3)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.f18995b = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.f18996c = r2
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.XmlResourceParser r10 = r2.getXml(r10)
            int r2 = r10.getEventType()     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r3 = 0
        L_0x0026:
            r4 = 1
            if (r2 == r4) goto L_0x009a
            r5 = 2
            if (r2 == r5) goto L_0x002e
            goto L_0x0095
        L_0x002e:
            java.lang.String r2 = r10.getName()     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            int r6 = r2.hashCode()     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r7 = 4
            r8 = 3
            switch(r6) {
                case -1349929691: goto L_0x0063;
                case 80204913: goto L_0x0059;
                case 1382829617: goto L_0x0050;
                case 1657696882: goto L_0x0046;
                case 1901439077: goto L_0x003c;
                default: goto L_0x003b;
            }     // Catch:{ IOException | XmlPullParserException -> 0x009a }
        L_0x003b:
            goto L_0x006d
        L_0x003c:
            java.lang.String r4 = "Variant"
            boolean r2 = r2.equals(r4)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r2 == 0) goto L_0x006d
            r4 = 3
            goto L_0x006e
        L_0x0046:
            java.lang.String r4 = "layoutDescription"
            boolean r2 = r2.equals(r4)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r2 == 0) goto L_0x006d
            r4 = 0
            goto L_0x006e
        L_0x0050:
            java.lang.String r6 = "StateSet"
            boolean r2 = r2.equals(r6)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r2 == 0) goto L_0x006d
            goto L_0x006e
        L_0x0059:
            java.lang.String r4 = "State"
            boolean r2 = r2.equals(r4)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r2 == 0) goto L_0x006d
            r4 = 2
            goto L_0x006e
        L_0x0063:
            java.lang.String r4 = "ConstraintSet"
            boolean r2 = r2.equals(r4)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r2 == 0) goto L_0x006d
            r4 = 4
            goto L_0x006e
        L_0x006d:
            r4 = -1
        L_0x006e:
            if (r4 == r5) goto L_0x0086
            if (r4 == r8) goto L_0x0079
            if (r4 == r7) goto L_0x0075
            goto L_0x0095
        L_0x0075:
            r0.C(r1, r10)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            goto L_0x0095
        L_0x0079:
            E.h r2 = new E.h     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r2.<init>(r1, r10)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            if (r3 == 0) goto L_0x0095
            java.util.ArrayList r4 = r3.f767a     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r4.add(r2)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            goto L_0x0095
        L_0x0086:
            E.g r2 = new E.g     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r2.<init>(r1, r10)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            java.lang.Object r3 = r0.f18995b     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            int r4 = r2.f768b     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r3.put(r4, r2)     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            r3 = r2
        L_0x0095:
            int r2 = r10.next()     // Catch:{ IOException | XmlPullParserException -> 0x009a }
            goto L_0x0026
        L_0x009a:
            r9.f7172k = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.j(int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:148:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x034e  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x042c  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x043b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x04db  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:384:0x037d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x04df A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:408:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01c0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(B.e r26, int r27, int r28, int r29) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            int r3 = android.view.View.MeasureSpec.getMode(r28)
            int r4 = android.view.View.MeasureSpec.getSize(r28)
            int r5 = android.view.View.MeasureSpec.getMode(r29)
            int r6 = android.view.View.MeasureSpec.getSize(r29)
            int r7 = r25.getPaddingTop()
            r8 = 0
            int r7 = java.lang.Math.max(r8, r7)
            int r9 = r25.getPaddingBottom()
            int r9 = java.lang.Math.max(r8, r9)
            int r10 = r7 + r9
            int r11 = r25.getPaddingWidth()
            E.f r12 = r0.f7176o
            r12.f760b = r7
            r12.f761c = r9
            r12.f762d = r11
            r12.f763e = r10
            r9 = r28
            r12.f764f = r9
            r9 = r29
            r12.f765g = r9
            int r9 = r25.getPaddingStart()
            int r9 = java.lang.Math.max(r8, r9)
            int r13 = r25.getPaddingEnd()
            int r13 = java.lang.Math.max(r8, r13)
            r14 = 1
            if (r9 > 0) goto L_0x005e
            if (r13 <= 0) goto L_0x0055
            goto L_0x005e
        L_0x0055:
            int r9 = r25.getPaddingLeft()
            int r9 = java.lang.Math.max(r8, r9)
            goto L_0x0075
        L_0x005e:
            android.content.Context r15 = r25.getContext()
            android.content.pm.ApplicationInfo r15 = r15.getApplicationInfo()
            int r15 = r15.flags
            r16 = 4194304(0x400000, float:5.877472E-39)
            r15 = r15 & r16
            if (r15 == 0) goto L_0x0075
            int r15 = r25.getLayoutDirection()
            if (r14 != r15) goto L_0x0075
            r9 = r13
        L_0x0075:
            int r4 = r4 - r11
            int r6 = r6 - r10
            int r10 = r12.f763e
            int r11 = r12.f762d
            int r12 = r25.getChildCount()
            r15 = 1073741824(0x40000000, float:2.0)
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r13) goto L_0x00a5
            if (r3 == 0) goto L_0x0097
            if (r3 == r15) goto L_0x008c
        L_0x0089:
            r17 = 0
            goto L_0x00b1
        L_0x008c:
            int r14 = r0.f7168f
            int r14 = r14 - r11
            int r14 = java.lang.Math.min(r14, r4)
            r17 = r14
            r14 = 1
            goto L_0x00b1
        L_0x0097:
            if (r12 != 0) goto L_0x00a3
            int r14 = r0.f7166d
            int r14 = java.lang.Math.max(r8, r14)
        L_0x009f:
            r17 = r14
        L_0x00a1:
            r14 = 2
            goto L_0x00b1
        L_0x00a3:
            r14 = 2
            goto L_0x0089
        L_0x00a5:
            if (r12 != 0) goto L_0x00ae
            int r14 = r0.f7166d
            int r14 = java.lang.Math.max(r8, r14)
            goto L_0x009f
        L_0x00ae:
            r17 = r4
            goto L_0x00a1
        L_0x00b1:
            if (r5 == r13) goto L_0x00d1
            if (r5 == 0) goto L_0x00c4
            if (r5 == r15) goto L_0x00ba
            r12 = 1
        L_0x00b8:
            r13 = 0
            goto L_0x00dc
        L_0x00ba:
            int r12 = r0.f7169g
            int r12 = r12 - r10
            int r12 = java.lang.Math.min(r12, r6)
            r13 = r12
            r12 = 1
            goto L_0x00dc
        L_0x00c4:
            if (r12 != 0) goto L_0x00cf
            int r12 = r0.f7167e
            int r12 = java.lang.Math.max(r8, r12)
        L_0x00cc:
            r13 = r12
        L_0x00cd:
            r12 = 2
            goto L_0x00dc
        L_0x00cf:
            r12 = 2
            goto L_0x00b8
        L_0x00d1:
            if (r12 != 0) goto L_0x00da
            int r12 = r0.f7167e
            int r12 = java.lang.Math.max(r8, r12)
            goto L_0x00cc
        L_0x00da:
            r13 = r6
            goto L_0x00cd
        L_0x00dc:
            int r15 = r26.q()
            C.f r8 = r1.f267s0
            r19 = r6
            r6 = r17
            if (r6 != r15) goto L_0x00ee
            int r15 = r26.k()
            if (r13 == r15) goto L_0x00f0
        L_0x00ee:
            r15 = 1
            goto L_0x00f2
        L_0x00f0:
            r15 = 0
            goto L_0x00f5
        L_0x00f2:
            r8.f470c = r15
            goto L_0x00f0
        L_0x00f5:
            r1.f213Y = r15
            r1.f214Z = r15
            int r15 = r0.f7168f
            int r15 = r15 - r11
            r17 = r8
            int[] r8 = r1.f192C
            r20 = r4
            r4 = 0
            r8[r4] = r15
            int r15 = r0.f7169g
            int r15 = r15 - r10
            r18 = 1
            r8[r18] = r15
            r1.f218b0 = r4
            r1.f220c0 = r4
            r1.M(r14)
            r1.O(r6)
            r1.N(r12)
            r1.L(r13)
            int r6 = r0.f7166d
            int r6 = r6 - r11
            if (r6 >= 0) goto L_0x0124
            r1.f218b0 = r4
            goto L_0x0126
        L_0x0124:
            r1.f218b0 = r6
        L_0x0126:
            int r6 = r0.f7167e
            int r6 = r6 - r10
            if (r6 >= 0) goto L_0x012e
            r1.f220c0 = r4
            goto L_0x0130
        L_0x012e:
            r1.f220c0 = r6
        L_0x0130:
            r1.f271x0 = r9
            r1.f272y0 = r7
            C.c r4 = r1.f266r0
            r4.getClass()
            E.f r6 = r1.f269u0
            java.util.ArrayList r7 = r1.f265q0
            int r7 = r7.size()
            int r9 = r26.q()
            int r10 = r26.k()
            r11 = 128(0x80, float:1.794E-43)
            boolean r11 = B.j.c(r2, r11)
            r12 = 64
            if (r11 != 0) goto L_0x015c
            boolean r2 = B.j.c(r2, r12)
            if (r2 == 0) goto L_0x015a
            goto L_0x015c
        L_0x015a:
            r2 = 0
            goto L_0x015d
        L_0x015c:
            r2 = 1
        L_0x015d:
            r13 = 3
            if (r2 == 0) goto L_0x01bc
            r15 = 0
        L_0x0161:
            if (r15 >= r7) goto L_0x01bc
            java.util.ArrayList r12 = r1.f265q0
            java.lang.Object r12 = r12.get(r15)
            B.d r12 = (B.d) r12
            int[] r14 = r12.f243p0
            r18 = 0
            r0 = r14[r18]
            if (r0 != r13) goto L_0x0177
            r0 = 1
        L_0x0174:
            r22 = 1
            goto L_0x0179
        L_0x0177:
            r0 = 0
            goto L_0x0174
        L_0x0179:
            r14 = r14[r22]
            if (r14 != r13) goto L_0x017f
            r14 = 1
            goto L_0x0180
        L_0x017f:
            r14 = 0
        L_0x0180:
            if (r0 == 0) goto L_0x018d
            if (r14 == 0) goto L_0x018d
            float r0 = r12.f211W
            r14 = 0
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 <= 0) goto L_0x018d
            r0 = 1
            goto L_0x018e
        L_0x018d:
            r0 = 0
        L_0x018e:
            boolean r14 = r12.x()
            if (r14 == 0) goto L_0x019a
            if (r0 == 0) goto L_0x019a
        L_0x0196:
            r0 = 1073741824(0x40000000, float:2.0)
            r2 = 0
            goto L_0x01be
        L_0x019a:
            boolean r14 = r12.y()
            if (r14 == 0) goto L_0x01a3
            if (r0 == 0) goto L_0x01a3
            goto L_0x0196
        L_0x01a3:
            boolean r0 = r12 instanceof B.g
            if (r0 == 0) goto L_0x01a8
            goto L_0x0196
        L_0x01a8:
            boolean r0 = r12.x()
            if (r0 != 0) goto L_0x0196
            boolean r0 = r12.y()
            if (r0 == 0) goto L_0x01b5
            goto L_0x0196
        L_0x01b5:
            int r15 = r15 + 1
            r0 = r25
            r12 = 64
            goto L_0x0161
        L_0x01bc:
            r0 = 1073741824(0x40000000, float:2.0)
        L_0x01be:
            if (r3 != r0) goto L_0x01c2
            if (r5 == r0) goto L_0x01c4
        L_0x01c2:
            if (r11 == 0) goto L_0x01c6
        L_0x01c4:
            r0 = 1
            goto L_0x01c7
        L_0x01c6:
            r0 = 0
        L_0x01c7:
            r0 = r0 & r2
            if (r0 == 0) goto L_0x042c
            r12 = 0
            r14 = r8[r12]
            r12 = r20
            int r12 = java.lang.Math.min(r14, r12)
            r14 = 1
            r8 = r8[r14]
            r15 = r19
            int r8 = java.lang.Math.min(r8, r15)
            r15 = 1073741824(0x40000000, float:2.0)
            if (r3 != r15) goto L_0x01ed
            int r13 = r26.q()
            if (r13 == r12) goto L_0x01ed
            r1.O(r12)
            C.f r12 = r1.f267s0
            r12.f469b = r14
        L_0x01ed:
            if (r5 != r15) goto L_0x01fc
            int r12 = r26.k()
            if (r12 == r8) goto L_0x01fc
            r1.L(r8)
            C.f r8 = r1.f267s0
            r8.f469b = r14
        L_0x01fc:
            if (r3 != r15) goto L_0x038a
            if (r5 != r15) goto L_0x038a
            r8 = r17
            boolean r12 = r8.f469b
            java.lang.Object r13 = r8.f471d
            B.e r13 = (B.e) r13
            if (r12 != 0) goto L_0x0211
            boolean r12 = r8.f470c
            if (r12 == 0) goto L_0x020f
            goto L_0x0211
        L_0x020f:
            r15 = 0
            goto L_0x0246
        L_0x0211:
            java.util.ArrayList r12 = r13.f265q0
            java.util.Iterator r12 = r12.iterator()
        L_0x0217:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L_0x0234
            java.lang.Object r14 = r12.next()
            B.d r14 = (B.d) r14
            r14.h()
            r15 = 0
            r14.f215a = r15
            C.l r2 = r14.f221d
            r2.n()
            C.n r2 = r14.f223e
            r2.m()
            goto L_0x0217
        L_0x0234:
            r15 = 0
            r13.h()
            r13.f215a = r15
            C.l r2 = r13.f221d
            r2.n()
            C.n r2 = r13.f223e
            r2.m()
            r8.f470c = r15
        L_0x0246:
            java.lang.Object r2 = r8.f472e
            B.e r2 = (B.e) r2
            r8.b(r2)
            r13.f213Y = r15
            r13.f214Z = r15
            int r2 = r13.j(r15)
            r12 = 1
            int r14 = r13.j(r12)
            boolean r12 = r8.f469b
            if (r12 == 0) goto L_0x0261
            r8.c()
        L_0x0261:
            int r12 = r13.r()
            int r15 = r13.s()
            r20 = r0
            C.l r0 = r13.f221d
            C.g r0 = r0.f508h
            r0.d(r12)
            C.n r0 = r13.f223e
            C.g r0 = r0.f508h
            r0.d(r15)
            r8.g()
            java.io.Serializable r0 = r8.f473f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r22 = r6
            r6 = 2
            if (r2 == r6) goto L_0x028c
            if (r14 != r6) goto L_0x0288
            goto L_0x028c
        L_0x0288:
            r23 = r9
        L_0x028a:
            r6 = 1
            goto L_0x02e1
        L_0x028c:
            if (r11 == 0) goto L_0x02a5
            java.util.Iterator r6 = r0.iterator()
        L_0x0292:
            boolean r23 = r6.hasNext()
            if (r23 == 0) goto L_0x02a5
            java.lang.Object r23 = r6.next()
            C.p r23 = (C.p) r23
            boolean r23 = r23.k()
            if (r23 != 0) goto L_0x0292
            r11 = 0
        L_0x02a5:
            if (r11 == 0) goto L_0x02c4
            r6 = 2
            if (r2 != r6) goto L_0x02c4
            r6 = 1
            r13.M(r6)
            r23 = r9
            r6 = 0
            int r9 = r8.d(r13, r6)
            r13.O(r9)
            C.l r6 = r13.f221d
            C.h r6 = r6.f505e
            int r9 = r13.q()
            r6.d(r9)
            goto L_0x02c6
        L_0x02c4:
            r23 = r9
        L_0x02c6:
            if (r11 == 0) goto L_0x028a
            r6 = 2
            if (r14 != r6) goto L_0x028a
            r6 = 1
            r13.N(r6)
            int r9 = r8.d(r13, r6)
            r13.L(r9)
            C.n r9 = r13.f223e
            C.h r9 = r9.f505e
            int r11 = r13.k()
            r9.d(r11)
        L_0x02e1:
            int[] r9 = r13.f243p0
            r24 = r10
            r11 = 0
            r10 = r9[r11]
            if (r10 == r6) goto L_0x02f0
            r6 = 4
            if (r10 != r6) goto L_0x02ee
            goto L_0x02f0
        L_0x02ee:
            r6 = 0
            goto L_0x0327
        L_0x02f0:
            int r6 = r13.q()
            int r6 = r6 + r12
            C.l r10 = r13.f221d
            C.g r10 = r10.f509i
            r10.d(r6)
            C.l r10 = r13.f221d
            C.h r10 = r10.f505e
            int r6 = r6 - r12
            r10.d(r6)
            r8.g()
            r6 = 1
            r9 = r9[r6]
            if (r9 == r6) goto L_0x030f
            r6 = 4
            if (r9 != r6) goto L_0x0323
        L_0x030f:
            int r6 = r13.k()
            int r6 = r6 + r15
            C.n r9 = r13.f223e
            C.g r9 = r9.f509i
            r9.d(r6)
            C.n r9 = r13.f223e
            C.h r9 = r9.f505e
            int r6 = r6 - r15
            r9.d(r6)
        L_0x0323:
            r8.g()
            r6 = 1
        L_0x0327:
            java.util.Iterator r8 = r0.iterator()
        L_0x032b:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0344
            java.lang.Object r9 = r8.next()
            C.p r9 = (C.p) r9
            B.d r10 = r9.f502b
            if (r10 != r13) goto L_0x0340
            boolean r10 = r9.f507g
            if (r10 != 0) goto L_0x0340
            goto L_0x032b
        L_0x0340:
            r9.e()
            goto L_0x032b
        L_0x0344:
            java.util.Iterator r0 = r0.iterator()
        L_0x0348:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x037d
            java.lang.Object r8 = r0.next()
            C.p r8 = (C.p) r8
            if (r6 != 0) goto L_0x035b
            B.d r9 = r8.f502b
            if (r9 != r13) goto L_0x035b
            goto L_0x0348
        L_0x035b:
            C.g r9 = r8.f508h
            boolean r9 = r9.j
            if (r9 != 0) goto L_0x0363
        L_0x0361:
            r0 = 0
            goto L_0x037e
        L_0x0363:
            C.g r9 = r8.f509i
            boolean r9 = r9.j
            if (r9 != 0) goto L_0x036e
            boolean r9 = r8 instanceof C.j
            if (r9 != 0) goto L_0x036e
            goto L_0x0361
        L_0x036e:
            C.h r9 = r8.f505e
            boolean r9 = r9.j
            if (r9 != 0) goto L_0x0348
            boolean r9 = r8 instanceof C.d
            if (r9 != 0) goto L_0x0348
            boolean r8 = r8 instanceof C.j
            if (r8 != 0) goto L_0x0348
            goto L_0x0361
        L_0x037d:
            r0 = 1
        L_0x037e:
            r13.M(r2)
            r13.N(r14)
            r6 = r0
            r0 = 1073741824(0x40000000, float:2.0)
            r2 = 2
            goto L_0x041c
        L_0x038a:
            r20 = r0
            r22 = r6
            r23 = r9
            r24 = r10
            r8 = r17
            boolean r0 = r8.f469b
            java.lang.Object r2 = r8.f471d
            B.e r2 = (B.e) r2
            if (r0 == 0) goto L_0x03eb
            java.util.ArrayList r0 = r2.f265q0
            java.util.Iterator r0 = r0.iterator()
        L_0x03a2:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x03cb
            java.lang.Object r6 = r0.next()
            B.d r6 = (B.d) r6
            r6.h()
            r9 = 0
            r6.f215a = r9
            C.l r10 = r6.f221d
            C.h r12 = r10.f505e
            r12.j = r9
            r10.f507g = r9
            r10.n()
            C.n r6 = r6.f223e
            C.h r10 = r6.f505e
            r10.j = r9
            r6.f507g = r9
            r6.m()
            goto L_0x03a2
        L_0x03cb:
            r9 = 0
            r2.h()
            r2.f215a = r9
            C.l r0 = r2.f221d
            C.h r6 = r0.f505e
            r6.j = r9
            r0.f507g = r9
            r0.n()
            C.n r0 = r2.f223e
            C.h r6 = r0.f505e
            r6.j = r9
            r0.f507g = r9
            r0.m()
            r8.c()
            goto L_0x03ec
        L_0x03eb:
            r9 = 0
        L_0x03ec:
            java.lang.Object r0 = r8.f472e
            B.e r0 = (B.e) r0
            r8.b(r0)
            r2.f213Y = r9
            r2.f214Z = r9
            C.l r0 = r2.f221d
            C.g r0 = r0.f508h
            r0.d(r9)
            C.n r0 = r2.f223e
            C.g r0 = r0.f508h
            r0.d(r9)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r3 != r0) goto L_0x0410
            boolean r2 = r1.T(r9, r11)
            r6 = r2
            r2 = 1
            goto L_0x0412
        L_0x0410:
            r2 = 0
            r6 = 1
        L_0x0412:
            if (r5 != r0) goto L_0x041c
            r8 = 1
            boolean r9 = r1.T(r8, r11)
            r6 = r6 & r9
            int r2 = r2 + 1
        L_0x041c:
            if (r6 == 0) goto L_0x0436
            if (r3 != r0) goto L_0x0422
            r3 = 1
            goto L_0x0423
        L_0x0422:
            r3 = 0
        L_0x0423:
            if (r5 != r0) goto L_0x0427
            r0 = 1
            goto L_0x0428
        L_0x0427:
            r0 = 0
        L_0x0428:
            r1.P(r3, r0)
            goto L_0x0436
        L_0x042c:
            r20 = r0
            r22 = r6
            r23 = r9
            r24 = r10
            r2 = 0
            r6 = 0
        L_0x0436:
            if (r6 == 0) goto L_0x043b
            r0 = 2
            if (r2 == r0) goto L_0x06d6
        L_0x043b:
            int r0 = r1.f256D0
            if (r7 <= 0) goto L_0x0509
            java.util.ArrayList r2 = r1.f265q0
            int r2 = r2.size()
            r3 = 64
            boolean r3 = r1.W(r3)
            E.f r5 = r1.f269u0
            r15 = 0
        L_0x044e:
            if (r15 >= r2) goto L_0x04e3
            java.util.ArrayList r6 = r1.f265q0
            java.lang.Object r6 = r6.get(r15)
            B.d r6 = (B.d) r6
            boolean r8 = r6 instanceof B.h
            if (r8 == 0) goto L_0x0460
        L_0x045c:
            r8 = 3
            r10 = 0
            goto L_0x04df
        L_0x0460:
            boolean r8 = r6 instanceof B.a
            if (r8 == 0) goto L_0x0465
            goto L_0x045c
        L_0x0465:
            boolean r8 = r6.f195F
            if (r8 == 0) goto L_0x046a
            goto L_0x045c
        L_0x046a:
            if (r3 == 0) goto L_0x0481
            C.l r8 = r6.f221d
            if (r8 == 0) goto L_0x0481
            C.n r9 = r6.f223e
            if (r9 == 0) goto L_0x0481
            C.h r8 = r8.f505e
            boolean r8 = r8.j
            if (r8 == 0) goto L_0x0481
            C.h r8 = r9.f505e
            boolean r8 = r8.j
            if (r8 == 0) goto L_0x0481
            goto L_0x045c
        L_0x0481:
            r8 = 0
            int r9 = r6.j(r8)
            r8 = 1
            int r10 = r6.j(r8)
            r11 = 3
            if (r9 != r11) goto L_0x049a
            int r12 = r6.f245r
            if (r12 == r8) goto L_0x049a
            if (r10 != r11) goto L_0x049a
            int r11 = r6.f246s
            if (r11 == r8) goto L_0x049a
            r11 = 1
            goto L_0x049b
        L_0x049a:
            r11 = 0
        L_0x049b:
            if (r11 != 0) goto L_0x04d6
            boolean r12 = r1.W(r8)
            if (r12 == 0) goto L_0x04d6
            boolean r8 = r6 instanceof B.g
            if (r8 != 0) goto L_0x04d6
            r8 = 3
            if (r9 != r8) goto L_0x04b7
            int r12 = r6.f245r
            if (r12 != 0) goto L_0x04b7
            if (r10 == r8) goto L_0x04b7
            boolean r12 = r6.x()
            if (r12 != 0) goto L_0x04b7
            r11 = 1
        L_0x04b7:
            if (r10 != r8) goto L_0x04c6
            int r12 = r6.f246s
            if (r12 != 0) goto L_0x04c6
            if (r9 == r8) goto L_0x04c6
            boolean r12 = r6.x()
            if (r12 != 0) goto L_0x04c6
            r11 = 1
        L_0x04c6:
            if (r9 == r8) goto L_0x04cd
            if (r10 != r8) goto L_0x04cb
            goto L_0x04cd
        L_0x04cb:
            r10 = 0
            goto L_0x04d8
        L_0x04cd:
            float r9 = r6.f211W
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x04d8
            r11 = 1
            goto L_0x04d8
        L_0x04d6:
            r8 = 3
            goto L_0x04cb
        L_0x04d8:
            if (r11 == 0) goto L_0x04db
            goto L_0x04df
        L_0x04db:
            r9 = 0
            r4.y(r9, r6, r5)
        L_0x04df:
            int r15 = r15 + 1
            goto L_0x044e
        L_0x04e3:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r5.f759a
            int r3 = r2.getChildCount()
            r15 = 0
        L_0x04ea:
            if (r15 >= r3) goto L_0x04f2
            r2.getChildAt(r15)
            int r15 = r15 + 1
            goto L_0x04ea
        L_0x04f2:
            java.util.ArrayList r2 = r2.f7164b
            int r3 = r2.size()
            if (r3 <= 0) goto L_0x0509
            r15 = 0
        L_0x04fb:
            if (r15 >= r3) goto L_0x0509
            java.lang.Object r5 = r2.get(r15)
            E.c r5 = (E.c) r5
            r5.getClass()
            int r15 = r15 + 1
            goto L_0x04fb
        L_0x0509:
            r4.F(r1)
            java.lang.Object r2 = r4.f463b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            r5 = r23
            r6 = r24
            r15 = 0
            if (r7 <= 0) goto L_0x051e
            r4.B(r1, r15, r5, r6)
        L_0x051e:
            if (r3 <= 0) goto L_0x06cc
            int[] r7 = r1.f243p0
            r8 = r7[r15]
            r9 = 2
            if (r8 != r9) goto L_0x052a
            r8 = 1
        L_0x0528:
            r10 = 1
            goto L_0x052c
        L_0x052a:
            r8 = 0
            goto L_0x0528
        L_0x052c:
            r7 = r7[r10]
            if (r7 != r9) goto L_0x0532
            r7 = 1
            goto L_0x0533
        L_0x0532:
            r7 = 0
        L_0x0533:
            int r9 = r26.q()
            java.lang.Object r10 = r4.f465d
            B.e r10 = (B.e) r10
            int r11 = r10.f218b0
            int r9 = java.lang.Math.max(r9, r11)
            int r11 = r26.k()
            int r10 = r10.f220c0
            int r10 = java.lang.Math.max(r11, r10)
            r11 = 0
            r12 = 0
        L_0x054d:
            if (r11 >= r3) goto L_0x05dc
            java.lang.Object r14 = r2.get(r11)
            B.d r14 = (B.d) r14
            boolean r15 = r14 instanceof B.g
            if (r15 != 0) goto L_0x055f
            r16 = r0
            r1 = r22
            goto L_0x05d1
        L_0x055f:
            int r15 = r14.q()
            int r13 = r14.k()
            r16 = r0
            r1 = r22
            r0 = 1
            boolean r19 = r4.y(r0, r14, r1)
            r0 = r12 | r19
            int r12 = r14.q()
            r19 = r0
            int r0 = r14.k()
            if (r12 == r15) goto L_0x05a3
            r14.O(r12)
            if (r8 == 0) goto L_0x05a1
            int r12 = r14.r()
            int r15 = r14.f209U
            int r12 = r12 + r15
            if (r12 <= r9) goto L_0x05a1
            int r12 = r14.r()
            int r15 = r14.f209U
            int r12 = r12 + r15
            r15 = 4
            B.c r19 = r14.i(r15)
            int r15 = r19.e()
            int r15 = r15 + r12
            int r9 = java.lang.Math.max(r9, r15)
        L_0x05a1:
            r15 = 1
            goto L_0x05a5
        L_0x05a3:
            r15 = r19
        L_0x05a5:
            if (r0 == r13) goto L_0x05cb
            r14.L(r0)
            if (r7 == 0) goto L_0x05ca
            int r0 = r14.s()
            int r12 = r14.f210V
            int r0 = r0 + r12
            if (r0 <= r10) goto L_0x05ca
            int r0 = r14.s()
            int r12 = r14.f210V
            int r0 = r0 + r12
            r12 = 5
            B.c r12 = r14.i(r12)
            int r12 = r12.e()
            int r12 = r12 + r0
            int r10 = java.lang.Math.max(r10, r12)
        L_0x05ca:
            r15 = 1
        L_0x05cb:
            B.g r14 = (B.g) r14
            boolean r0 = r14.f322y0
            r0 = r0 | r15
            r12 = r0
        L_0x05d1:
            int r11 = r11 + 1
            r22 = r1
            r0 = r16
            r15 = 0
            r1 = r26
            goto L_0x054d
        L_0x05dc:
            r16 = r0
            r1 = r22
            r0 = 0
        L_0x05e1:
            r15 = 2
            if (r0 >= r15) goto L_0x06c8
            r11 = 0
        L_0x05e5:
            if (r11 >= r3) goto L_0x06ad
            java.lang.Object r13 = r2.get(r11)
            B.d r13 = (B.d) r13
            boolean r14 = r13 instanceof B.i
            if (r14 == 0) goto L_0x05f5
            boolean r14 = r13 instanceof B.g
            if (r14 == 0) goto L_0x0618
        L_0x05f5:
            boolean r14 = r13 instanceof B.h
            if (r14 == 0) goto L_0x05fa
            goto L_0x0618
        L_0x05fa:
            int r14 = r13.g0
            r15 = 8
            if (r14 != r15) goto L_0x0601
            goto L_0x0618
        L_0x0601:
            if (r20 == 0) goto L_0x0614
            C.l r14 = r13.f221d
            C.h r14 = r14.f505e
            boolean r14 = r14.j
            if (r14 == 0) goto L_0x0614
            C.n r14 = r13.f223e
            C.h r14 = r14.f505e
            boolean r14 = r14.j
            if (r14 == 0) goto L_0x0614
            goto L_0x0618
        L_0x0614:
            boolean r14 = r13 instanceof B.g
            if (r14 == 0) goto L_0x0622
        L_0x0618:
            r22 = r1
            r19 = r2
            r21 = r3
            r14 = 4
            r15 = 5
            goto L_0x06a2
        L_0x0622:
            int r14 = r13.q()
            int r15 = r13.k()
            r19 = r2
            int r2 = r13.f216a0
            r21 = r3
            r3 = 1
            if (r0 != r3) goto L_0x0634
            r3 = 2
        L_0x0634:
            boolean r3 = r4.y(r3, r13, r1)
            r3 = r3 | r12
            int r12 = r13.q()
            r22 = r1
            int r1 = r13.k()
            if (r12 == r14) goto L_0x066c
            r13.O(r12)
            if (r8 == 0) goto L_0x0669
            int r3 = r13.r()
            int r12 = r13.f209U
            int r3 = r3 + r12
            if (r3 <= r9) goto L_0x0669
            int r3 = r13.r()
            int r12 = r13.f209U
            int r3 = r3 + r12
            r14 = 4
            B.c r12 = r13.i(r14)
            int r12 = r12.e()
            int r12 = r12 + r3
            int r9 = java.lang.Math.max(r9, r12)
            goto L_0x066a
        L_0x0669:
            r14 = 4
        L_0x066a:
            r3 = 1
            goto L_0x066d
        L_0x066c:
            r14 = 4
        L_0x066d:
            if (r1 == r15) goto L_0x0696
            r13.L(r1)
            if (r7 == 0) goto L_0x0693
            int r1 = r13.s()
            int r3 = r13.f210V
            int r1 = r1 + r3
            if (r1 <= r10) goto L_0x0693
            int r1 = r13.s()
            int r3 = r13.f210V
            int r1 = r1 + r3
            r15 = 5
            B.c r3 = r13.i(r15)
            int r3 = r3.e()
            int r3 = r3 + r1
            int r10 = java.lang.Math.max(r10, r3)
            goto L_0x0694
        L_0x0693:
            r15 = 5
        L_0x0694:
            r3 = 1
            goto L_0x0697
        L_0x0696:
            r15 = 5
        L_0x0697:
            boolean r1 = r13.f194E
            if (r1 == 0) goto L_0x06a1
            int r1 = r13.f216a0
            if (r2 == r1) goto L_0x06a1
            r12 = 1
            goto L_0x06a2
        L_0x06a1:
            r12 = r3
        L_0x06a2:
            int r11 = r11 + 1
            r2 = r19
            r3 = r21
            r1 = r22
            r15 = 2
            goto L_0x05e5
        L_0x06ad:
            r22 = r1
            r19 = r2
            r21 = r3
            r14 = 4
            r15 = 5
            if (r12 == 0) goto L_0x06c8
            int r0 = r0 + 1
            r1 = r26
            r2 = r22
            r4.B(r1, r0, r5, r6)
            r1 = r2
            r2 = r19
            r3 = r21
            r12 = 0
            goto L_0x05e1
        L_0x06c8:
            r1 = r26
            r0 = r16
        L_0x06cc:
            r1.f256D0 = r0
            r0 = 512(0x200, float:7.175E-43)
            boolean r0 = r1.W(r0)
            z.C1894c.f24562q = r0
        L_0x06d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.k(B.e, int, int, int):void");
    }

    public final void l(d dVar, E.e eVar, SparseArray sparseArray, int i6, int i9) {
        View view = (View) this.f7163a.get(i6);
        d dVar2 = (d) sparseArray.get(i6);
        if (dVar2 != null && view != null && (view.getLayoutParams() instanceof E.e)) {
            eVar.f726c0 = true;
            if (i9 == 6) {
                E.e eVar2 = (E.e) view.getLayoutParams();
                eVar2.f726c0 = true;
                eVar2.f749p0.f194E = true;
            }
            dVar.i(6).b(dVar2.i(i9), eVar.f699D, eVar.f698C, true);
            dVar.f194E = true;
            dVar.i(3).j();
            dVar.i(5).j();
        }
    }

    public void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            E.e eVar = (E.e) childAt.getLayoutParams();
            d dVar = eVar.f749p0;
            if (childAt.getVisibility() != 8 || eVar.f728d0 || eVar.e0 || isInEditMode) {
                int r7 = dVar.r();
                int s3 = dVar.s();
                childAt.layout(r7, s3, dVar.q() + r7, dVar.k() + s3);
            }
        }
        ArrayList arrayList = this.f7164b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((E.c) arrayList.get(i13)).getClass();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v113, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v13, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x030b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x032c  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0349  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0370  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x038e  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x03b4  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x03c1  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x03e4  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x03ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r24, int r25) {
        /*
            r23 = this;
            r6 = r23
            r7 = r24
            r8 = r25
            boolean r0 = r6.f7170h
            r6.f7170h = r0
            r9 = 0
            r10 = 1
            if (r0 != 0) goto L_0x0025
            int r0 = r23.getChildCount()
            r1 = 0
        L_0x0013:
            if (r1 >= r0) goto L_0x0025
            android.view.View r2 = r6.getChildAt(r1)
            boolean r2 = r2.isLayoutRequested()
            if (r2 == 0) goto L_0x0022
            r6.f7170h = r10
            goto L_0x0025
        L_0x0022:
            int r1 = r1 + 1
            goto L_0x0013
        L_0x0025:
            android.content.Context r0 = r23.getContext()
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()
            int r0 = r0.flags
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x003c
            int r0 = r23.getLayoutDirection()
            if (r10 != r0) goto L_0x003c
            r0 = 1
            goto L_0x003d
        L_0x003c:
            r0 = 0
        L_0x003d:
            B.e r11 = r6.f7165c
            r11.v0 = r0
            boolean r0 = r6.f7170h
            if (r0 == 0) goto L_0x059b
            r6.f7170h = r9
            int r0 = r23.getChildCount()
            r1 = 0
        L_0x004c:
            if (r1 >= r0) goto L_0x005d
            android.view.View r2 = r6.getChildAt(r1)
            boolean r2 = r2.isLayoutRequested()
            if (r2 == 0) goto L_0x005a
            r12 = 1
            goto L_0x005e
        L_0x005a:
            int r1 = r1 + 1
            goto L_0x004c
        L_0x005d:
            r12 = 0
        L_0x005e:
            if (r12 == 0) goto L_0x0594
            boolean r13 = r23.isInEditMode()
            int r14 = r23.getChildCount()
            r0 = 0
        L_0x0069:
            if (r0 >= r14) goto L_0x007c
            android.view.View r1 = r6.getChildAt(r0)
            B.d r1 = r6.h(r1)
            if (r1 != 0) goto L_0x0076
            goto L_0x0079
        L_0x0076:
            r1.C()
        L_0x0079:
            int r0 = r0 + 1
            goto L_0x0069
        L_0x007c:
            r0 = 0
            r15 = -1
            if (r13 == 0) goto L_0x0106
            r1 = 0
        L_0x0081:
            if (r1 >= r14) goto L_0x0106
            android.view.View r2 = r6.getChildAt(r1)
            android.content.res.Resources r3 = r23.getResources()     // Catch:{ NotFoundException -> 0x0101 }
            int r4 = r2.getId()     // Catch:{ NotFoundException -> 0x0101 }
            java.lang.String r3 = r3.getResourceName(r4)     // Catch:{ NotFoundException -> 0x0101 }
            int r4 = r2.getId()     // Catch:{ NotFoundException -> 0x0101 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ NotFoundException -> 0x0101 }
            boolean r5 = r3 instanceof java.lang.String     // Catch:{ NotFoundException -> 0x0101 }
            if (r5 == 0) goto L_0x00bf
            java.util.HashMap r5 = r6.f7174m     // Catch:{ NotFoundException -> 0x0101 }
            if (r5 != 0) goto L_0x00aa
            java.util.HashMap r5 = new java.util.HashMap     // Catch:{ NotFoundException -> 0x0101 }
            r5.<init>()     // Catch:{ NotFoundException -> 0x0101 }
            r6.f7174m = r5     // Catch:{ NotFoundException -> 0x0101 }
        L_0x00aa:
            java.lang.String r5 = "/"
            int r5 = r3.indexOf(r5)     // Catch:{ NotFoundException -> 0x0101 }
            if (r5 == r15) goto L_0x00b9
            int r5 = r5 + 1
            java.lang.String r5 = r3.substring(r5)     // Catch:{ NotFoundException -> 0x0101 }
            goto L_0x00ba
        L_0x00b9:
            r5 = r3
        L_0x00ba:
            java.util.HashMap r10 = r6.f7174m     // Catch:{ NotFoundException -> 0x0101 }
            r10.put(r5, r4)     // Catch:{ NotFoundException -> 0x0101 }
        L_0x00bf:
            r4 = 47
            int r4 = r3.indexOf(r4)     // Catch:{ NotFoundException -> 0x0101 }
            if (r4 == r15) goto L_0x00cd
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)     // Catch:{ NotFoundException -> 0x0101 }
        L_0x00cd:
            int r2 = r2.getId()     // Catch:{ NotFoundException -> 0x0101 }
            if (r2 != 0) goto L_0x00d5
        L_0x00d3:
            r2 = r11
            goto L_0x00ff
        L_0x00d5:
            android.util.SparseArray r4 = r6.f7163a     // Catch:{ NotFoundException -> 0x0101 }
            java.lang.Object r4 = r4.get(r2)     // Catch:{ NotFoundException -> 0x0101 }
            android.view.View r4 = (android.view.View) r4     // Catch:{ NotFoundException -> 0x0101 }
            if (r4 != 0) goto L_0x00f0
            android.view.View r4 = r6.findViewById(r2)     // Catch:{ NotFoundException -> 0x0101 }
            if (r4 == 0) goto L_0x00f0
            if (r4 == r6) goto L_0x00f0
            android.view.ViewParent r2 = r4.getParent()     // Catch:{ NotFoundException -> 0x0101 }
            if (r2 != r6) goto L_0x00f0
            r6.onViewAdded(r4)     // Catch:{ NotFoundException -> 0x0101 }
        L_0x00f0:
            if (r4 != r6) goto L_0x00f3
            goto L_0x00d3
        L_0x00f3:
            if (r4 != 0) goto L_0x00f7
            r2 = r0
            goto L_0x00ff
        L_0x00f7:
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()     // Catch:{ NotFoundException -> 0x0101 }
            E.e r2 = (E.e) r2     // Catch:{ NotFoundException -> 0x0101 }
            B.d r2 = r2.f749p0     // Catch:{ NotFoundException -> 0x0101 }
        L_0x00ff:
            r2.f228h0 = r3     // Catch:{ NotFoundException -> 0x0101 }
        L_0x0101:
            int r1 = r1 + 1
            r10 = 1
            goto L_0x0081
        L_0x0106:
            int r1 = r6.f7173l
            if (r1 == r15) goto L_0x0117
            r1 = 0
        L_0x010b:
            if (r1 >= r14) goto L_0x0117
            android.view.View r2 = r6.getChildAt(r1)
            r2.getId()
            int r1 = r1 + 1
            goto L_0x010b
        L_0x0117:
            E.o r1 = r6.j
            if (r1 == 0) goto L_0x011e
            r1.a(r6)
        L_0x011e:
            java.util.ArrayList r1 = r11.f265q0
            r1.clear()
            java.util.ArrayList r1 = r6.f7164b
            int r2 = r1.size()
            if (r2 <= 0) goto L_0x01d2
            r3 = 0
        L_0x012c:
            if (r3 >= r2) goto L_0x01d2
            java.lang.Object r4 = r1.get(r3)
            E.c r4 = (E.c) r4
            boolean r5 = r4.isInEditMode()
            if (r5 == 0) goto L_0x013f
            java.lang.String r5 = r4.f692e
            r4.setIds(r5)
        L_0x013f:
            B.i r5 = r4.f691d
            if (r5 != 0) goto L_0x0147
            r17 = r1
            goto L_0x01c9
        L_0x0147:
            r5.f329r0 = r9
            B.d[] r5 = r5.f328q0
            java.util.Arrays.fill(r5, r0)
            r5 = 0
        L_0x014f:
            int r0 = r4.f689b
            if (r5 >= r0) goto L_0x01c2
            int[] r0 = r4.f688a
            r0 = r0[r5]
            android.util.SparseArray r15 = r6.f7163a
            java.lang.Object r15 = r15.get(r0)
            android.view.View r15 = (android.view.View) r15
            if (r15 != 0) goto L_0x0187
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.HashMap r9 = r4.f694g
            java.lang.Object r0 = r9.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            int r10 = r4.f(r6, r0)
            if (r10 == 0) goto L_0x0187
            int[] r15 = r4.f688a
            r15[r5] = r10
            java.lang.Integer r15 = java.lang.Integer.valueOf(r10)
            r9.put(r15, r0)
            android.util.SparseArray r0 = r6.f7163a
            java.lang.Object r0 = r0.get(r10)
            r15 = r0
            android.view.View r15 = (android.view.View) r15
        L_0x0187:
            if (r15 == 0) goto L_0x01b9
            B.i r0 = r4.f691d
            B.d r9 = r6.h(r15)
            r0.getClass()
            if (r9 == r0) goto L_0x01b9
            if (r9 != 0) goto L_0x0197
            goto L_0x01b9
        L_0x0197:
            int r10 = r0.f329r0
            r15 = 1
            int r10 = r10 + r15
            B.d[] r15 = r0.f328q0
            r17 = r1
            int r1 = r15.length
            if (r10 <= r1) goto L_0x01ae
            int r1 = r15.length
            r10 = 2
            int r1 = r1 * 2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r15, r1)
            B.d[] r1 = (B.d[]) r1
            r0.f328q0 = r1
        L_0x01ae:
            B.d[] r1 = r0.f328q0
            int r10 = r0.f329r0
            r1[r10] = r9
            r1 = 1
            int r10 = r10 + r1
            r0.f329r0 = r10
            goto L_0x01bb
        L_0x01b9:
            r17 = r1
        L_0x01bb:
            int r5 = r5 + 1
            r1 = r17
            r9 = 0
            r15 = -1
            goto L_0x014f
        L_0x01c2:
            r17 = r1
            B.i r0 = r4.f691d
            r0.S()
        L_0x01c9:
            int r3 = r3 + 1
            r1 = r17
            r0 = 0
            r9 = 0
            r15 = -1
            goto L_0x012c
        L_0x01d2:
            r0 = 0
        L_0x01d3:
            if (r0 >= r14) goto L_0x01db
            r6.getChildAt(r0)
            int r0 = r0 + 1
            goto L_0x01d3
        L_0x01db:
            android.util.SparseArray r9 = r6.f7175n
            r9.clear()
            r0 = 0
            r9.put(r0, r11)
            int r0 = r23.getId()
            r9.put(r0, r11)
            r0 = 0
        L_0x01ec:
            if (r0 >= r14) goto L_0x0200
            android.view.View r1 = r6.getChildAt(r0)
            B.d r2 = r6.h(r1)
            int r1 = r1.getId()
            r9.put(r1, r2)
            int r0 = r0 + 1
            goto L_0x01ec
        L_0x0200:
            r10 = 0
        L_0x0201:
            if (r10 >= r14) goto L_0x0594
            android.view.View r0 = r6.getChildAt(r10)
            B.d r15 = r6.h(r0)
            if (r15 != 0) goto L_0x0214
        L_0x020d:
            r16 = r14
            r0 = 2
            r3 = 1
            r4 = -1
            goto L_0x0588
        L_0x0214:
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r5 = r1
            E.e r5 = (E.e) r5
            java.util.ArrayList r1 = r11.f265q0
            r1.add(r15)
            B.d r1 = r15.f208T
            if (r1 == 0) goto L_0x022e
            B.e r1 = (B.e) r1
            java.util.ArrayList r1 = r1.f265q0
            r1.remove(r15)
            r15.C()
        L_0x022e:
            r15.f208T = r11
            r5.a()
            int r1 = r0.getVisibility()
            r15.g0 = r1
            r15.f225f0 = r0
            boolean r1 = r0 instanceof E.c
            if (r1 == 0) goto L_0x0246
            E.c r0 = (E.c) r0
            boolean r1 = r11.v0
            r0.h(r15, r1)
        L_0x0246:
            boolean r0 = r5.f728d0
            if (r0 == 0) goto L_0x027b
            B.h r15 = (B.h) r15
            int r0 = r5.f743m0
            int r1 = r5.f745n0
            float r2 = r5.f747o0
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x0264
            if (r4 <= 0) goto L_0x0262
            r15.f323q0 = r2
            r2 = -1
            r15.f324r0 = r2
            r15.f325s0 = r2
            goto L_0x020d
        L_0x0262:
            r2 = -1
            goto L_0x020d
        L_0x0264:
            r2 = -1
            if (r0 == r2) goto L_0x0270
            if (r0 <= r2) goto L_0x020d
            r15.f323q0 = r3
            r15.f324r0 = r0
            r15.f325s0 = r2
            goto L_0x020d
        L_0x0270:
            if (r1 == r2) goto L_0x020d
            if (r1 <= r2) goto L_0x020d
            r15.f323q0 = r3
            r15.f324r0 = r2
            r15.f325s0 = r1
            goto L_0x020d
        L_0x027b:
            int r0 = r5.f731f0
            int r1 = r5.g0
            int r2 = r5.f734h0
            int r3 = r5.f736i0
            int r4 = r5.f737j0
            r16 = r14
            int r14 = r5.f739k0
            float r7 = r5.f741l0
            int r8 = r5.f748p
            r6 = -1
            if (r8 == r6) goto L_0x02b0
            java.lang.Object r0 = r9.get(r8)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x02ad
            float r0 = r5.f751r
            int r1 = r5.f750q
            r19 = 7
            r21 = 0
            r17 = r15
            r18 = r19
            r20 = r1
            r17.v(r18, r19, r20, r21, r22)
            r15.f193D = r0
        L_0x02ad:
            r14 = r5
            goto L_0x03ee
        L_0x02b0:
            if (r0 == r6) goto L_0x02ce
            java.lang.Object r0 = r9.get(r0)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x02cc
            int r0 = r5.leftMargin
            r17 = r15
            r1 = 2
            r18 = r1
            r19 = r1
            r20 = r0
            r21 = r4
            r17.v(r18, r19, r20, r21, r22)
        L_0x02cc:
            r0 = -1
            goto L_0x02ed
        L_0x02ce:
            r0 = -1
            if (r1 == r0) goto L_0x02ed
            java.lang.Object r0 = r9.get(r1)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x02cc
            int r0 = r5.leftMargin
            r17 = r15
            r1 = 2
            r18 = r1
            r1 = 4
            r19 = r1
            r20 = r0
            r21 = r4
            r17.v(r18, r19, r20, r21, r22)
            goto L_0x02cc
        L_0x02ed:
            if (r2 == r0) goto L_0x030b
            java.lang.Object r0 = r9.get(r2)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x0327
            int r0 = r5.rightMargin
            r17 = r15
            r1 = 4
            r18 = r1
            r1 = 2
            r19 = r1
            r20 = r0
            r21 = r14
            r17.v(r18, r19, r20, r21, r22)
            goto L_0x0327
        L_0x030b:
            if (r3 == r0) goto L_0x0327
            java.lang.Object r0 = r9.get(r3)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x0327
            int r0 = r5.rightMargin
            r17 = r15
            r1 = 4
            r18 = r1
            r19 = r1
            r20 = r0
            r21 = r14
            r17.v(r18, r19, r20, r21, r22)
        L_0x0327:
            int r0 = r5.f735i
            r1 = -1
            if (r0 == r1) goto L_0x0349
            java.lang.Object r0 = r9.get(r0)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x036b
            int r0 = r5.topMargin
            int r1 = r5.x
            r17 = r15
            r2 = 3
            r18 = r2
            r19 = r2
            r20 = r0
            r21 = r1
            r17.v(r18, r19, r20, r21, r22)
            goto L_0x036b
        L_0x0349:
            int r0 = r5.j
            r1 = -1
            if (r0 == r1) goto L_0x036b
            java.lang.Object r0 = r9.get(r0)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x036b
            int r0 = r5.topMargin
            int r1 = r5.x
            r17 = r15
            r2 = 3
            r18 = r2
            r2 = 5
            r19 = r2
            r20 = r0
            r21 = r1
            r17.v(r18, r19, r20, r21, r22)
        L_0x036b:
            int r0 = r5.f738k
            r1 = -1
            if (r0 == r1) goto L_0x038e
            java.lang.Object r0 = r9.get(r0)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x03af
            int r0 = r5.bottomMargin
            int r1 = r5.f758z
            r17 = r15
            r2 = 5
            r18 = r2
            r2 = 3
            r19 = r2
            r20 = r0
            r21 = r1
            r17.v(r18, r19, r20, r21, r22)
            goto L_0x03af
        L_0x038e:
            int r0 = r5.f740l
            r1 = -1
            if (r0 == r1) goto L_0x03af
            java.lang.Object r0 = r9.get(r0)
            r22 = r0
            B.d r22 = (B.d) r22
            if (r22 == 0) goto L_0x03af
            int r0 = r5.bottomMargin
            int r1 = r5.f758z
            r17 = r15
            r2 = 5
            r18 = r2
            r19 = r2
            r20 = r0
            r21 = r1
            r17.v(r18, r19, r20, r21, r22)
        L_0x03af:
            int r4 = r5.f742m
            r6 = -1
            if (r4 == r6) goto L_0x03c1
            r8 = 6
            r0 = r23
            r1 = r15
            r2 = r5
            r3 = r9
            r14 = r5
            r5 = r8
            r0.l(r1, r2, r3, r4, r5)
        L_0x03bf:
            r0 = 0
            goto L_0x03e0
        L_0x03c1:
            r14 = r5
            int r4 = r14.f744n
            if (r4 == r6) goto L_0x03d1
            r0 = r23
            r1 = r15
            r2 = r14
            r3 = r9
            r8 = 3
            r5 = r8
            r0.l(r1, r2, r3, r4, r5)
            goto L_0x03bf
        L_0x03d1:
            int r4 = r14.f746o
            if (r4 == r6) goto L_0x03bf
            r0 = r23
            r1 = r15
            r2 = r14
            r3 = r9
            r6 = 5
            r5 = r6
            r0.l(r1, r2, r3, r4, r5)
            goto L_0x03bf
        L_0x03e0:
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 < 0) goto L_0x03e6
            r15.f222d0 = r7
        L_0x03e6:
            float r1 = r14.f701F
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x03ee
            r15.e0 = r1
        L_0x03ee:
            if (r13 == 0) goto L_0x03ff
            int r0 = r14.f714T
            r1 = -1
            if (r0 != r1) goto L_0x03f9
            int r2 = r14.f715U
            if (r2 == r1) goto L_0x03ff
        L_0x03f9:
            int r1 = r14.f715U
            r15.f213Y = r0
            r15.f214Z = r1
        L_0x03ff:
            boolean r0 = r14.f722a0
            r1 = 3
            r2 = 4
            r3 = -2
            if (r0 != 0) goto L_0x0432
            int r0 = r14.width
            r4 = -1
            if (r0 != r4) goto L_0x042a
            boolean r0 = r14.f717W
            if (r0 == 0) goto L_0x0414
            r15.M(r1)
        L_0x0412:
            r0 = 2
            goto L_0x0418
        L_0x0414:
            r15.M(r2)
            goto L_0x0412
        L_0x0418:
            B.c r0 = r15.i(r0)
            int r4 = r14.leftMargin
            r0.f187g = r4
            r0 = 4
            B.c r0 = r15.i(r0)
            int r4 = r14.rightMargin
            r0.f187g = r4
            goto L_0x0443
        L_0x042a:
            r15.M(r1)
            r0 = 0
            r15.O(r0)
            goto L_0x0443
        L_0x0432:
            r0 = 1
            r15.M(r0)
            int r0 = r14.width
            r15.O(r0)
            int r0 = r14.width
            if (r0 != r3) goto L_0x0443
            r0 = 2
            r15.M(r0)
        L_0x0443:
            boolean r0 = r14.f724b0
            if (r0 != 0) goto L_0x0473
            int r0 = r14.height
            r4 = -1
            if (r0 != r4) goto L_0x046b
            boolean r0 = r14.f718X
            if (r0 == 0) goto L_0x0455
            r15.N(r1)
        L_0x0453:
            r0 = 3
            goto L_0x0459
        L_0x0455:
            r15.N(r2)
            goto L_0x0453
        L_0x0459:
            B.c r0 = r15.i(r0)
            int r2 = r14.topMargin
            r0.f187g = r2
            r0 = 5
            B.c r0 = r15.i(r0)
            int r2 = r14.bottomMargin
            r0.f187g = r2
            goto L_0x0485
        L_0x046b:
            r15.N(r1)
            r0 = 0
            r15.L(r0)
            goto L_0x0485
        L_0x0473:
            r0 = 1
            r4 = -1
            r15.N(r0)
            int r0 = r14.height
            r15.L(r0)
            int r0 = r14.height
            if (r0 != r3) goto L_0x0485
            r0 = 2
            r15.N(r0)
        L_0x0485:
            java.lang.String r0 = r14.f702G
            if (r0 == 0) goto L_0x048f
            int r2 = r0.length()
            if (r2 != 0) goto L_0x0492
        L_0x048f:
            r2 = 0
            goto L_0x0521
        L_0x0492:
            int r2 = r0.length()
            r3 = 44
            int r3 = r0.indexOf(r3)
            if (r3 <= 0) goto L_0x04bf
            int r5 = r2 + -1
            if (r3 >= r5) goto L_0x04bf
            r5 = 0
            java.lang.String r6 = r0.substring(r5, r3)
            java.lang.String r5 = "W"
            boolean r5 = r6.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x04b1
            r5 = 0
            goto L_0x04bc
        L_0x04b1:
            java.lang.String r5 = "H"
            boolean r5 = r6.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x04bb
            r5 = 1
            goto L_0x04bc
        L_0x04bb:
            r5 = -1
        L_0x04bc:
            int r3 = r3 + 1
            goto L_0x04c1
        L_0x04bf:
            r3 = 0
            r5 = -1
        L_0x04c1:
            r6 = 58
            int r6 = r0.indexOf(r6)
            if (r6 < 0) goto L_0x0506
            int r2 = r2 + -1
            if (r6 >= r2) goto L_0x0506
            java.lang.String r2 = r0.substring(r3, r6)
            int r6 = r6 + 1
            java.lang.String r0 = r0.substring(r6)
            int r3 = r2.length()
            if (r3 <= 0) goto L_0x0516
            int r3 = r0.length()
            if (r3 <= 0) goto L_0x0516
            float r2 = java.lang.Float.parseFloat(r2)     // Catch:{ NumberFormatException -> 0x04fd }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x04fd }
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x0516
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x0516
            r3 = 1
            if (r5 != r3) goto L_0x04ff
            float r0 = r0 / r2
            float r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x04fd }
            goto L_0x0504
        L_0x04fd:
            goto L_0x0516
        L_0x04ff:
            float r2 = r2 / r0
            float r0 = java.lang.Math.abs(r2)     // Catch:{ NumberFormatException -> 0x04fd }
        L_0x0504:
            r2 = 0
            goto L_0x0518
        L_0x0506:
            java.lang.String r0 = r0.substring(r3)
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0516
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0515 }
            goto L_0x0504
        L_0x0515:
        L_0x0516:
            r0 = 0
            goto L_0x0504
        L_0x0518:
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0523
            r15.f211W = r0
            r15.f212X = r5
            goto L_0x0523
        L_0x0521:
            r15.f211W = r2
        L_0x0523:
            float r0 = r14.f703H
            float[] r2 = r15.f233k0
            r3 = 0
            r2[r3] = r0
            float r0 = r14.f704I
            r3 = 1
            r2[r3] = r0
            int r0 = r14.f705J
            r15.f230i0 = r0
            int r0 = r14.f706K
            r15.f231j0 = r0
            int r0 = r14.f720Z
            if (r0 < 0) goto L_0x053f
            if (r0 > r1) goto L_0x053f
            r15.f244q = r0
        L_0x053f:
            int r0 = r14.f707L
            int r1 = r14.f709N
            int r2 = r14.f711P
            float r5 = r14.f712R
            r15.f245r = r0
            r15.f248u = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x0551
            r2 = 0
        L_0x0551:
            r15.f249v = r2
            r15.f250w = r5
            r2 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 <= 0) goto L_0x0565
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L_0x0565
            if (r0 != 0) goto L_0x0565
            r0 = 2
            r15.f245r = r0
        L_0x0565:
            int r0 = r14.f708M
            int r5 = r14.f710O
            int r6 = r14.Q
            float r7 = r14.f713S
            r15.f246s = r0
            r15.x = r5
            if (r6 != r1) goto L_0x0574
            r6 = 0
        L_0x0574:
            r15.f251y = r6
            r15.f252z = r7
            r1 = 0
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0587
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0587
            if (r0 != 0) goto L_0x0587
            r0 = 2
            r15.f246s = r0
            goto L_0x0588
        L_0x0587:
            r0 = 2
        L_0x0588:
            int r10 = r10 + 1
            r6 = r23
            r7 = r24
            r8 = r25
            r14 = r16
            goto L_0x0201
        L_0x0594:
            if (r12 == 0) goto L_0x059b
            C.c r0 = r11.f266r0
            r0.F(r11)
        L_0x059b:
            z.c r0 = r11.f270w0
            r0.getClass()
            r0 = r23
            int r1 = r0.f7171i
            r2 = r24
            r3 = r25
            r0.k(r11, r1, r2, r3)
            int r1 = r11.q()
            int r4 = r11.k()
            boolean r5 = r11.f257E0
            boolean r6 = r11.f258F0
            E.f r7 = r0.f7176o
            int r8 = r7.f763e
            int r7 = r7.f762d
            int r1 = r1 + r7
            int r4 = r4 + r8
            r7 = 0
            int r1 = android.view.View.resolveSizeAndState(r1, r2, r7)
            int r2 = android.view.View.resolveSizeAndState(r4, r3, r7)
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r3
            r2 = r2 & r3
            int r3 = r0.f7168f
            int r1 = java.lang.Math.min(r3, r1)
            int r3 = r0.f7169g
            int r2 = java.lang.Math.min(r3, r2)
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            if (r5 == 0) goto L_0x05de
            r1 = r1 | r3
        L_0x05de:
            if (r6 == 0) goto L_0x05e1
            r2 = r2 | r3
        L_0x05e1:
            r0.setMeasuredDimension(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        d h5 = h(view);
        if ((view instanceof q) && !(h5 instanceof h)) {
            E.e eVar = (E.e) view.getLayoutParams();
            h hVar = new h();
            eVar.f749p0 = hVar;
            eVar.f728d0 = true;
            hVar.S(eVar.f716V);
        }
        if (view instanceof E.c) {
            E.c cVar = (E.c) view;
            cVar.i();
            ((E.e) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.f7164b;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
        }
        this.f7163a.put(view.getId(), view);
        this.f7170h = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f7163a.remove(view.getId());
        d h5 = h(view);
        this.f7165c.f265q0.remove(h5);
        h5.C();
        this.f7164b.remove(view);
        this.f7170h = true;
    }

    public final void requestLayout() {
        this.f7170h = true;
        super.requestLayout();
    }

    public void setConstraintSet(o oVar) {
        this.j = oVar;
    }

    public void setId(int i6) {
        int id2 = getId();
        SparseArray sparseArray = this.f7163a;
        sparseArray.remove(id2);
        super.setId(i6);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 != this.f7169g) {
            this.f7169g = i6;
            requestLayout();
        }
    }

    public void setMaxWidth(int i6) {
        if (i6 != this.f7168f) {
            this.f7168f = i6;
            requestLayout();
        }
    }

    public void setMinHeight(int i6) {
        if (i6 != this.f7167e) {
            this.f7167e = i6;
            requestLayout();
        }
    }

    public void setMinWidth(int i6) {
        if (i6 != this.f7166d) {
            this.f7166d = i6;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(p pVar) {
        c cVar = this.f7172k;
        if (cVar != null) {
            cVar.getClass();
        }
    }

    public void setOptimizationLevel(int i6) {
        this.f7171i = i6;
        e eVar = this.f7165c;
        eVar.f256D0 = i6;
        C1894c.f24562q = eVar.W(512);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        i(attributeSet, i6);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, E.e] */
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f721a = -1;
        marginLayoutParams.f723b = -1;
        marginLayoutParams.f725c = -1.0f;
        marginLayoutParams.f727d = true;
        marginLayoutParams.f729e = -1;
        marginLayoutParams.f730f = -1;
        marginLayoutParams.f732g = -1;
        marginLayoutParams.f733h = -1;
        marginLayoutParams.f735i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f738k = -1;
        marginLayoutParams.f740l = -1;
        marginLayoutParams.f742m = -1;
        marginLayoutParams.f744n = -1;
        marginLayoutParams.f746o = -1;
        marginLayoutParams.f748p = -1;
        marginLayoutParams.f750q = 0;
        marginLayoutParams.f751r = 0.0f;
        marginLayoutParams.f752s = -1;
        marginLayoutParams.f753t = -1;
        marginLayoutParams.f754u = -1;
        marginLayoutParams.f755v = -1;
        marginLayoutParams.f756w = Integer.MIN_VALUE;
        marginLayoutParams.x = Integer.MIN_VALUE;
        marginLayoutParams.f757y = Integer.MIN_VALUE;
        marginLayoutParams.f758z = Integer.MIN_VALUE;
        marginLayoutParams.f696A = Integer.MIN_VALUE;
        marginLayoutParams.f697B = Integer.MIN_VALUE;
        marginLayoutParams.f698C = Integer.MIN_VALUE;
        marginLayoutParams.f699D = 0;
        marginLayoutParams.f700E = 0.5f;
        marginLayoutParams.f701F = 0.5f;
        marginLayoutParams.f702G = null;
        marginLayoutParams.f703H = -1.0f;
        marginLayoutParams.f704I = -1.0f;
        marginLayoutParams.f705J = 0;
        marginLayoutParams.f706K = 0;
        marginLayoutParams.f707L = 0;
        marginLayoutParams.f708M = 0;
        marginLayoutParams.f709N = 0;
        marginLayoutParams.f710O = 0;
        marginLayoutParams.f711P = 0;
        marginLayoutParams.Q = 0;
        marginLayoutParams.f712R = 1.0f;
        marginLayoutParams.f713S = 1.0f;
        marginLayoutParams.f714T = -1;
        marginLayoutParams.f715U = -1;
        marginLayoutParams.f716V = -1;
        marginLayoutParams.f717W = false;
        marginLayoutParams.f718X = false;
        marginLayoutParams.f719Y = null;
        marginLayoutParams.f720Z = 0;
        marginLayoutParams.f722a0 = true;
        marginLayoutParams.f724b0 = true;
        marginLayoutParams.f726c0 = false;
        marginLayoutParams.f728d0 = false;
        marginLayoutParams.e0 = false;
        marginLayoutParams.f731f0 = -1;
        marginLayoutParams.g0 = -1;
        marginLayoutParams.f734h0 = -1;
        marginLayoutParams.f736i0 = -1;
        marginLayoutParams.f737j0 = Integer.MIN_VALUE;
        marginLayoutParams.f739k0 = Integer.MIN_VALUE;
        marginLayoutParams.f741l0 = 0.5f;
        marginLayoutParams.f749p0 = new d();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams.topMargin = marginLayoutParams2.topMargin;
            marginLayoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
            marginLayoutParams.setMarginStart(marginLayoutParams2.getMarginStart());
            marginLayoutParams.setMarginEnd(marginLayoutParams2.getMarginEnd());
        }
        if (layoutParams instanceof E.e) {
            E.e eVar = (E.e) layoutParams;
            marginLayoutParams.f721a = eVar.f721a;
            marginLayoutParams.f723b = eVar.f723b;
            marginLayoutParams.f725c = eVar.f725c;
            marginLayoutParams.f727d = eVar.f727d;
            marginLayoutParams.f729e = eVar.f729e;
            marginLayoutParams.f730f = eVar.f730f;
            marginLayoutParams.f732g = eVar.f732g;
            marginLayoutParams.f733h = eVar.f733h;
            marginLayoutParams.f735i = eVar.f735i;
            marginLayoutParams.j = eVar.j;
            marginLayoutParams.f738k = eVar.f738k;
            marginLayoutParams.f740l = eVar.f740l;
            marginLayoutParams.f742m = eVar.f742m;
            marginLayoutParams.f744n = eVar.f744n;
            marginLayoutParams.f746o = eVar.f746o;
            marginLayoutParams.f748p = eVar.f748p;
            marginLayoutParams.f750q = eVar.f750q;
            marginLayoutParams.f751r = eVar.f751r;
            marginLayoutParams.f752s = eVar.f752s;
            marginLayoutParams.f753t = eVar.f753t;
            marginLayoutParams.f754u = eVar.f754u;
            marginLayoutParams.f755v = eVar.f755v;
            marginLayoutParams.f756w = eVar.f756w;
            marginLayoutParams.x = eVar.x;
            marginLayoutParams.f757y = eVar.f757y;
            marginLayoutParams.f758z = eVar.f758z;
            marginLayoutParams.f696A = eVar.f696A;
            marginLayoutParams.f697B = eVar.f697B;
            marginLayoutParams.f698C = eVar.f698C;
            marginLayoutParams.f699D = eVar.f699D;
            marginLayoutParams.f700E = eVar.f700E;
            marginLayoutParams.f701F = eVar.f701F;
            marginLayoutParams.f702G = eVar.f702G;
            marginLayoutParams.f703H = eVar.f703H;
            marginLayoutParams.f704I = eVar.f704I;
            marginLayoutParams.f705J = eVar.f705J;
            marginLayoutParams.f706K = eVar.f706K;
            marginLayoutParams.f717W = eVar.f717W;
            marginLayoutParams.f718X = eVar.f718X;
            marginLayoutParams.f707L = eVar.f707L;
            marginLayoutParams.f708M = eVar.f708M;
            marginLayoutParams.f709N = eVar.f709N;
            marginLayoutParams.f711P = eVar.f711P;
            marginLayoutParams.f710O = eVar.f710O;
            marginLayoutParams.Q = eVar.Q;
            marginLayoutParams.f712R = eVar.f712R;
            marginLayoutParams.f713S = eVar.f713S;
            marginLayoutParams.f714T = eVar.f714T;
            marginLayoutParams.f715U = eVar.f715U;
            marginLayoutParams.f716V = eVar.f716V;
            marginLayoutParams.f722a0 = eVar.f722a0;
            marginLayoutParams.f724b0 = eVar.f724b0;
            marginLayoutParams.f726c0 = eVar.f726c0;
            marginLayoutParams.f728d0 = eVar.f728d0;
            marginLayoutParams.f731f0 = eVar.f731f0;
            marginLayoutParams.g0 = eVar.g0;
            marginLayoutParams.f734h0 = eVar.f734h0;
            marginLayoutParams.f736i0 = eVar.f736i0;
            marginLayoutParams.f737j0 = eVar.f737j0;
            marginLayoutParams.f739k0 = eVar.f739k0;
            marginLayoutParams.f741l0 = eVar.f741l0;
            marginLayoutParams.f719Y = eVar.f719Y;
            marginLayoutParams.f720Z = eVar.f720Z;
            marginLayoutParams.f749p0 = eVar.f749p0;
        }
        return marginLayoutParams;
    }
}
