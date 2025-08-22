package Z;

import J3.e;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import kotlin.jvm.internal.j;
import p.Q0;

public abstract class b extends BaseAdapter implements Filterable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6571a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6572b;

    /* renamed from: c  reason: collision with root package name */
    public Cursor f6573c;

    /* renamed from: d  reason: collision with root package name */
    public int f6574d;

    /* renamed from: e  reason: collision with root package name */
    public a f6575e;

    /* renamed from: f  reason: collision with root package name */
    public e f6576f;

    /* renamed from: g  reason: collision with root package name */
    public c f6577g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f6573c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f6575e;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                e eVar = this.f6576f;
                if (eVar != null) {
                    cursor2.unregisterDataSetObserver(eVar);
                }
            }
            this.f6573c = cursor;
            if (cursor != null) {
                a aVar2 = this.f6575e;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                e eVar2 = this.f6576f;
                if (eVar2 != null) {
                    cursor.registerDataSetObserver(eVar2);
                }
                this.f6574d = cursor.getColumnIndexOrThrow("_id");
                this.f6571a = true;
                notifyDataSetChanged();
            } else {
                this.f6574d = -1;
                this.f6571a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    public final int getCount() {
        Cursor cursor;
        if (!this.f6571a || (cursor = this.f6573c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f6571a) {
            return null;
        }
        this.f6573c.moveToPosition(i6);
        if (view == null) {
            Q0 q02 = (Q0) this;
            view = q02.j.inflate(q02.f21705i, viewGroup, false);
        }
        a(view, this.f6573c);
        return view;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.widget.Filter, Z.c] */
    public final Filter getFilter() {
        if (this.f6577g == null) {
            ? filter = new Filter();
            filter.f6578a = this;
            this.f6577g = filter;
        }
        return this.f6577g;
    }

    public final Object getItem(int i6) {
        Cursor cursor;
        if (!this.f6571a || (cursor = this.f6573c) == null) {
            return null;
        }
        cursor.moveToPosition(i6);
        return this.f6573c;
    }

    public final long getItemId(int i6) {
        Cursor cursor;
        if (!this.f6571a || (cursor = this.f6573c) == null || !cursor.moveToPosition(i6)) {
            return 0;
        }
        return this.f6573c.getLong(this.f6574d);
    }

    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f6571a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f6573c.moveToPosition(i6)) {
            if (view == null) {
                view = d(viewGroup);
            }
            a(view, this.f6573c);
            return view;
        } else {
            throw new IllegalStateException(j.e(i6, "couldn't move cursor to position "));
        }
    }
}
