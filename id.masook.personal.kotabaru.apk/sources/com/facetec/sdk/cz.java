package com.facetec.sdk;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import com.facetec.sdk.aq;
import com.facetec.sdk.ba;
import com.facetec.sdk.fa;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;
import com.facetec.sdk.qj;
import java.util.Locale;
import org.json.JSONObject;

public final class cz extends aq {

    /* renamed from: a  reason: collision with root package name */
    ImageView f10730a;

    /* renamed from: b  reason: collision with root package name */
    ImageView f10731b;

    /* renamed from: c  reason: collision with root package name */
    LinearLayout f10732c;

    /* renamed from: d  reason: collision with root package name */
    ImageView f10733d;

    /* renamed from: e  reason: collision with root package name */
    ImageView f10734e;

    /* renamed from: f  reason: collision with root package name */
    LinearLayout f10735f;

    /* renamed from: g  reason: collision with root package name */
    TextView f10736g;

    /* renamed from: h  reason: collision with root package name */
    TextView f10737h;

    /* renamed from: i  reason: collision with root package name */
    TextView f10738i;
    TextView j;

    /* renamed from: k  reason: collision with root package name */
    dj f10739k;

    /* renamed from: l  reason: collision with root package name */
    GradientDrawable f10740l;

    /* renamed from: m  reason: collision with root package name */
    Bitmap f10741m;

    /* renamed from: n  reason: collision with root package name */
    TextView f10742n;

    /* renamed from: o  reason: collision with root package name */
    TextView f10743o;

    /* renamed from: p  reason: collision with root package name */
    private LinearLayout f10744p;

    /* renamed from: q  reason: collision with root package name */
    boolean f10745q = false;

    /* renamed from: r  reason: collision with root package name */
    private ImageView f10746r;

    /* renamed from: s  reason: collision with root package name */
    private LinearLayout f10747s;

    /* renamed from: t  reason: collision with root package name */
    private LinearLayout f10748t;

