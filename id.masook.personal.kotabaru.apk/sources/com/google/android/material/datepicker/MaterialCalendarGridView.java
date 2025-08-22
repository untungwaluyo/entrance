package com.google.android.material.datepicker;

import H0.C0004b;
import U.b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Iterator;
import y3.D;

final class MaterialCalendarGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f13927a = C.g((Calendar) null);

    /* renamed from: b  reason: collision with root package name */
    public final boolean f13928b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        if (q.k0(getContext(), 16843277)) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.f13928b = q.k0(getContext(), R.attr.nestedScrollable);
        ViewCompat.b0(this, new h(2));
    }

    public final t a() {
        return (t) super.getAdapter();
    }

    public final View b(int i6) {
        return getChildAt(i6 - getFirstVisiblePosition());
    }

    public final Adapter getAdapter() {
        return (t) super.getAdapter();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((t) super.getAdapter()).notifyDataSetChanged();
    }

    public final void onDraw(Canvas canvas) {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        t tVar = (t) super.getAdapter();
        z zVar = tVar.f14034b;
        C0648c cVar = tVar.f14036d;
        int max = Math.max(tVar.a(), getFirstVisiblePosition());
        int min = Math.min(tVar.c(), getLastVisiblePosition());
        Long b9 = tVar.getItem(max);
        Long b10 = tVar.getItem(min);
        Iterator it = zVar.c().iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            Object obj = bVar.f5512a;
            if (obj != null) {
                Object obj2 = bVar.f5513b;
                if (obj2 != null) {
                    Long l5 = (Long) obj;
                    long longValue = l5.longValue();
                    Long l7 = (Long) obj2;
                    long longValue2 = l7.longValue();
                    if (b9 == null || b10 == null || l5.longValue() > b10.longValue() || l7.longValue() < b9.longValue()) {
                        materialCalendarGridView = this;
                        it = it;
                        tVar = tVar;
                    } else {
                        boolean g5 = D.g(this);
                        long longValue3 = b9.longValue();
                        Calendar calendar = materialCalendarGridView.f13927a;
                        Iterator it2 = it;
                        s sVar = tVar.f14033a;
                        if (longValue < longValue3) {
                            if (max % sVar.f14027d == 0) {
                                i16 = 0;
                            } else if (!g5) {
                                i16 = materialCalendarGridView.b(max - 1).getRight();
                            } else {
                                i16 = materialCalendarGridView.b(max - 1).getLeft();
                            }
                            i6 = i16;
                            i9 = max;
                        } else {
                            calendar.setTimeInMillis(longValue);
                            i9 = tVar.a() + (calendar.get(5) - 1);
                            View b11 = materialCalendarGridView.b(i9);
                            i6 = (b11.getWidth() / 2) + b11.getLeft();
                        }
                        if (longValue2 > b10.longValue()) {
                            if ((min + 1) % sVar.f14027d == 0) {
                                i11 = getWidth();
                            } else if (!g5) {
                                i11 = materialCalendarGridView.b(min).getRight();
                            } else {
                                i11 = materialCalendarGridView.b(min).getLeft();
                            }
                            i10 = min;
                        } else {
                            calendar.setTimeInMillis(longValue2);
                            i10 = tVar.a() + (calendar.get(5) - 1);
                            View b12 = materialCalendarGridView.b(i10);
                            i11 = (b12.getWidth() / 2) + b12.getLeft();
                        }
                        int itemId = (int) tVar.getItemId(i9);
                        int itemId2 = (int) tVar.getItemId(i10);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View b13 = materialCalendarGridView.b(numColumns);
                            int top = b13.getTop() + ((Rect) ((C0004b) cVar.f13943a).f1620b).top;
                            t tVar2 = tVar;
                            int bottom = b13.getBottom() - ((Rect) ((C0004b) cVar.f13943a).f1620b).bottom;
                            if (!g5) {
                                if (numColumns > i9) {
                                    i13 = 0;
                                } else {
                                    i13 = i6;
                                }
                                if (i10 > numColumns2) {
                                    i12 = getWidth();
                                } else {
                                    i12 = i11;
                                }
                            } else {
                                if (i10 > numColumns2) {
                                    i14 = 0;
                                } else {
                                    i14 = i11;
                                }
                                if (numColumns > i9) {
                                    i15 = getWidth();
                                } else {
                                    i15 = i6;
                                }
                                int i17 = i14;
                                i12 = i15;
                                i13 = i17;
                            }
                            canvas.drawRect((float) i13, (float) top, (float) i12, (float) bottom, (Paint) cVar.f13950h);
                            itemId++;
                            materialCalendarGridView = this;
                            i11 = i11;
                            tVar = tVar2;
                        }
                        materialCalendarGridView = this;
                        it = it2;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    public final void onFocusChanged(boolean z9, int i6, Rect rect) {
        if (!z9) {
            super.onFocusChanged(false, i6, rect);
        } else if (i6 == 33) {
            setSelection(((t) super.getAdapter()).c());
        } else if (i6 == 130) {
            setSelection(((t) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i6, rect);
        }
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!super.onKeyDown(i6, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((t) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i6) {
            return false;
        }
        setSelection(((t) super.getAdapter()).a());
        return true;
    }

    public final void onMeasure(int i6, int i9) {
        if (this.f13928b) {
            super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i6, i9);
    }

    public final void setSelection(int i6) {
        if (i6 < ((t) super.getAdapter()).a()) {
            super.setSelection(((t) super.getAdapter()).a());
        } else {
            super.setSelection(i6);
        }
    }

    /* renamed from: getAdapter  reason: collision with other method in class */
    public final ListAdapter m1getAdapter() {
        return (t) super.getAdapter();
    }

    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof t) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), t.class.getCanonicalName()}));
    }
}
