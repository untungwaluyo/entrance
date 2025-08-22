package n0;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import c1.K;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class r extends SpannableStringBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final Class f20773a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f20774b = new ArrayList();

    public r(Class cls, CharSequence charSequence) {
        super(charSequence);
        K.d(cls, "watcherClass cannot be null");
        this.f20773a = cls;
    }

    public final void a() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f20774b;
            if (i6 < arrayList.size()) {
                ((q) arrayList.get(i6)).f20772b.incrementAndGet();
                i6++;
            } else {
                return;
            }
        }
    }

    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final void b() {
        e();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f20774b;
            if (i6 < arrayList.size()) {
                ((q) arrayList.get(i6)).onTextChanged(this, 0, length(), length());
                i6++;
            } else {
                return;
            }
        }
    }

    public final q c(Object obj) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f20774b;
            if (i6 >= arrayList.size()) {
                return null;
            }
            q qVar = (q) arrayList.get(i6);
            if (qVar.f20771a == obj) {
                return qVar;
            }
            i6++;
        }
    }

    public final boolean d(Object obj) {
        if (obj == null || this.f20773a != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final Editable delete(int i6, int i9) {
        super.delete(i6, i9);
        return this;
    }

    public final void e() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f20774b;
            if (i6 < arrayList.size()) {
                ((q) arrayList.get(i6)).f20772b.decrementAndGet();
                i6++;
            } else {
                return;
            }
        }
    }

    public final int getSpanEnd(Object obj) {
        q c9;
        if (d(obj) && (c9 = c(obj)) != null) {
            obj = c9;
        }
        return super.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        q c9;
        if (d(obj) && (c9 = c(obj)) != null) {
            obj = c9;
        }
        return super.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        q c9;
        if (d(obj) && (c9 = c(obj)) != null) {
            obj = c9;
        }
        return super.getSpanStart(obj);
    }

    public final Object[] getSpans(int i6, int i9, Class cls) {
        if (this.f20773a != cls) {
            return super.getSpans(i6, i9, cls);
        }
        q[] qVarArr = (q[]) super.getSpans(i6, i9, q.class);
        Object[] objArr = (Object[]) Array.newInstance(cls, qVarArr.length);
        for (int i10 = 0; i10 < qVarArr.length; i10++) {
            objArr[i10] = qVarArr[i10].f20771a;
        }
        return objArr;
    }

    public final Editable insert(int i6, CharSequence charSequence) {
        super.insert(i6, charSequence);
        return this;
    }

    public final int nextSpanTransition(int i6, int i9, Class<q> cls) {
        if (cls == null || this.f20773a == cls) {
            cls = q.class;
        }
        return super.nextSpanTransition(i6, i9, cls);
    }

    public final void removeSpan(Object obj) {
        q qVar;
        if (d(obj)) {
            qVar = c(obj);
            if (qVar != null) {
                obj = qVar;
            }
        } else {
            qVar = null;
        }
        super.removeSpan(obj);
        if (qVar != null) {
            this.f20774b.remove(qVar);
        }
    }

    public final void setSpan(Object obj, int i6, int i9, int i10) {
        if (d(obj)) {
            q qVar = new q(obj);
            this.f20774b.add(qVar);
            obj = qVar;
        }
        super.setSpan(obj, i6, i9, i10);
    }

    public final CharSequence subSequence(int i6, int i9) {
        return new r(this.f20773a, this, i6, i9);
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m17append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: delete  reason: collision with other method in class */
    public final SpannableStringBuilder m22delete(int i6, int i9) {
        super.delete(i6, i9);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m23insert(int i6, CharSequence charSequence) {
        super.insert(i6, charSequence);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m20append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final Editable insert(int i6, CharSequence charSequence, int i9, int i10) {
        super.insert(i6, charSequence, i9, i10);
        return this;
    }

    public final SpannableStringBuilder replace(int i6, int i9, CharSequence charSequence) {
        a();
        super.replace(i6, i9, charSequence);
        e();
        return this;
    }

    public final Editable append(char c9) {
        super.append(c9);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m24insert(int i6, CharSequence charSequence, int i9, int i10) {
        super.insert(i6, charSequence, i9, i10);
        return this;
    }

    public r(Class cls, r rVar, int i6, int i9) {
        super(rVar, i6, i9);
        K.d(cls, "watcherClass cannot be null");
        this.f20773a = cls;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m16append(char c9) {
        super.append(c9);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m19append(char c9) {
        super.append(c9);
        return this;
    }

    public final SpannableStringBuilder replace(int i6, int i9, CharSequence charSequence, int i10, int i11) {
        a();
        super.replace(i6, i9, charSequence, i10, i11);
        e();
        return this;
    }

    public final Editable append(CharSequence charSequence, int i6, int i9) {
        super.append(charSequence, i6, i9);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m18append(CharSequence charSequence, int i6, int i9) {
        super.append(charSequence, i6, i9);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m21append(CharSequence charSequence, int i6, int i9) {
        super.append(charSequence, i6, i9);
        return this;
    }

    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i6) {
        super.append(charSequence, obj, i6);
        return this;
    }
}
