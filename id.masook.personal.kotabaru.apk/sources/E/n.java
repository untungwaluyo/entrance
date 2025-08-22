package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

public final class n {

    /* renamed from: n  reason: collision with root package name */
    public static final SparseIntArray f868n;

    /* renamed from: a  reason: collision with root package name */
    public float f869a;

    /* renamed from: b  reason: collision with root package name */
    public float f870b;

    /* renamed from: c  reason: collision with root package name */
    public float f871c;

    /* renamed from: d  reason: collision with root package name */
    public float f872d;

    /* renamed from: e  reason: collision with root package name */
    public float f873e;

    /* renamed from: f  reason: collision with root package name */
    public float f874f;

    /* renamed from: g  reason: collision with root package name */
    public float f875g;

    /* renamed from: h  reason: collision with root package name */
    public int f876h;

    /* renamed from: i  reason: collision with root package name */
    public float f877i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public float f878k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f879l;

    /* renamed from: m  reason: collision with root package name */
    public float f880m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f868n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f896i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            switch (f868n.get(index)) {
                case 1:
                    this.f869a = obtainStyledAttributes.getFloat(index, this.f869a);
                    break;
                case 2:
                    this.f870b = obtainStyledAttributes.getFloat(index, this.f870b);
                    break;
                case 3:
                    this.f871c = obtainStyledAttributes.getFloat(index, this.f871c);
                    break;
                case 4:
                    this.f872d = obtainStyledAttributes.getFloat(index, this.f872d);
                    break;
                case 5:
                    this.f873e = obtainStyledAttributes.getFloat(index, this.f873e);
                    break;
                case 6:
                    this.f874f = obtainStyledAttributes.getDimension(index, this.f874f);
                    break;
                case 7:
                    this.f875g = obtainStyledAttributes.getDimension(index, this.f875g);
                    break;
                case 8:
                    this.f877i = obtainStyledAttributes.getDimension(index, this.f877i);
                    break;
                case 9:
                    this.j = obtainStyledAttributes.getDimension(index, this.j);
                    break;
                case 10:
                    this.f878k = obtainStyledAttributes.getDimension(index, this.f878k);
                    break;
                case 11:
                    this.f879l = true;
                    this.f880m = obtainStyledAttributes.getDimension(index, this.f880m);
                    break;
                case 12:
                    this.f876h = o.f(obtainStyledAttributes, index, this.f876h);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