    /* renamed from: u  reason: collision with root package name */
    private TextView f10749u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f10750v = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            cz.this.d();
            cz czVar = cz.this;
            if (!czVar.f10745q) {
                czVar.f10745q = true;
                czVar.e();
            }
        }
    };

    /* renamed from: y  reason: collision with root package name */
    private RoundedBitmapDrawable f10751y;

    /* renamed from: com.facetec.sdk.cz$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f10753e;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.facetec.sdk.da[] r0 = com.facetec.sdk.da.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10753e = r0
                com.facetec.sdk.da r1 = com.facetec.sdk.da.LIGHTING_AND_NEUTRAL_EXPRESSION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10753e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.da r1 = com.facetec.sdk.da.LIGHTING_ONLY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10753e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.da r1 = com.facetec.sdk.da.NEUTRAL_EXPRESSION_ONLY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10753e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.da r1 = com.facetec.sdk.da.BLURRY_ONLY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cz.AnonymousClass4.<clinit>():void");
        }
    }

    private static boolean c(dl dlVar) {
        int i6 = 0;
        while (i6 < Cdo.f10863b.length()) {
            try {
                JSONObject jSONObject = Cdo.f10863b.getJSONObject(i6);
                String string = jSONObject.getString("overrideKey");
                dl dlVar2 = (dl) jSONObject.get("type");
                if (FaceTecSDK.f9398a.f9369s.get(string) != null && FaceTecSDK.f9398a.f9369s.get(string).equals(jSONObject.getString("overrideValue")) && dlVar2 == dlVar) {
                    return true;
                }
                i6++;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        e();
        this.j.getViewTreeObserver().addOnGlobalLayoutListener(this.f10750v);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00bb, code lost:
        r0 = getResources();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r6 = this;
            android.graphics.Bitmap r0 = r6.f10741m
            if (r0 == 0) goto L_0x00b3
            int r0 = r0.getHeight()
            float r0 = (float) r0
            android.graphics.Bitmap r1 = r6.f10741m
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 0
            r4 = 1071862776(0x3fe353f8, float:1.776)
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 > 0) goto L_0x0048
            android.graphics.Bitmap r0 = r6.f10741m
            int r0 = r0.getHeight()
            float r0 = (float) r0
            float r0 = r0 / r4
            android.graphics.Bitmap r4 = r6.f10741m
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r0
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0078
            android.graphics.Bitmap r3 = r6.f10741m
            int r4 = r3.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r0
            float r4 = r4 / r2
            int r2 = (int) r4
            int r0 = (int) r0
            android.graphics.Bitmap r4 = r6.f10741m
            int r4 = r4.getHeight()
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r2, r1, r0, r4)
            r6.f10741m = r0
            goto L_0x0078
        L_0x0048:
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0078
            android.graphics.Bitmap r0 = r6.f10741m
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r0 = r0 * r4
            android.graphics.Bitmap r4 = r6.f10741m
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r4 = r4 - r0
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0078
            android.graphics.Bitmap r3 = r6.f10741m
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r4 = r4 - r0
            float r4 = r4 / r2
            int r2 = (int) r4
            android.graphics.Bitmap r4 = r6.f10741m
            int r4 = r4.getWidth()
            int r0 = (int) r0
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r1, r2, r4, r0)
            r6.f10741m = r0
        L_0x0078:
            android.graphics.Bitmap r0 = r6.f10741m
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.graphics.Bitmap r1 = r6.f10741m
            int r1 = r1.getHeight()
            double r4 = (double) r1
            double r4 = r4 * r2
            int r1 = (int) r4
            android.graphics.Bitmap r2 = r6.f10741m
            int r3 = r2.getWidth()
            int r3 = r3 - r0
            int r3 = r3 / 2
            android.graphics.Bitmap r4 = r6.f10741m
            int r4 = r4.getHeight()
            int r4 = r4 - r1
            int r4 = r4 / 2
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r2, r3, r4, r0, r1)
            r6.f10741m = r0
            android.content.res.Resources r0 = r6.getResources()
            android.graphics.Bitmap r1 = r6.f10741m
            N.c r2 = new N.c
            r2.<init>(r0, r1)
            r6.f10751y = r2
        L_0x00b3:
            com.facetec.sdk.dl r0 = com.facetec.sdk.dl.YOUR_ZOOM_IMAGE_OVERRIDE
            boolean r0 = c(r0)
            if (r0 == 0) goto L_0x00de
            android.content.res.Resources r0 = r6.getResources()
            android.app.Activity r1 = r6.getActivity()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r2 = "zoom_your_zoom_image_override"
            java.lang.String r3 = "drawable"
            int r1 = r0.getIdentifier(r2, r3, r1)
            if (r1 == 0) goto L_0x00de
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeResource(r0, r1)
            r6.f10741m = r1
            N.c r2 = new N.c
            r2.<init>(r0, r1)
            r6.f10751y = r2
        L_0x00de:
            boolean r0 = com.facetec.sdk.bd.f9994h
            if (r0 != 0) goto L_0x00e9
            android.widget.ImageView r0 = r6.f10733d
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.setScaleX(r1)
        L_0x00e9:
            android.widget.ImageView r0 = r6.f10733d
            androidx.core.graphics.drawable.RoundedBitmapDrawable r1 = r6.f10751y
            r0.setImageDrawable(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cz.a():void");
    }

    public final void d() {
        TextView textView = this.j;
        if (textView != null) {
            textView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f10750v);
        }
    }

    public final void e() {
        float f9;
        float f10;
        float e9 = di.e() * di.a();
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int round = Math.round(((float) ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue()) * di.e());
        int measuredHeight = this.f10748t.getMeasuredHeight();
        if (Locale.getDefault().getLanguage().equals("ar")) {
            f10 = 0.08f;
            f9 = 0.09f;
        } else {
            f10 = 0.06f;
            f9 = 0.07f;
        }
        float f11 = (float) measuredHeight;
        int round2 = Math.round(f10 * f11);
        if (((double) di.c()) < 1.4d && dm.b().heightPixels < 900) {
            round2 = Math.round(f11 * f9);
        }
        int round3 = (int) Math.round(((double) round2) * 0.85d);
        int round4 = (int) Math.round(((double) round3) * 0.85d);
        int height = this.f10746r.getHeight() + round4 + ((LinearLayout.LayoutParams) this.f10743o.getLayoutParams()).topMargin;
        this.f10744p.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10747s.getLayoutParams();
        layoutParams.height = height;
        layoutParams.weight = 0.0f;
        this.f10747s.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams2.height = round2;
        layoutParams2.weight = 0.0f;
        this.j.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f10737h.getLayoutParams();
        layoutParams3.height = round3;
        layoutParams3.weight = 0.0f;
        this.f10737h.setLayoutParams(layoutParams3);
        this.f10738i.setLayoutParams(layoutParams3);
        this.f10736g.setLayoutParams(layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f10743o.getLayoutParams();
        layoutParams4.height = round4;
        this.f10743o.setLayoutParams(layoutParams4);
        this.f10742n.setLayoutParams(layoutParams4);
        int width = this.j.getWidth();
        if (di.bp()) {
            int round5 = Math.round(ba.d(35) * e9);
            int[] iArr = new int[2];
            this.f10749u.getLocationInWindow(iArr);
            int round6 = (int) (((long) (iArr[1] + round5)) - Math.round(((double) round) / 2.0d));
            int[] iArr2 = new int[2];
            this.j.getLocationInWindow(iArr2);
            if (iArr2[1] < round6) {
                width -= round5 << 1;
            }
        }
        ba.e eVar = new ba.e(width, round2);
        ba.e eVar2 = new ba.e(this.f10737h.getWidth(), round3);
        ba.e eVar3 = new ba.e(this.f10738i.getWidth(), round3);
        ba.e eVar4 = new ba.e(this.f10736g.getWidth(), round3);
        ba.e eVar5 = new ba.e(this.f10743o.getWidth(), round4);
        ba.e eVar6 = new ba.e(this.f10742n.getWidth(), round4);
        int round7 = Math.round(ba.e(8));
        int round8 = Math.round(ba.e(40));
        int round9 = Math.round(ba.e(5));
        int round10 = Math.round(ba.e(36));
        int c9 = ba.c(this.j, eVar, round7, round8);
        int c10 = ba.c(this.f10737h, eVar2, round9, round10);
        int c11 = ba.c(this.f10738i, eVar3, round9, round10);
        int c12 = ba.c(this.f10736g, eVar4, round9, round10);
        int c13 = ba.c(this.f10743o, eVar5, round9, round10);
        int c14 = ba.c(this.f10742n, eVar6, round9, round10);
        int round11 = (int) Math.round(((double) c9) * 0.85d);
        if (c10 >= round11) {
            c10 = round11;
        }
        if (this.f10738i.getText().toString().isEmpty() || c11 >= c10) {
            c11 = c10;
        }
        if (this.f10736g.getText().toString().isEmpty() || c12 >= c11) {
            c12 = c11;
        }
        int round12 = (int) Math.round(((double) c12) * 0.85d);
        if (c13 >= round12) {
            c13 = round12;
        }
        if (c14 >= c13) {
            c14 = c13;
        }
        this.j.setTextSize(0, (float) c9);
        float f12 = (float) c12;
        this.f10737h.setTextSize(0, f12);
        this.f10738i.setTextSize(0, f12);
        this.f10736g.setTextSize(0, f12);
        float f13 = (float) c14;
        this.f10743o.setTextSize(0, f13);
        this.f10742n.setTextSize(0, f13);
        this.j.getLayoutParams().height = -2;
        this.f10737h.getLayoutParams().height = -2;
        this.f10738i.getLayoutParams().height = -2;
        this.f10736g.getLayoutParams().height = -2;
        this.f10743o.getLayoutParams().height = -2;
        this.f10742n.getLayoutParams().height = -2;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_retry_screen_center_content_fragment, viewGroup, false);
    }

    public final void onDestroy() {
        super.onDestroy();
        d();
    }

    public final void onStart() {
        super.onStart();
        d(new C(this, 10), 100);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        da daVar;
        int i6;
        super.onViewCreated(view, bundle);
        this.f10748t = (LinearLayout) view.findViewById(R.id.contentLayout);
        this.j = (TextView) view.findViewById(R.id.headerTextView);
        this.f10737h = (TextView) view.findViewById(R.id.messageTextView);
        this.f10738i = (TextView) view.findViewById(R.id.instructionMessage1TextView);
        this.f10736g = (TextView) view.findViewById(R.id.instructionMessage2TextView);
        this.f10742n = (TextView) view.findViewById(R.id.yourZoomSubimageTextView);
        this.f10743o = (TextView) view.findViewById(R.id.idealZoomSubimageTextView);
        this.f10733d = (ImageView) view.findViewById(R.id.yourZoomImage);
        this.f10746r = (ImageView) view.findViewById(R.id.idealZoomImage);
        this.f10730a = (ImageView) view.findViewById(R.id.idealZoomImageBorder);
        this.f10734e = (ImageView) view.findViewById(R.id.yourZoomImageBorder);
        this.f10731b = (ImageView) view.findViewById(R.id.idealOval);
        this.f10739k = (dj) view.findViewById(R.id.idealImageSlideshowView);
        this.f10749u = (TextView) view.findViewById(R.id.cancelButtonSpacer);
        this.f10732c = (LinearLayout) view.findViewById(R.id.idealZoomLayout);
        this.f10735f = (LinearLayout) view.findViewById(R.id.yourZoomLayout);
        this.f10747s = (LinearLayout) view.findViewById(R.id.sideBySideLayout);
        this.f10744p = (LinearLayout) view.findViewById(R.id.headerAndSubheaderLayout);
        this.f10737h.setImportantForAccessibility(1);
        this.f10738i.setImportantForAccessibility(1);
        this.f10736g.setImportantForAccessibility(1);
        if (di.aR().length != 0) {
            this.f10746r.setVisibility(4);
        }
        TextView textView = this.j;
        Object[] objArr = {Boolean.TRUE, Boolean.FALSE};
        dm.a(textView, (String) di.c(hl.d(), 1861954654, gd.AnonymousClass8.d(), -1861954633, objArr, ga.a(), gd.AnonymousClass9.d()));
        dm.a(this.f10737h, di.g(true, false));
        String d9 = di.d(true);
        String c9 = di.c(true);
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) getActivity();
        if (faceTecSessionActivity == null || (daVar = faceTecSessionActivity.f10007J) == null) {
            daVar = cp.n();
        }
        int i9 = AnonymousClass4.f10753e[daVar.ordinal()];
        if (i9 != 2) {
            if (i9 == 3) {
                this.f10736g.setVisibility(8);
            } else if (i9 == 4) {
                d9 = di.b(true);
                this.f10736g.setVisibility(8);
            }
            c9 = "";
        } else {
            this.f10738i.setVisibility(8);
            d9 = "";
        }
        this.f10738i.setText(d9);
        this.f10736g.setText(c9);
        this.f10742n.setText(di.a(true));
        this.f10743o.setText(di.e(true));
        this.f10742n.setImportantForAccessibility(2);
        this.f10743o.setImportantForAccessibility(2);
        this.f10735f.setImportantForAccessibility(1);
        this.f10735f.setContentDescription(this.f10742n.getText());
        this.f10732c.setImportantForAccessibility(1);
        this.f10732c.setContentDescription(this.f10743o.getText());
        this.j.setTypeface(di.M());
        this.f10737h.setTypeface(di.K());
        this.f10738i.setTypeface(di.P());
        this.f10736g.setTypeface(di.P());
        this.f10742n.setTypeface(di.P());
        this.f10743o.setTypeface(di.P());
        this.j.setLineSpacing(0.0f, 1.1f);
        this.f10737h.setLineSpacing(0.0f, 1.1f);
        this.f10738i.setLineSpacing(0.0f, 1.1f);
        this.f10736g.setLineSpacing(0.0f, 1.1f);
        this.j.setTextColor(di.i((Context) getActivity()));
        this.f10737h.setTextColor(di.g((Context) getActivity()));
        this.f10738i.setTextColor(di.g((Context) getActivity()));
        this.f10736g.setTextColor(di.g((Context) getActivity()));
        this.f10742n.setTextColor(di.g((Context) getActivity()));
        this.f10743o.setTextColor(di.g((Context) getActivity()));
        float a3 = di.a() * di.e();
        float f9 = 28.0f * a3;
        float f10 = a3 * 20.0f;
        this.j.setTextSize(2, f9);
        this.f10737h.setTextSize(2, f10);
        this.f10738i.setTextSize(2, f10);
        this.f10736g.setTextSize(2, f10);
        this.f10742n.setTextSize(2, f10);
        this.f10743o.setTextSize(2, f10);
        this.f10741m = null;
        this.f10751y = null;
        if (faceTecSessionActivity != null) {
            Bitmap bitmap = faceTecSessionActivity.f10005H;
            if (bitmap != null) {
                this.f10741m = bitmap;
            }
            Resources resources = getResources();
            getActivity();
            int e9 = qj.a.e();
            int d10 = gd.AnonymousClass8.d();
            Bitmap decodeResource = BitmapFactory.decodeResource(resources, ((Integer) di.c(hl.d(), -643129085, e9, 643129127, new Object[0], eh.f(), d10)).intValue());
            a();
            this.f10746r.setImageDrawable(new RoundedBitmapDrawable(resources, decodeResource));
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f10740l = gradientDrawable;
            int e10 = fa.AnonymousClass11.e();
            int d11 = ox.e.d();
            gradientDrawable.setCornerRadius(ba.d((int) (((float) ((Integer) di.c(hl.d(), 1911211816, e10, -1911211799, new Object[0], hl.d(), d11)).intValue()) * di.e())));
            GradientDrawable gradientDrawable2 = this.f10740l;
            if (di.m() == 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            gradientDrawable2.setStroke((int) ba.d(Math.max(i6, (int) (((float) di.m()) * di.e()))), di.q((Context) getActivity()));
            this.f10740l.setColor(0);
            RoundedBitmapDrawable roundedBitmapDrawable = new RoundedBitmapDrawable(resources, decodeResource);
            roundedBitmapDrawable.setAlpha(0);
            this.f10730a.setImageDrawable(roundedBitmapDrawable);
            this.f10730a.setBackground(this.f10740l);
            this.f10734e.setImageDrawable(roundedBitmapDrawable);
            this.f10734e.setBackground(this.f10740l);
            this.f10733d.setBackground(this.f10740l);
            this.f10746r.setBackground(this.f10740l);
            this.f10733d.setClipToOutline(true);
            this.f10746r.setClipToOutline(true);
            ImageView imageView = this.f10733d;
            ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
            imageView.setOutlineProvider(viewOutlineProvider);
            this.f10746r.setOutlineProvider(viewOutlineProvider);
            ImageView imageView2 = this.f10731b;
            Object[] objArr2 = {getActivity()};
            imageView2.setColorFilter(((Integer) di.c(gd.AnonymousClass8.d(), -1884758766, gd.AnonymousClass9.d(), 1884758782, objArr2, gd.AnonymousClass8.d(), qn.c())).intValue(), PorterDuff.Mode.SRC_IN);
            float a7 = di.a() * di.e();
            int j5 = pl.j();
            int d12 = gd.AnonymousClass9.d();
            int intValue = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d12)).intValue();
            float f11 = (float) intValue;
            int round = Math.round(f11 / 2.0f);
            int round2 = (int) Math.round(((double) faceTecSessionActivity.f10028k) * 0.45d);
            Bitmap bitmap2 = this.f10741m;
            if (bitmap2 != null) {
                float height = ((float) bitmap2.getHeight()) / ((float) this.f10741m.getWidth());
                if (di.c() >= height) {
                    round2 = Math.round((((float) Math.round(((float) Math.round(faceTecSessionActivity.f10031n)) - (f11 * 3.0f))) / 2.0f) * height);
                }
            }
            ((LinearLayout.LayoutParams) this.j.getLayoutParams()).bottomMargin = Math.round(ba.d(5) * a7);
            int round3 = Math.round(ba.d(5) * a7);
            ((LinearLayout.LayoutParams) this.f10743o.getLayoutParams()).topMargin = round3;
            ((LinearLayout.LayoutParams) this.f10742n.getLayoutParams()).topMargin = round3;
            ((LinearLayout.LayoutParams) this.f10747s.getLayoutParams()).topMargin = Math.round(ba.d(5) * a7);
            ((FrameLayout) view.findViewById(R.id.idealZoomImageContainer)).getLayoutParams().height = round2;
            ((FrameLayout) view.findViewById(R.id.yourZoomImageContainer)).getLayoutParams().height = round2;
            ((LinearLayout.LayoutParams) this.f10735f.getLayoutParams()).setMarginEnd(round);
            ((LinearLayout.LayoutParams) this.f10732c.getLayoutParams()).setMarginStart(round);
            view.setPadding(intValue, intValue, intValue, 0);
        }
    }

    public final TextView b() {
        return this.j;
    }

    public final void d(Runnable runnable) {
        if (du.d()) {
            this.f10737h.setAlpha(1.0f);
            this.j.setAlpha(1.0f);
            this.f10735f.setAlpha(1.0f);
            this.f10732c.setAlpha(1.0f);
            this.f10736g.setAlpha(1.0f);
            this.f10738i.setAlpha(1.0f);
            new aq.c(runnable).run();
            return;
        }
        this.f10737h.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        this.j.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new D(this, runnable, 20))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(int i6, int i9, Runnable runnable) {
        this.f10732c.animate().alpha(1.0f).setDuration((long) i6).setStartDelay((long) i9).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new i1(this, i6, i9, runnable, 1))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i6, int i9, Runnable runnable) {
        this.f10735f.animate().alpha(1.0f).setDuration((long) i6).setStartDelay((long) i9).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new i1(this, i6, i9, runnable, 0))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(int i6, int i9, Runnable runnable) {
        long j5 = (long) i6;
        long j9 = (long) i9;
        this.f10736g.animate().alpha(1.0f).setDuration(j5).setStartDelay(j9).setListener((Animator.AnimatorListener) null).start();
        this.f10738i.animate().alpha(1.0f).setDuration(j5).setStartDelay(j9).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(runnable));
    }
}
