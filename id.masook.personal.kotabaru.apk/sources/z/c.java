package Z;

import android.database.Cursor;
import android.widget.Filter;
import p.Q0;

public final class c extends Filter {

    /* renamed from: a  reason: collision with root package name */
    public b f6578a;

    public final CharSequence convertResultToString(Object obj) {
        return ((Q0) this.f6578a).c((Cursor) obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r5) {
        /*
            r4 = this;
            Z.b r0 = r4.f6578a
            p.Q0 r0 = (p.Q0) r0
            if (r5 != 0) goto L_0x0009
            java.lang.String r5 = ""
            goto L_0x0010
        L_0x0009:
            r0.getClass()
            java.lang.String r5 = r5.toString()
        L_0x0010:
            androidx.appcompat.widget.SearchView r1 = r0.f21706k
            int r2 = r1.getVisibility()
            r3 = 0
            if (r2 != 0) goto L_0x002d
            int r1 = r1.getWindowVisibility()
            if (r1 == 0) goto L_0x0020
            goto L_0x002d
        L_0x0020:
            android.app.SearchableInfo r1 = r0.f21707l     // Catch:{ RuntimeException -> 0x002c }
            android.database.Cursor r5 = r0.g(r1, r5)     // Catch:{ RuntimeException -> 0x002c }
            if (r5 == 0) goto L_0x002d
            r5.getCount()     // Catch:{ RuntimeException -> 0x002c }
            goto L_0x002e
        L_0x002c:
        L_0x002d:
            r5 = r3
        L_0x002e:
            android.widget.Filter$FilterResults r0 = new android.widget.Filter$FilterResults
            r0.<init>()
            if (r5 == 0) goto L_0x003e
            int r1 = r5.getCount()
            r0.count = r1
            r0.values = r5
            goto L_0x0043
        L_0x003e:
            r5 = 0
            r0.count = r5
            r0.values = r3
        L_0x0043:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.c.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        b bVar = this.f6578a;
        Cursor cursor = bVar.f6573c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            ((Q0) bVar).b((Cursor) obj);
        }
    }
}
