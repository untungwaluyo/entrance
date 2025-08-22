package p;

import J3.e;
import Z.a;
import Z.b;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import id.masook.personal.kotabaru.R;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

public final class Q0 extends b implements View.OnClickListener {
    public static final /* synthetic */ int x = 0;

    /* renamed from: h  reason: collision with root package name */
    public final int f21704h;

    /* renamed from: i  reason: collision with root package name */
    public final int f21705i;
    public final LayoutInflater j;

    /* renamed from: k  reason: collision with root package name */
    public final SearchView f21706k;

    /* renamed from: l  reason: collision with root package name */
    public final SearchableInfo f21707l;

    /* renamed from: m  reason: collision with root package name */
    public final Context f21708m;

    /* renamed from: n  reason: collision with root package name */
    public final WeakHashMap f21709n;

    /* renamed from: o  reason: collision with root package name */
    public final int f21710o;

    /* renamed from: p  reason: collision with root package name */
    public int f21711p = 1;

    /* renamed from: q  reason: collision with root package name */
    public ColorStateList f21712q;

    /* renamed from: r  reason: collision with root package name */
    public int f21713r = -1;

    /* renamed from: s  reason: collision with root package name */
    public int f21714s = -1;

    /* renamed from: t  reason: collision with root package name */
    public int f21715t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f21716u = -1;

    /* renamed from: v  reason: collision with root package name */
    public int f21717v = -1;

    /* renamed from: w  reason: collision with root package name */
    public int f21718w = -1;

