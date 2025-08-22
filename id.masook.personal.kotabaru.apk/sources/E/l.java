package E;

import A.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

public final class l {
    public static final SparseIntArray j;

    /* renamed from: a  reason: collision with root package name */
    public int f855a;

    /* renamed from: b  reason: collision with root package name */
    public int f856b;

    /* renamed from: c  reason: collision with root package name */
    public int f857c;

    /* renamed from: d  reason: collision with root package name */
    public float f858d;

    /* renamed from: e  reason: collision with root package name */
    public float f859e;

    /* renamed from: f  reason: collision with root package name */
    public float f860f;

    /* renamed from: g  reason: collision with root package name */
    public int f861g;

    /* renamed from: h  reason: collision with root package name */
    public String f862h;

    /* renamed from: i  reason: collision with root package name */
    public int f863i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f893f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            switch (j.get(index)) {
                case 1:
                    this.f859e = obtainStyledAttributes.getFloat(index, this.f859e);
                    break;
                case 2:
                    this.f857c = obtainStyledAttributes.getInt(index, this.f857c);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        String str = a.f1a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    } else {
                        obtainStyledAttributes.getString(index);
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f855a = o.f(obtainStyledAttributes, index, this.f855a);
                    break;
                case 6:
                    this.f856b = obtainStyledAttributes.getInteger(index, this.f856b);
                    break;
                case 7:
                    this.f858d = obtainStyledAttributes.getFloat(index, this.f858d);
                    break;
                case 8:
                    this.f861g = obtainStyledAttributes.getInteger(index, this.f861g);
                    break;
                case 9:
                    this.f860f = obtainStyledAttributes.getFloat(index, this.f860f);
                    break;
                case 10:
                    int i9 = obtainStyledAttributes.peekValue(index).type;
                    if (i9 != 1) {
                        if (i9 != 3) {
                            obtainStyledAttributes.getInteger(index, this.f863i);
                            break;
                        } else {
                            String string = obtainStyledAttributes.getString(index);
                            this.f862h = string;
                            if (string.indexOf("/") <= 0) {
                                break;
                            } else {
                                this.f863i = obtainStyledAttributes.getResourceId(index, -1);
                                break;
                            }
                        }
                    } else {
                        this.f863i = obtainStyledAttributes.getResourceId(index, -1);
                        break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
