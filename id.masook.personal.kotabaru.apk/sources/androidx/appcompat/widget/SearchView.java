package androidx.appcompat.widget;

import N7.f;
import Z.b;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import b0.C0330b;
import id.masook.personal.kotabaru.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import n.C1425b;
import p.C1541o;
import p.H0;
import p.K0;
import p.L0;
import p.M0;
import p.N0;
import p.O0;
import p.Q0;

public class SearchView extends LinearLayoutCompat implements C1425b {

    /* renamed from: x0  reason: collision with root package name */
    public static final f f7019x0;

    /* renamed from: A  reason: collision with root package name */
    public final Rect f7020A = new Rect();

    /* renamed from: B  reason: collision with root package name */
    public final int[] f7021B = new int[2];

    /* renamed from: C  reason: collision with root package name */
    public final int[] f7022C = new int[2];

    /* renamed from: D  reason: collision with root package name */
    public final ImageView f7023D;

    /* renamed from: E  reason: collision with root package name */
    public final Drawable f7024E;

    /* renamed from: F  reason: collision with root package name */
    public final int f7025F;

    /* renamed from: G  reason: collision with root package name */
    public final int f7026G;

    /* renamed from: H  reason: collision with root package name */
    public final Intent f7027H;

    /* renamed from: I  reason: collision with root package name */
    public final Intent f7028I;

    /* renamed from: J  reason: collision with root package name */
    public final CharSequence f7029J;

    /* renamed from: K  reason: collision with root package name */
    public L0 f7030K;

    /* renamed from: L  reason: collision with root package name */
    public View.OnFocusChangeListener f7031L;

    /* renamed from: M  reason: collision with root package name */
    public View.OnClickListener f7032M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f7033N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f7034O;

    /* renamed from: P  reason: collision with root package name */
    public b f7035P;
    public boolean Q;

    /* renamed from: R  reason: collision with root package name */
    public CharSequence f7036R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f7037S;

    /* renamed from: T  reason: collision with root package name */
    public boolean f7038T;

    /* renamed from: U  reason: collision with root package name */
    public int f7039U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f7040V;

    /* renamed from: W  reason: collision with root package name */
    public String f7041W;

    /* renamed from: p  reason: collision with root package name */
    public final SearchAutoComplete f7042p;

    /* renamed from: p0  reason: collision with root package name */
    public CharSequence f7043p0;

    /* renamed from: q  reason: collision with root package name */
    public final View f7044q;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f7045q0;

    /* renamed from: r  reason: collision with root package name */
    public final View f7046r;

    /* renamed from: r0  reason: collision with root package name */
    public int f7047r0;

    /* renamed from: s  reason: collision with root package name */
    public final View f7048s;

    /* renamed from: s0  reason: collision with root package name */
    public SearchableInfo f7049s0;

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f7050t;

    /* renamed from: t0  reason: collision with root package name */
    public Bundle f7051t0;

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f7052u;

    /* renamed from: u0  reason: collision with root package name */
    public final H0 f7053u0 = new H0(this, 0);

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f7054v;
    public final H0 v0 = new H0(this, 1);

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f7055w;

    /* renamed from: w0  reason: collision with root package name */
    public final WeakHashMap f7056w0 = new WeakHashMap();
    public final View x;

    /* renamed from: y  reason: collision with root package name */
    public O0 f7057y;

    /* renamed from: z  reason: collision with root package name */
    public final Rect f7058z = new Rect();

    public static class SearchAutoComplete extends C1541o {

        /* renamed from: e  reason: collision with root package name */
        public int f7059e = getThreshold();

        /* renamed from: f  reason: collision with root package name */
        public SearchView f7060f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f7061g;