    public Q0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f6572b = true;
        this.f6573c = null;
        this.f6571a = false;
        this.f6574d = -1;
        this.f6575e = new a(this);
        this.f6576f = new e(this, 1);
        this.f21705i = suggestionRowLayout;
        this.f21704h = suggestionRowLayout;
        this.j = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f21706k = searchView;
        this.f21707l = searchableInfo;
        this.f21710o = searchView.getSuggestionCommitIconResId();
        this.f21708m = context;
        this.f21709n = weakHashMap;
    }

    public static String h(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: android.text.SpannableString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0125  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r22, android.database.Cursor r23) {
        /*
            r21 = this;
            r1 = r21
            r2 = r23
            java.lang.Object r0 = r22.getTag()
            r3 = r0
            p.P0 r3 = (p.P0) r3
            int r0 = r1.f21718w
            r4 = 0
            r5 = -1
            if (r0 == r5) goto L_0x0017
            int r0 = r2.getInt(r0)
            r6 = r0
            goto L_0x0018
        L_0x0017:
            r6 = 0
        L_0x0018:
            android.widget.TextView r7 = r3.f21698a
            r8 = 8
            if (r7 == 0) goto L_0x0034
            int r0 = r1.f21713r
            java.lang.String r0 = h(r2, r0)
            r7.setText(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0031
            r7.setVisibility(r8)
            goto L_0x0034
        L_0x0031:
            r7.setVisibility(r4)
        L_0x0034:
            r9 = 1
            r10 = 2
            android.content.Context r11 = r1.f21708m
            android.widget.TextView r0 = r3.f21699b
            if (r0 == 0) goto L_0x00ba
            int r12 = r1.f21715t
            java.lang.String r12 = h(r2, r12)
            if (r12 == 0) goto L_0x008d
            android.content.res.ColorStateList r13 = r1.f21712q
            if (r13 != 0) goto L_0x0063
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            android.content.res.Resources$Theme r14 = r11.getTheme()
            r15 = 2130904302(0x7f0304ee, float:1.7415446E38)
            r14.resolveAttribute(r15, r13, r9)
            android.content.res.Resources r14 = r11.getResources()
            int r13 = r13.resourceId
            android.content.res.ColorStateList r13 = r14.getColorStateList(r13)
            r1.f21712q = r13
        L_0x0063:
            android.text.SpannableString r13 = new android.text.SpannableString
            r13.<init>(r12)
            android.text.style.TextAppearanceSpan r15 = new android.text.style.TextAppearanceSpan
            android.content.res.ColorStateList r14 = r1.f21712q
            r16 = 0
            r19 = 0
            r17 = 0
            r18 = 0
            r20 = r14
            r14 = r15
            r5 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r20
            r14.<init>(r15, r16, r17, r18, r19)
            int r12 = r12.length()
            r14 = 33
            r13.setSpan(r5, r4, r12, r14)
            goto L_0x0093
        L_0x008d:
            int r5 = r1.f21714s
            java.lang.String r13 = h(r2, r5)
        L_0x0093:
            boolean r5 = android.text.TextUtils.isEmpty(r13)
            if (r5 == 0) goto L_0x00a2
            if (r7 == 0) goto L_0x00aa
            r7.setSingleLine(r4)
            r7.setMaxLines(r10)
            goto L_0x00aa
        L_0x00a2:
            if (r7 == 0) goto L_0x00aa
            r7.setSingleLine(r9)
            r7.setMaxLines(r9)
        L_0x00aa:
            r0.setText(r13)
            boolean r5 = android.text.TextUtils.isEmpty(r13)
            if (r5 == 0) goto L_0x00b7
            r0.setVisibility(r8)
            goto L_0x00ba
        L_0x00b7:
            r0.setVisibility(r4)
        L_0x00ba:
            android.widget.ImageView r12 = r3.f21700c
            if (r12 == 0) goto L_0x014a
            int r0 = r1.f21716u
            r13 = -1
            if (r0 != r13) goto L_0x00c6
            r0 = 0
            goto L_0x0137
        L_0x00c6:
            java.lang.String r0 = r2.getString(r0)
            android.graphics.drawable.Drawable r0 = r1.f(r0)
            if (r0 == 0) goto L_0x00d2
            goto L_0x0137
        L_0x00d2:
            android.app.SearchableInfo r0 = r1.f21707l
            android.content.ComponentName r0 = r0.getSearchActivity()
            java.lang.String r13 = r0.flattenToShortString()
            java.util.WeakHashMap r14 = r1.f21709n
            boolean r15 = r14.containsKey(r13)
            if (r15 == 0) goto L_0x00f7
            java.lang.Object r0 = r14.get(r13)
            android.graphics.drawable.Drawable$ConstantState r0 = (android.graphics.drawable.Drawable.ConstantState) r0
            if (r0 != 0) goto L_0x00ee
            r0 = 0
            goto L_0x012c
        L_0x00ee:
            android.content.res.Resources r13 = r11.getResources()
            android.graphics.drawable.Drawable r0 = r0.newDrawable(r13)
            goto L_0x012c
        L_0x00f7:
            android.content.pm.PackageManager r15 = r11.getPackageManager()
            r5 = 128(0x80, float:1.794E-43)
            android.content.pm.ActivityInfo r5 = r15.getActivityInfo(r0, r5)     // Catch:{ NameNotFoundException -> 0x011b }
            int r10 = r5.getIconResource()
            if (r10 != 0) goto L_0x0109
        L_0x0107:
            r0 = 0
            goto L_0x0121
        L_0x0109:
            java.lang.String r8 = r0.getPackageName()
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo
            android.graphics.drawable.Drawable r5 = r15.getDrawable(r8, r10, r5)
            if (r5 != 0) goto L_0x0119
            r0.flattenToShortString()
            goto L_0x0107
        L_0x0119:
            r0 = r5
            goto L_0x0121
        L_0x011b:
            r0 = move-exception
            r5 = r0
            r5.toString()
            goto L_0x0107
        L_0x0121:
            if (r0 != 0) goto L_0x0125
            r5 = 0
            goto L_0x0129
        L_0x0125:
            android.graphics.drawable.Drawable$ConstantState r5 = r0.getConstantState()
        L_0x0129:
            r14.put(r13, r5)
        L_0x012c:
            if (r0 == 0) goto L_0x012f
            goto L_0x0137
        L_0x012f:
            android.content.pm.PackageManager r0 = r11.getPackageManager()
            android.graphics.drawable.Drawable r0 = r0.getDefaultActivityIcon()
        L_0x0137:
            r12.setImageDrawable(r0)
            if (r0 != 0) goto L_0x0141
            r0 = 4
            r12.setVisibility(r0)
            goto L_0x014a
        L_0x0141:
            r12.setVisibility(r4)
            r0.setVisible(r4, r4)
            r0.setVisible(r9, r4)
        L_0x014a:
            android.widget.ImageView r0 = r3.f21701d
            if (r0 == 0) goto L_0x0171
            int r5 = r1.f21717v
            r8 = -1
            if (r5 != r8) goto L_0x0155
            r5 = 0
            goto L_0x015d
        L_0x0155:
            java.lang.String r2 = r2.getString(r5)
            android.graphics.drawable.Drawable r5 = r1.f(r2)
        L_0x015d:
            r0.setImageDrawable(r5)
            if (r5 != 0) goto L_0x0168
            r2 = 8
            r0.setVisibility(r2)
            goto L_0x0171
        L_0x0168:
            r0.setVisibility(r4)
            r5.setVisible(r4, r4)
            r5.setVisible(r9, r4)
        L_0x0171:
            int r0 = r1.f21711p
            android.widget.ImageView r2 = r3.f21702e
            r3 = 2
            if (r0 == r3) goto L_0x0185
            if (r0 != r9) goto L_0x017f
            r0 = r6 & 1
            if (r0 == 0) goto L_0x017f
            goto L_0x0185
        L_0x017f:
            r3 = 8
            r2.setVisibility(r3)
            goto L_0x0192
        L_0x0185:
            r2.setVisibility(r4)
            java.lang.CharSequence r0 = r7.getText()
            r2.setTag(r0)
            r2.setOnClickListener(r1)
        L_0x0192:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p.Q0.a(android.view.View, android.database.Cursor):void");
    }

    public final void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f21713r = cursor.getColumnIndex("suggest_text_1");
                this.f21714s = cursor.getColumnIndex("suggest_text_2");
                this.f21715t = cursor.getColumnIndex("suggest_text_2_url");
                this.f21716u = cursor.getColumnIndex("suggest_icon_1");
                this.f21717v = cursor.getColumnIndex("suggest_icon_2");
                this.f21718w = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    public final String c(Cursor cursor) {
        String h5;
        String h9;
        if (cursor == null) {
            return null;
        }
        String h10 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (h10 != null) {
            return h10;
        }
        SearchableInfo searchableInfo = this.f21707l;
        if (searchableInfo.shouldRewriteQueryFromData() && (h9 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return h9;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (h5 = h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return h5;
    }

    public final View d(ViewGroup viewGroup) {
        View inflate = this.j.inflate(this.f21704h, viewGroup, false);
        inflate.setTag(new P0(inflate));
        ((ImageView) inflate.findViewById(R.id.edit_query)).setImageResource(this.f21710o);
        return inflate;
    }

    public final Drawable e(Uri uri) {
        int i6;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f21708m.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            i6 = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        i6 = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (i6 != 0) {
                        return resourcesForApplication.getDrawable(i6);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        } else {
            throw new FileNotFoundException("No authority: " + uri);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:33|34|35) */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:45|46|47|48|49|50) */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:38|39|40|41|42|43|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0094, code lost:
        throw new java.io.FileNotFoundException("Resource does not exist: " + r2);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0083 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x00a7 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:48:0x00b1 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:48:0x00b1=Splitter:B:48:0x00b1, B:42:0x00a7=Splitter:B:42:0x00a7, B:30:0x007c=Splitter:B:30:0x007c} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable f(java.lang.String r9) {
        /*
            r8 = this;
            java.util.WeakHashMap r0 = r8.f21709n
            android.content.Context r1 = r8.f21708m
            java.lang.String r2 = "android.resource://"
            r3 = 0
            if (r9 == 0) goto L_0x00d6
            boolean r4 = r9.isEmpty()
            if (r4 != 0) goto L_0x00d6
            java.lang.String r4 = "0"
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L_0x0019
            goto L_0x00d6
        L_0x0019:
            int r4 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            r5.<init>(r2)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            java.lang.String r2 = r1.getPackageName()     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            r5.append(r2)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            java.lang.String r2 = "/"
            r5.append(r2)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            r5.append(r4)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            java.lang.String r2 = r5.toString()     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            java.lang.Object r5 = r0.get(r2)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            if (r5 != 0) goto L_0x003f
            r5 = r3
            goto L_0x0043
        L_0x003f:
            android.graphics.drawable.Drawable r5 = r5.newDrawable()     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
        L_0x0043:
            if (r5 == 0) goto L_0x0046
            return r5
        L_0x0046:
            android.graphics.drawable.Drawable r4 = K.e.e(r1, r4)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            if (r4 == 0) goto L_0x0053
            android.graphics.drawable.Drawable$ConstantState r5 = r4.getConstantState()     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
            r0.put(r2, r5)     // Catch:{ NumberFormatException -> 0x0054, NotFoundException -> 0x0056 }
        L_0x0053:
            return r4
        L_0x0054:
            goto L_0x0057
        L_0x0056:
            return r3
        L_0x0057:
            java.lang.Object r2 = r0.get(r9)
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2
            if (r2 != 0) goto L_0x0061
            r2 = r3
            goto L_0x0065
        L_0x0061:
            android.graphics.drawable.Drawable r2 = r2.newDrawable()
        L_0x0065:
            if (r2 == 0) goto L_0x0068
            return r2
        L_0x0068:
            android.net.Uri r2 = android.net.Uri.parse(r9)
            java.lang.String r4 = "Failed to open "
            java.lang.String r5 = "Resource does not exist: "
            java.lang.String r6 = r2.getScheme()     // Catch:{ FileNotFoundException -> 0x0081 }
            java.lang.String r7 = "android.resource"
            boolean r6 = r7.equals(r6)     // Catch:{ FileNotFoundException -> 0x0081 }
            if (r6 == 0) goto L_0x0095
            android.graphics.drawable.Drawable r3 = r8.e(r2)     // Catch:{ NotFoundException -> 0x0083 }
            goto L_0x00cd
        L_0x0081:
            r1 = move-exception
            goto L_0x00c7
        L_0x0083:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x0081 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0081 }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0081 }
            r4.append(r2)     // Catch:{ FileNotFoundException -> 0x0081 }
            java.lang.String r4 = r4.toString()     // Catch:{ FileNotFoundException -> 0x0081 }
            r1.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0081 }
            throw r1     // Catch:{ FileNotFoundException -> 0x0081 }
        L_0x0095:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch:{ FileNotFoundException -> 0x0081 }
            java.io.InputStream r1 = r1.openInputStream(r2)     // Catch:{ FileNotFoundException -> 0x0081 }
            if (r1 == 0) goto L_0x00b5
            android.graphics.drawable.Drawable r4 = android.graphics.drawable.Drawable.createFromStream(r1, r3)     // Catch:{ all -> 0x00ac }
            r1.close()     // Catch:{ IOException -> 0x00a7 }
            goto L_0x00aa
        L_0x00a7:
            r2.toString()     // Catch:{ FileNotFoundException -> 0x0081 }
        L_0x00aa:
            r3 = r4
            goto L_0x00cd
        L_0x00ac:
            r4 = move-exception
            r1.close()     // Catch:{ IOException -> 0x00b1 }
            goto L_0x00b4
        L_0x00b1:
            r2.toString()     // Catch:{ FileNotFoundException -> 0x0081 }
        L_0x00b4:
            throw r4     // Catch:{ FileNotFoundException -> 0x0081 }
        L_0x00b5:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x0081 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0081 }
            r5.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0081 }
            r5.append(r2)     // Catch:{ FileNotFoundException -> 0x0081 }
            java.lang.String r4 = r5.toString()     // Catch:{ FileNotFoundException -> 0x0081 }
            r1.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0081 }
            throw r1     // Catch:{ FileNotFoundException -> 0x0081 }
        L_0x00c7:
            java.util.Objects.toString(r2)
            r1.getMessage()
        L_0x00cd:
            if (r3 == 0) goto L_0x00d6
            android.graphics.drawable.Drawable$ConstantState r1 = r3.getConstantState()
            r0.put(r9, r1)
        L_0x00d6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p.Q0.f(java.lang.String):android.graphics.drawable.Drawable");
    }

    public final Cursor g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f21708m.getContentResolver().query(fragment.build(), (String[]) null, suggestSelection, strArr2, (String) null);
    }

    public final View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e9) {
            View inflate = this.j.inflate(this.f21705i, viewGroup, false);
            if (inflate != null) {
                ((P0) inflate.getTag()).f21698a.setText(e9.toString());
            }
            return inflate;
        }
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e9) {
            View d9 = d(viewGroup);
            ((P0) d9.getTag()).f21698a.setText(e9.toString());
            return d9;
        }
    }

    public final boolean hasStableIds() {
        return false;
    }

    public final void notifyDataSetChanged() {
        Bundle bundle;
        super.notifyDataSetChanged();
        Cursor cursor = this.f6573c;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    public final void notifyDataSetInvalidated() {
        Bundle bundle;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f6573c;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f21706k.r((CharSequence) tag);
        }
    }
}