        /* renamed from: h  reason: collision with root package name */
        public final d f7062h = new d(this);

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i9 = configuration.screenHeightDp;
            if (i6 >= 960 && i9 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 >= 600) {
                return 192;
            }
            if (i6 < 640 || i9 < 480) {
                return 160;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            f fVar = SearchView.f7019x0;
            fVar.getClass();
            f.a();
            Method method = fVar.f4374c;
            if (method != null) {
                try {
                    method.invoke(this, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }

        public final boolean enoughToFilter() {
            if (this.f7059e <= 0 || super.enoughToFilter()) {
                return true;
            }
            return false;
        }

        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f7061g) {
                d dVar = this.f7062h;
                removeCallbacks(dVar);
                post(dVar);
            }
            return onCreateInputConnection;
        }

        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        public final void onFocusChanged(boolean z9, int i6, Rect rect) {
            super.onFocusChanged(z9, i6, rect);
            SearchView searchView = this.f7060f;
            searchView.y(searchView.f7034O);
            searchView.post(searchView.f7053u0);
            if (searchView.f7042p.hasFocus()) {
                searchView.n();
            }
        }

        public final boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f7060f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        public final void onWindowFocusChanged(boolean z9) {
            super.onWindowFocusChanged(z9);
            if (z9 && this.f7060f.hasFocus() && getVisibility() == 0) {
                this.f7061g = true;
                Context context = getContext();
                f fVar = SearchView.f7019x0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        public final void performCompletion() {
        }

        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z9) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.f7062h;
            if (!z9) {
                this.f7061g = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f7061g = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f7061g = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f7060f = searchView;
        }

        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f7059e = i6;
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [N7.f, java.lang.Object] */
    static {
        f fVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            Class<AutoCompleteTextView> cls = AutoCompleteTextView.class;
            ? obj = new Object();
            obj.f4372a = null;
            obj.f4373b = null;
            obj.f4374c = null;
            f.a();
            try {
                Method declaredMethod = cls.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                obj.f4372a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = cls.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                obj.f4373b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = cls.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});
                obj.f4374c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            fVar = obj;
        }
        f7019x0 = fVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SearchView(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r3 = r20
            r5 = 2130904119(0x7f030437, float:1.7415075E38)
            r7.<init>(r8, r3, r5)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.f7058z = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.f7020A = r0
            r9 = 2
            int[] r0 = new int[r9]
            r7.f7021B = r0
            int[] r0 = new int[r9]
            r7.f7022C = r0
            p.H0 r0 = new p.H0
            r1 = 0
            r0.<init>(r7, r1)
            r7.f7053u0 = r0
            p.H0 r0 = new p.H0
            r1 = 1
            r0.<init>(r7, r1)
            r7.v0 = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r7.f7056w0 = r0
            androidx.appcompat.widget.a r10 = new androidx.appcompat.widget.a
            r10.<init>(r7)
            androidx.appcompat.widget.b r11 = new androidx.appcompat.widget.b
            r11.<init>(r7)
            p.J0 r12 = new p.J0
            r12.<init>(r7)
            F5.i r13 = new F5.i
            r0 = 3
            r13.<init>(r7, r0)
            K6.e r14 = new K6.e
            r0 = 2
            r14.<init>(r7, r0)
            R6.b r15 = new R6.b
            r15.<init>(r7, r0)
            int[] r2 = h.C1014a.f16825v
            g6.V r6 = new g6.V
            r4 = 0
            android.content.res.TypedArray r1 = r8.obtainStyledAttributes(r3, r2, r5, r4)
            r6.<init>((android.content.Context) r8, (android.content.res.TypedArray) r1)
            r16 = 0
            r0 = r18
            r17 = r1
            r1 = r19
            r3 = r20
            r9 = 0
            r4 = r17
            r9 = r6
            r6 = r16
            androidx.core.view.ViewCompat.a0(r0, r1, r2, r3, r4, r5, r6)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r19)
            r1 = 19
            r2 = 2131427353(0x7f0b0019, float:1.847632E38)
            r3 = r17
            int r1 = r3.getResourceId(r1, r2)
            r2 = 1
            r0.inflate(r1, r7, r2)
            r0 = 2131231852(0x7f08046c, float:1.8079797E38)
            android.view.View r0 = r7.findViewById(r0)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = (androidx.appcompat.widget.SearchView.SearchAutoComplete) r0
            r7.f7042p = r0
            r0.setSearchView(r7)
            r1 = 2131231848(0x7f080468, float:1.8079789E38)
            android.view.View r1 = r7.findViewById(r1)
            r7.f7044q = r1
            r1 = 2131231851(0x7f08046b, float:1.8079795E38)
            android.view.View r1 = r7.findViewById(r1)
            r7.f7046r = r1
            r4 = 2131231928(0x7f0804b8, float:1.807995E38)
            android.view.View r4 = r7.findViewById(r4)
            r7.f7048s = r4
            r5 = 2131231846(0x7f080466, float:1.8079785E38)
            android.view.View r5 = r7.findViewById(r5)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r7.f7050t = r5
            r6 = 2131231849(0x7f080469, float:1.807979E38)
            android.view.View r6 = r7.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r7.f7052u = r6
            r8 = 2131231847(0x7f080467, float:1.8079787E38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r7.f7054v = r8
            r2 = 2131231853(0x7f08046d, float:1.8079799E38)
            android.view.View r2 = r7.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r7.f7055w = r2
            r16 = r11
            r11 = 2131231850(0x7f08046a, float:1.8079793E38)
            android.view.View r11 = r7.findViewById(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r7.f7023D = r11
            r17 = r14
            r14 = 20
            android.graphics.drawable.Drawable r14 = r9.Q(r14)
            androidx.core.view.ViewCompat.f0(r1, r14)
            r1 = 25
            android.graphics.drawable.Drawable r1 = r9.Q(r1)
            androidx.core.view.ViewCompat.f0(r4, r1)
            r1 = 23
            android.graphics.drawable.Drawable r4 = r9.Q(r1)
            r5.setImageDrawable(r4)
            r4 = 15
            android.graphics.drawable.Drawable r4 = r9.Q(r4)
            r6.setImageDrawable(r4)
            r4 = 12
            android.graphics.drawable.Drawable r4 = r9.Q(r4)
            r8.setImageDrawable(r4)
            r4 = 28
            android.graphics.drawable.Drawable r4 = r9.Q(r4)
            r2.setImageDrawable(r4)
            android.graphics.drawable.Drawable r1 = r9.Q(r1)
            r11.setImageDrawable(r1)
            r1 = 22
            android.graphics.drawable.Drawable r1 = r9.Q(r1)
            r7.f7024E = r1
            android.content.res.Resources r1 = r18.getResources()
            r4 = 2131820684(0x7f11008c, float:1.927409E38)
            java.lang.String r1 = r1.getString(r4)
            K5.e.x(r5, r1)
            r1 = 26
            r4 = 2131427352(0x7f0b0018, float:1.8476318E38)
            int r1 = r3.getResourceId(r1, r4)
            r7.f7025F = r1
            r1 = 13
            r4 = 0
            int r1 = r3.getResourceId(r1, r4)
            r7.f7026G = r1
            r5.setOnClickListener(r10)
            r8.setOnClickListener(r10)
            r6.setOnClickListener(r10)
            r2.setOnClickListener(r10)
            r0.setOnClickListener(r10)
            r0.addTextChangedListener(r15)
            r0.setOnEditorActionListener(r12)
            r0.setOnItemClickListener(r13)
            r1 = r17
            r0.setOnItemSelectedListener(r1)
            r1 = r16
            r0.setOnKeyListener(r1)
            p.I0 r1 = new p.I0
            r1.<init>(r7)
            r0.setOnFocusChangeListener(r1)
            r1 = 18
            r2 = 1
            boolean r1 = r3.getBoolean(r1, r2)
            r7.setIconifiedByDefault(r1)
            r1 = -1
            r2 = 2
            int r2 = r3.getDimensionPixelSize(r2, r1)
            if (r2 == r1) goto L_0x0196
            r7.setMaxWidth(r2)
        L_0x0196:
            r2 = 14
            java.lang.CharSequence r2 = r3.getText(r2)
            r7.f7029J = r2
            r2 = 21
            java.lang.CharSequence r2 = r3.getText(r2)
            r7.f7036R = r2
            r2 = 6
            int r2 = r3.getInt(r2, r1)
            if (r2 == r1) goto L_0x01b0
            r7.setImeOptions(r2)
        L_0x01b0:
            r2 = 5
            int r2 = r3.getInt(r2, r1)
            if (r2 == r1) goto L_0x01ba
            r7.setInputType(r2)
        L_0x01ba:
            r1 = 1
            boolean r1 = r3.getBoolean(r1, r1)
            r7.setFocusable(r1)
            r9.Z()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.speech.action.WEB_SEARCH"
            r1.<init>(r2)
            r7.f7027H = r1
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r2)
            java.lang.String r3 = "android.speech.extra.LANGUAGE_MODEL"
            java.lang.String r4 = "web_search"
            r1.putExtra(r3, r4)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "android.speech.action.RECOGNIZE_SPEECH"
            r1.<init>(r3)
            r7.f7028I = r1
            r1.addFlags(r2)
            int r0 = r0.getDropDownAnchor()
            android.view.View r0 = r7.findViewById(r0)
            r7.x = r0
            if (r0 == 0) goto L_0x01fb
            A3.e r1 = new A3.e
            r2 = 1
            r1.<init>(r7, r2)
            r0.addOnLayoutChangeListener(r1)
        L_0x01fb:
            boolean r0 = r7.f7033N
            r7.y(r0)
            r18.v()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        int i6;
        SearchAutoComplete searchAutoComplete = this.f7042p;
        searchAutoComplete.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i6 = 0;
        } else {
            i6 = charSequence.length();
        }
        searchAutoComplete.setSelection(i6);
    }

    public final void b() {
        if (!this.f7045q0) {
            this.f7045q0 = true;
            SearchAutoComplete searchAutoComplete = this.f7042p;
            int imeOptions = searchAutoComplete.getImeOptions();
            this.f7047r0 = imeOptions;
            searchAutoComplete.setImeOptions(imeOptions | 33554432);
            searchAutoComplete.setText("");
            setIconified(false);
        }
    }

    public final void clearFocus() {
        this.f7038T = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f7042p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f7038T = false;
    }

    public final void e() {
        SearchAutoComplete searchAutoComplete = this.f7042p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f7043p0 = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f7047r0);
        this.f7045q0 = false;
    }

    public int getImeOptions() {
        return this.f7042p.getImeOptions();
    }

    public int getInputType() {
        return this.f7042p.getInputType();
    }

    public int getMaxWidth() {
        return this.f7039U;
    }

    public CharSequence getQuery() {
        return this.f7042p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f7036R;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f7049s0;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f7029J;
        }
        return getContext().getText(this.f7049s0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f7026G;
    }

    public int getSuggestionRowLayout() {
        return this.f7025F;
    }

    public b getSuggestionsAdapter() {
        return this.f7035P;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f7043p0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f7051t0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f7049s0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i6;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7051t0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i6 = searchableInfo.getVoiceMaxResults();
        } else {
            i6 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i6);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        int i6 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f7042p;
        if (i6 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        f fVar = f7019x0;
        fVar.getClass();
        f.a();
        Method method = fVar.f4372a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        fVar.getClass();
        f.a();
        Method method2 = fVar.f4373b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f7042p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f7033N) {
            clearFocus();
            y(true);
        }
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.f7053u0);
        post(this.v0);
        super.onDetachedFromWindow();
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        if (z9) {
            int[] iArr = this.f7021B;
            SearchAutoComplete searchAutoComplete = this.f7042p;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f7022C;
            getLocationInWindow(iArr2);
            int i12 = iArr[1] - iArr2[1];
            int i13 = iArr[0] - iArr2[0];
            Rect rect = this.f7058z;
            rect.set(i13, i12, searchAutoComplete.getWidth() + i13, searchAutoComplete.getHeight() + i12);
            int i14 = rect.left;
            int i15 = rect.right;
            int i16 = i11 - i9;
            Rect rect2 = this.f7020A;
            rect2.set(i14, 0, i15, i16);
            O0 o02 = this.f7057y;
            if (o02 == null) {
                O0 o03 = new O0(searchAutoComplete, rect2, rect);
                this.f7057y = o03;
                setTouchDelegate(o03);
                return;
            }
            o02.f21693b.set(rect2);
            Rect rect3 = o02.f21695d;
            rect3.set(rect2);
            int i17 = -o02.f21696e;
            rect3.inset(i17, i17);
            o02.f21694c.set(rect);
        }
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        if (this.f7034O) {
            super.onMeasure(i6, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == Integer.MIN_VALUE) {
            int i11 = this.f7039U;
            size = i11 > 0 ? Math.min(i11, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f7039U;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i10 = this.f7039U) > 0) {
            size = Math.min(i10, size);
        }
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof N0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        N0 n02 = (N0) parcelable;
        super.onRestoreInstanceState(n02.f7980a);
        y(n02.f21691c);
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [p.N0, android.os.Parcelable, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f21691c = this.f7034O;
        return bVar;
    }

    public final void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        post(this.f7053u0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:22|23) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r0.getPosition();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x007e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(int r6) {
        /*
            r5 = this;
            Z.b r0 = r5.f7035P
            android.database.Cursor r0 = r0.f6573c
            if (r0 == 0) goto L_0x0091
            boolean r6 = r0.moveToPosition(r6)
            if (r6 == 0) goto L_0x0091
            r6 = 0
            int r1 = p.Q0.x     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r1 = "suggest_intent_action"
            int r1 = r0.getColumnIndex(r1)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r1 = p.Q0.h(r0, r1)     // Catch:{ RuntimeException -> 0x007e }
            if (r1 != 0) goto L_0x0021
            android.app.SearchableInfo r1 = r5.f7049s0     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r1 = r1.getSuggestIntentAction()     // Catch:{ RuntimeException -> 0x007e }
        L_0x0021:
            if (r1 != 0) goto L_0x0025
            java.lang.String r1 = "android.intent.action.SEARCH"
        L_0x0025:
            java.lang.String r2 = "suggest_intent_data"
            int r2 = r0.getColumnIndex(r2)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r2 = p.Q0.h(r0, r2)     // Catch:{ RuntimeException -> 0x007e }
            if (r2 != 0) goto L_0x0037
            android.app.SearchableInfo r2 = r5.f7049s0     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r2 = r2.getSuggestIntentData()     // Catch:{ RuntimeException -> 0x007e }
        L_0x0037:
            if (r2 == 0) goto L_0x005d
            java.lang.String r3 = "suggest_intent_data_id"
            int r3 = r0.getColumnIndex(r3)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r3 = p.Q0.h(r0, r3)     // Catch:{ RuntimeException -> 0x007e }
            if (r3 == 0) goto L_0x005d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x007e }
            r4.<init>()     // Catch:{ RuntimeException -> 0x007e }
            r4.append(r2)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r2 = "/"
            r4.append(r2)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r2 = android.net.Uri.encode(r3)     // Catch:{ RuntimeException -> 0x007e }
            r4.append(r2)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r2 = r4.toString()     // Catch:{ RuntimeException -> 0x007e }
        L_0x005d:
            if (r2 != 0) goto L_0x0061
            r2 = r6
            goto L_0x0065
        L_0x0061:
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch:{ RuntimeException -> 0x007e }
        L_0x0065:
            java.lang.String r3 = "suggest_intent_query"
            int r3 = r0.getColumnIndex(r3)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r3 = p.Q0.h(r0, r3)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r4 = "suggest_intent_extra_data"
            int r4 = r0.getColumnIndex(r4)     // Catch:{ RuntimeException -> 0x007e }
            java.lang.String r4 = p.Q0.h(r0, r4)     // Catch:{ RuntimeException -> 0x007e }
            android.content.Intent r6 = r5.l(r1, r2, r4, r3)     // Catch:{ RuntimeException -> 0x007e }
            goto L_0x0083
        L_0x007e:
            r0.getPosition()     // Catch:{ RuntimeException -> 0x0082 }
            goto L_0x0083
        L_0x0082:
        L_0x0083:
            if (r6 != 0) goto L_0x0086
            goto L_0x0091
        L_0x0086:
            android.content.Context r0 = r5.getContext()     // Catch:{ RuntimeException -> 0x008e }
            r0.startActivity(r6)     // Catch:{ RuntimeException -> 0x008e }
            goto L_0x0091
        L_0x008e:
            r6.toString()
        L_0x0091:
            r6 = 0
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r5.f7042p
            r0.setImeVisibility(r6)
            r0.dismissDropDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.p(int):void");
    }

    public final void q(int i6) {
        Editable text = this.f7042p.getText();
        Cursor cursor = this.f7035P.f6573c;
        if (cursor != null) {
            if (cursor.moveToPosition(i6)) {
                String c9 = this.f7035P.c(cursor);
                if (c9 != null) {
                    setQuery(c9);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final boolean requestFocus(int i6, Rect rect) {
        if (this.f7038T || !isFocusable()) {
            return false;
        }
        if (this.f7034O) {
            return super.requestFocus(i6, rect);
        }
        boolean requestFocus = this.f7042p.requestFocus(i6, rect);
        if (requestFocus) {
            y(false);
        }
        return requestFocus;
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.f7042p;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            L0 l02 = this.f7030K;
            if (l02 != null) {
                l02.onQueryTextSubmit(text.toString());
                return;
            }
            if (this.f7049s0 != null) {
                getContext().startActivity(l("android.intent.action.SEARCH", (Uri) null, (String) null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f7051t0 = bundle;
    }

    public void setIconified(boolean z9) {
        if (z9) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f7042p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f7032M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z9) {
        if (this.f7033N != z9) {
            this.f7033N = z9;
            y(z9);
            v();
        }
    }

    public void setImeOptions(int i6) {
        this.f7042p.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f7042p.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.f7039U = i6;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f7031L = onFocusChangeListener;
    }

    public void setOnQueryTextListener(L0 l02) {
        this.f7030K = l02;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f7032M = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f7036R = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z9) {
        int i6;
        this.f7037S = z9;
        b bVar = this.f7035P;
        if (bVar instanceof Q0) {
            Q0 q02 = (Q0) bVar;
            if (z9) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            q02.f21711p = i6;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        int i6;
        this.f7049s0 = searchableInfo;
        Intent intent = null;
        boolean z9 = true;
        SearchAutoComplete searchAutoComplete = this.f7042p;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f7049s0.getImeOptions());
            int inputType = this.f7049s0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f7049s0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            b bVar = this.f7035P;
            if (bVar != null) {
                bVar.b((Cursor) null);
            }
            if (this.f7049s0.getSuggestAuthority() != null) {
                Q0 q02 = new Q0(getContext(), this, this.f7049s0, this.f7056w0);
                this.f7035P = q02;
                searchAutoComplete.setAdapter(q02);
                Q0 q03 = (Q0) this.f7035P;
                if (this.f7037S) {
                    i6 = 2;
                } else {
                    i6 = 1;
                }
                q03.f21711p = i6;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f7049s0;
        boolean z10 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f7049s0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f7027H;
            } else if (this.f7049s0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f7028I;
            }
            if (intent != null) {
                if (getContext().getPackageManager().resolveActivity(intent, 65536) == null) {
                    z9 = false;
                }
                z10 = z9;
            }
        }
        this.f7040V = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f7034O);
    }

    public void setSubmitButtonEnabled(boolean z9) {
        this.Q = z9;
        y(this.f7034O);
    }

    public void setSuggestionsAdapter(b bVar) {
        this.f7035P = bVar;
        this.f7042p.setAdapter(bVar);
    }

    public final void t() {
        int i6;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f7042p.getText());
        if (!isEmpty || (this.f7033N && !this.f7045q0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        ImageView imageView = this.f7054v;
        imageView.setVisibility(i6);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    public final void u() {
        int[] iArr;
        if (this.f7042p.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f7046r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f7048s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void v() {
        Drawable drawable;
        SpannableStringBuilder queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z9 = this.f7033N;
        SearchAutoComplete searchAutoComplete = this.f7042p;
        if (z9 && (drawable = this.f7024E) != null) {
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void w() {
        int i6;
        if ((this.Q || this.f7040V) && !this.f7034O && (this.f7052u.getVisibility() == 0 || this.f7055w.getVisibility() == 0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f7048s.setVisibility(i6);
    }

    public final void x(boolean z9) {
        int i6;
        boolean z10 = this.Q;
        if (!z10 || ((!z10 && !this.f7040V) || this.f7034O || !hasFocus() || (!z9 && this.f7040V))) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        this.f7052u.setVisibility(i6);
    }

    public final void y(boolean z9) {
        int i6;
        int i9;
        int i10;
        this.f7034O = z9;
        int i11 = 8;
        if (z9) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f7042p.getText());
        this.f7050t.setVisibility(i6);
        x(!isEmpty);
        if (z9) {
            i9 = 8;
        } else {
            i9 = 0;
        }
        this.f7044q.setVisibility(i9);
        ImageView imageView = this.f7023D;
        if (imageView.getDrawable() == null || this.f7033N) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        imageView.setVisibility(i10);
        t();
        if (this.f7040V && !this.f7034O && isEmpty) {
            this.f7052u.setVisibility(8);
            i11 = 0;
        }
        this.f7055w.setVisibility(i11);
        w();
    }

    public void setOnCloseListener(K0 k02) {
    }

    public void setOnSuggestionListener(M0 m02) {
    }
}
