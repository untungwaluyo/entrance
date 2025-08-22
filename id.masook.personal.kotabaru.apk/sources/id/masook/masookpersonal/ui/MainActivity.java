package id.masook.masookpersonal.ui;

import H7.j;
import I6.A;
import I6.c;
import I7.n;
import I7.u;
import L5.f;
import L7.d;
import L7.i;
import M5.b;
import N6.m;
import O2.a;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Html;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import c1.C0436e;
import c1.C0443l;
import c1.x;
import c1.y;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import d1.r;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import f.g;
import f3.C0934k;
import f3.C0939p;
import f8.C0965v;
import f8.C0966w;
import f8.F;
import g6.C0997m;
import g6.V;
import i.C1074a;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.personal.kotabaru.R;
import j6.C1296a;
import j6.C1297b;
import j6.C1299d;
import j6.e;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import k.C1318g;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l1.q;
import n6.C1445A;
import n6.C1454g;
import n6.C1456i;
import n6.C1465r;
import n6.v;
import n6.z;
import org.joda.time.base.BaseDateTime;
import x5.C1843b;

public final class MainActivity extends DaggerAppCompatActivity {

    /* renamed from: U  reason: collision with root package name */
    public static final /* synthetic */ int f17631U = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17632B;

    /* renamed from: C  reason: collision with root package name */
    public C0997m f17633C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17634D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17635E = new j(new e(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public final j f17636F = new j(new e(this, 1));

    /* renamed from: G  reason: collision with root package name */
    public final j f17637G = new j(new e(this, 2));

    /* renamed from: H  reason: collision with root package name */
    public boolean f17638H;

    /* renamed from: I  reason: collision with root package name */
    public String f17639I = new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta")).g("yyyy-MM-dd");

    /* renamed from: J  reason: collision with root package name */
    public boolean f17640J;

    /* renamed from: K  reason: collision with root package name */
    public Dialog f17641K;

    /* renamed from: L  reason: collision with root package name */
    public int f17642L;

    /* renamed from: M  reason: collision with root package name */
    public Toolbar f17643M;

    /* renamed from: N  reason: collision with root package name */
    public ImageView f17644N;

    /* renamed from: O  reason: collision with root package name */
    public TextView f17645O;

    /* renamed from: P  reason: collision with root package name */
    public TextView f17646P;
    public f Q;

    /* renamed from: R  reason: collision with root package name */
    public g f17647R;

    /* renamed from: S  reason: collision with root package name */
    public O3.e f17648S;

    /* renamed from: T  reason: collision with root package name */
    public final C1299d f17649T = new C1299d(this);

    public final void A(C1843b bVar) {
        C0966w.q(C0966w.b(F.f16199a), (i) null, (C0965v) null, new j6.f(this, bVar, (d) null), 3);
    }

    public final void B(String str) {
        Intent f9 = V3.b.f(this, LoginActivity.class, new H7.g[]{new H7.g("extra_ptk_id", str)});
        f9.addFlags(32768);
        f9.addFlags(268435456);
        startActivity(f9);
        finish();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:137:0x024b, code lost:
        if (r1.h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x027f, code lost:
        if (java.lang.String.valueOf(r1).equals(java.lang.String.valueOf(r36.getJadwalDetailId())) != false) goto L_0x0281;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0281, code lost:
        r1 = u();
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x028d, code lost:
        if (r3 == null) goto L_0x0294;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x028f, code lost:
        r3 = r3.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0294, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0295, code lost:
        r11 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02a1, code lost:
        if (r3 == null) goto L_0x02a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02a3, code lost:
        r3 = r3.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x02a8, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02a9, code lost:
        r14 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x02b5, code lost:
        if (r3 == null) goto L_0x02bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x02b7, code lost:
        r3 = r3.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x02bc, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x02bd, code lost:
        r12 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x02c9, code lost:
        if (r3 == null) goto L_0x02d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x02cf, code lost:
        if (r3.f() != true) goto L_0x02d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x02d1, code lost:
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x02d4, code lost:
        r16 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x02d6, code lost:
        r18 = !kotlin.jvm.internal.k.a(r36.getLabel(), "Terlambat");
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x02e8, code lost:
        if (r3 == null) goto L_0x02f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x02ee, code lost:
        if (r3.i() != true) goto L_0x02f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x02f0, code lost:
        r19 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x02f3, code lost:
        r19 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x02f5, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x02fd, code lost:
        if (r3 == null) goto L_0x0308;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0303, code lost:
        if (r3.g() != true) goto L_0x0308;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x0305, code lost:
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x0308, code lost:
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x030a, code lost:
        r3 = r0.Q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x030c, code lost:
        if (r3 == null) goto L_0x0316;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x030e, code lost:
        r8 = r3.f3745d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0310, code lost:
        if (r8 != null) goto L_0x0313;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0313, code lost:
        r23 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0316, code lost:
        r23 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0318, code lost:
        if (r3 == null) goto L_0x0324;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x031a, code lost:
        r3 = r3.f3743b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x031c, code lost:
        if (r3 == null) goto L_0x0324;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x031e, code lost:
        r9 = r3.longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0324, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0326, code lost:
        r7 = true;
        r1.r(new N5.e(r9, r11, r12, r2, r14, r23, r16, r17, r18, r19));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0371, code lost:
        if (r1.h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x0373;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x03a5, code lost:
        if (kotlin.jvm.internal.k.a(r1, java.lang.String.valueOf(r36.getJadwalDetailId())) != false) goto L_0x03a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x03a7, code lost:
        r1 = u();
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x03b3, code lost:
        if (r3 == null) goto L_0x03ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x03b5, code lost:
        r3 = r3.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x03ba, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x03bb, code lost:
        r11 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x03c7, code lost:
        if (r3 == null) goto L_0x03ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x03c9, code lost:
        r3 = r3.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x03ce, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x03cf, code lost:
        r13 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x03db, code lost:
        if (r3 == null) goto L_0x03e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x03dd, code lost:
        r3 = r3.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x03e2, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x03e3, code lost:
        r12 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x03ef, code lost:
        if (r3 == null) goto L_0x03fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x03f5, code lost:
        if (r3.f() != r7) goto L_0x03fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x03f7, code lost:
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x03fa, code lost:
        r16 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x03fc, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0404, code lost:
        if (r3 == null) goto L_0x040f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x040a, code lost:
        if (r3.h() != r7) goto L_0x040f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x040c, code lost:
        r18 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x040f, code lost:
        r18 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0411, code lost:
        r19 = !kotlin.jvm.internal.k.a(r36.getWaktuScan(), "Terlambat");
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x0423, code lost:
        if (r3 == null) goto L_0x042e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0429, code lost:
        if (r3.g() != r7) goto L_0x042e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x042b, code lost:
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x042e, code lost:
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0430, code lost:
        r3 = r0.Q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0432, code lost:
        if (r3 == null) goto L_0x043b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0434, code lost:
        r5 = r3.f3745d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x0436, code lost:
        if (r5 != null) goto L_0x0439;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x0439, code lost:
        r15 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x043b, code lost:
        r15 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x043c, code lost:
        if (r3 == null) goto L_0x0448;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x043e, code lost:
        r3 = r3.f3743b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0440, code lost:
        if (r3 == null) goto L_0x0448;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0442, code lost:
        r9 = r3.longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x0448, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x044a, code lost:
        r1.r(new N5.e(r9, r11, r12, r13, r2, r15, r16, r17, r18, r19));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0493, code lost:
        if (r1.h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x0495;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00bd, code lost:
        if (r1.h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x04c7, code lost:
        if (java.lang.String.valueOf(r1).equals(java.lang.String.valueOf(r36.getJadwalDetailId())) != false) goto L_0x04c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x04c9, code lost:
        r1 = u();
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x04d5, code lost:
        if (r3 == null) goto L_0x04dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x04d7, code lost:
        r3 = r3.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x04dc, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x04dd, code lost:
        r11 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x04e9, code lost:
        if (r3 == null) goto L_0x04f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x04eb, code lost:
        r3 = r3.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x04f0, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x04f1, code lost:
        r14 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x04fd, code lost:
        if (r3 == null) goto L_0x0504;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x04ff, code lost:
        r3 = r3.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0504, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0505, code lost:
        r12 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0511, code lost:
        if (r3 == null) goto L_0x051c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x0517, code lost:
        if (r3.f() != true) goto L_0x051c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x0519, code lost:
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x051c, code lost:
        r16 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x051e, code lost:
        r18 = !kotlin.jvm.internal.k.a(r36.getLabel(), "Terlambat");
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x0530, code lost:
        if (r3 == null) goto L_0x053b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x0536, code lost:
        if (r3.i() != true) goto L_0x053b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:323:0x0538, code lost:
        r19 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:324:0x053b, code lost:
        r19 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x053d, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:326:0x0545, code lost:
        if (r3 == null) goto L_0x0550;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:0x054b, code lost:
        if (r3.g() != true) goto L_0x0550;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x054d, code lost:
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:0x0550, code lost:
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x0552, code lost:
        r3 = r0.Q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x0554, code lost:
        if (r3 == null) goto L_0x055d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:333:0x0556, code lost:
        r5 = r3.f3745d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:334:0x0558, code lost:
        if (r5 != null) goto L_0x055b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x055b, code lost:
        r15 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:336:0x055d, code lost:
        r15 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x055e, code lost:
        if (r3 == null) goto L_0x056a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x0560, code lost:
        r3 = r3.f3743b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:339:0x0562, code lost:
        if (r3 == null) goto L_0x056a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:0x0564, code lost:
        r9 = r3.longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x056a, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x056c, code lost:
        r1.r(new N5.e(r9, r11, r12, r2, r14, r15, r16, r17, r18, r19));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x05b2, code lost:
        if (r1.h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x05b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f1, code lost:
        if (kotlin.jvm.internal.k.a(r1, java.lang.String.valueOf(r36.getJadwalDetailId())) != false) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f3, code lost:
        r1 = u();
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ff, code lost:
        if (r3 == null) goto L_0x0106;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0101, code lost:
        r3 = r3.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0106, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0107, code lost:
        kotlin.jvm.internal.k.f(r2, "subtimeB");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010c, code lost:
        if (r3 == null) goto L_0x012e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0112, code lost:
        if (r3.length() != 0) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0119, code lost:
        if (r3.equals("00:00:00") == false) goto L_0x011c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0128, code lost:
        if (org.joda.time.LocalTime.n(r2).h(org.joda.time.LocalTime.n(r3)) == false) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x012a, code lost:
        r3 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x012b, code lost:
        r26 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x012e, code lost:
        r26 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0130, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0138, code lost:
        if (r3 == null) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x013a, code lost:
        r3 = r3.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013f, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0140, code lost:
        r28 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014c, code lost:
        if (r3 == null) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014e, code lost:
        r3 = r3.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0153, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0154, code lost:
        r29 = java.lang.String.valueOf(r3);
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0160, code lost:
        if (r3 == null) goto L_0x0167;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0162, code lost:
        r3 = r3.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0167, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0168, code lost:
        r27 = java.lang.String.valueOf(r3);
        r31 = !kotlin.jvm.internal.k.a(r36.getLabel(), "Terlambat");
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x017e, code lost:
        if (r3 == null) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0184, code lost:
        if (r3.g() != true) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0186, code lost:
        r32 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0189, code lost:
        r32 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x018b, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0193, code lost:
        if (r3 == null) goto L_0x019e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0199, code lost:
        if (r3.h() != true) goto L_0x019e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x019b, code lost:
        r33 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x019e, code lost:
        r33 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01a0, code lost:
        r3 = u().d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01a8, code lost:
        if (r3 == null) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01ae, code lost:
        if (r3.i() != true) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01b0, code lost:
        r34 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01b3, code lost:
        r34 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01b5, code lost:
        r3 = r0.Q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01b7, code lost:
        if (r3 == null) goto L_0x01c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01b9, code lost:
        r8 = r3.f3745d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01bb, code lost:
        if (r8 != null) goto L_0x01be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01be, code lost:
        r30 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01c1, code lost:
        r30 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01c3, code lost:
        if (r3 == null) goto L_0x01d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01c5, code lost:
        r3 = r3.f3743b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01c7, code lost:
        if (r3 == null) goto L_0x01d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01c9, code lost:
        r24 = r3.longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01d0, code lost:
        r24 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01d2, code lost:
        r1.r(new N5.e(r24, r26, r27, r28, r29, r30, r31, r32, r33, r34));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(id.masook.masookpersonal.data.remote.models.HistoryPresensi r36) {
        /*
            r35 = this;
            r0 = r35
            java.lang.String r1 = r36.getWaktuScan()
            java.lang.String r2 = "yyyy-MM-dd HH:mm:ss"
            Q8.a r3 = org.joda.time.format.a.a(r2)
            org.joda.time.DateTime r1 = org.joda.time.DateTime.m(r1, r3)
            r1.g(r2)
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.util.Date r1 = r1.getTime()
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.lang.String r5 = "yyyy-MM-dd"
            r3.<init>(r5, r4)
            java.lang.String r1 = r3.format(r1)
            java.lang.String r3 = r36.getWaktuScan()
            Q8.a r4 = org.joda.time.format.a.a(r2)
            org.joda.time.DateTime r3 = org.joda.time.DateTime.m(r3, r4)
            java.lang.String r3 = r3.g(r5)
            org.joda.time.DateTime r4 = new org.joda.time.DateTime
            java.lang.String r5 = r36.getWaktuScan()
            M5.b r6 = r35.u()
            id.masook.masookpersonal.data.remote.models.User r6 = r6.i()
            if (r6 == 0) goto L_0x0055
            id.masook.masookpersonal.data.remote.models.Konfigurasi r6 = r6.getKonfigurasi()
            if (r6 == 0) goto L_0x0055
            java.lang.String r6 = r6.getTimezone()
            goto L_0x0056
        L_0x0055:
            r6 = 0
        L_0x0056:
            java.util.Date r5 = W6.e.d(r5, r6)
            r4.<init>((java.lang.Object) r5)
            java.lang.String r2 = r4.g(r2)
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.k.e(r2, r4)
            java.lang.String r2 = W6.e.i(r2)
            java.lang.String r4 = ":00"
            java.lang.String r2 = r2.concat(r4)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 == 0) goto L_0x06ad
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x007d
            java.lang.String r3 = r1.f3755o
            goto L_0x007e
        L_0x007d:
            r3 = 0
        L_0x007e:
            java.lang.String r4 = "00:00:00"
            java.lang.String r5 = "Terlambat"
            r20 = 0
            java.lang.String r6 = ""
            r22 = 0
            r15 = 1
            if (r3 == 0) goto L_0x01dc
            if (r1 == 0) goto L_0x0090
            java.lang.String r1 = r1.f3756p
            goto L_0x0091
        L_0x0090:
            r1 = 0
        L_0x0091:
            if (r1 == 0) goto L_0x01dc
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x009e
            java.lang.String r3 = r3.f3755o
            goto L_0x009f
        L_0x009e:
            r3 = 0
        L_0x009f:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.g(r3)
            if (r1 == 0) goto L_0x00bf
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x00b4
            java.lang.String r3 = r3.f3756p
            goto L_0x00b5
        L_0x00b4:
            r3 = 0
        L_0x00b5:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.h(r3)
            if (r1 != 0) goto L_0x00f3
        L_0x00bf:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x00c6
            java.lang.String r1 = r1.f3756p
            goto L_0x00c7
        L_0x00c6:
            r1 = 0
        L_0x00c7:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 == 0) goto L_0x01dc
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x00e4
            long r8 = r1.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            java.lang.String r1 = r1.toString()
            goto L_0x00e5
        L_0x00e4:
            r1 = 0
        L_0x00e5:
            java.lang.Integer r3 = r36.getJadwalDetailId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 == 0) goto L_0x01dc
        L_0x00f3:
            M5.b r1 = r35.u()
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0106
            java.lang.String r3 = r3.a()
            goto L_0x0107
        L_0x0106:
            r3 = 0
        L_0x0107:
            java.lang.String r8 = "subtimeB"
            kotlin.jvm.internal.k.f(r2, r8)
            if (r3 == 0) goto L_0x012e
            int r8 = r3.length()
            if (r8 != 0) goto L_0x0115
            goto L_0x012e
        L_0x0115:
            boolean r8 = r3.equals(r4)
            if (r8 == 0) goto L_0x011c
            goto L_0x012e
        L_0x011c:
            org.joda.time.LocalTime r8 = org.joda.time.LocalTime.n(r2)
            org.joda.time.LocalTime r9 = org.joda.time.LocalTime.n(r3)
            boolean r8 = r8.h(r9)
            if (r8 == 0) goto L_0x012b
            r3 = r2
        L_0x012b:
            r26 = r3
            goto L_0x0130
        L_0x012e:
            r26 = r2
        L_0x0130:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x013f
            java.lang.String r3 = r3.b()
            goto L_0x0140
        L_0x013f:
            r3 = 0
        L_0x0140:
            java.lang.String r28 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0153
            java.lang.String r3 = r3.c()
            goto L_0x0154
        L_0x0153:
            r3 = 0
        L_0x0154:
            java.lang.String r29 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0167
            java.lang.String r3 = r3.d()
            goto L_0x0168
        L_0x0167:
            r3 = 0
        L_0x0168:
            java.lang.String r27 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r36.getLabel()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r5)
            r31 = r3 ^ 1
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0189
            boolean r3 = r3.g()
            if (r3 != r15) goto L_0x0189
            r32 = 1
            goto L_0x018b
        L_0x0189:
            r32 = 0
        L_0x018b:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x019e
            boolean r3 = r3.h()
            if (r3 != r15) goto L_0x019e
            r33 = 1
            goto L_0x01a0
        L_0x019e:
            r33 = 0
        L_0x01a0:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x01b3
            boolean r3 = r3.i()
            if (r3 != r15) goto L_0x01b3
            r34 = 1
            goto L_0x01b5
        L_0x01b3:
            r34 = 0
        L_0x01b5:
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x01c1
            java.lang.String r8 = r3.f3745d
            if (r8 != 0) goto L_0x01be
            goto L_0x01c1
        L_0x01be:
            r30 = r8
            goto L_0x01c3
        L_0x01c1:
            r30 = r6
        L_0x01c3:
            if (r3 == 0) goto L_0x01d0
            java.lang.Long r3 = r3.f3743b
            if (r3 == 0) goto L_0x01d0
            long r8 = r3.longValue()
            r24 = r8
            goto L_0x01d2
        L_0x01d0:
            r24 = r20
        L_0x01d2:
            N5.e r3 = new N5.e
            r23 = r3
            r23.<init>(r24, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r1.r(r3)
        L_0x01dc:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x01ed
            java.lang.Integer r1 = r1.f3740F
            if (r1 != 0) goto L_0x01e5
            goto L_0x01ed
        L_0x01e5:
            int r1 = r1.intValue()
            r3 = 3
            if (r1 != r3) goto L_0x01ed
            goto L_0x020f
        L_0x01ed:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x01fe
            java.lang.Integer r1 = r1.f3740F
            if (r1 != 0) goto L_0x01f6
            goto L_0x01fe
        L_0x01f6:
            int r1 = r1.intValue()
            r3 = 5
            if (r1 != r3) goto L_0x01fe
            goto L_0x020f
        L_0x01fe:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x0456
            java.lang.Integer r1 = r1.f3740F
            if (r1 != 0) goto L_0x0208
            goto L_0x0456
        L_0x0208:
            int r1 = r1.intValue()
            r3 = 4
            if (r1 != r3) goto L_0x0456
        L_0x020f:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x0216
            java.lang.String r3 = r1.f3759s
            goto L_0x0217
        L_0x0216:
            r3 = 0
        L_0x0217:
            if (r3 == 0) goto L_0x0334
            if (r1 == 0) goto L_0x021e
            java.lang.String r1 = r1.f3761u
            goto L_0x021f
        L_0x021e:
            r1 = 0
        L_0x021f:
            if (r1 == 0) goto L_0x0334
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x022c
            java.lang.String r3 = r3.f3759s
            goto L_0x022d
        L_0x022c:
            r3 = 0
        L_0x022d:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.g(r3)
            if (r1 == 0) goto L_0x024d
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0242
            java.lang.String r3 = r3.f3761u
            goto L_0x0243
        L_0x0242:
            r3 = 0
        L_0x0243:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.h(r3)
            if (r1 != 0) goto L_0x0281
        L_0x024d:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x0254
            java.lang.String r1 = r1.f3761u
            goto L_0x0255
        L_0x0254:
            r1 = 0
        L_0x0255:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 == 0) goto L_0x0334
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x026e
            long r8 = r1.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            goto L_0x026f
        L_0x026e:
            r1 = 0
        L_0x026f:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Integer r3 = r36.getJadwalDetailId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0334
        L_0x0281:
            M5.b r1 = r35.u()
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0294
            java.lang.String r3 = r3.a()
            goto L_0x0295
        L_0x0294:
            r3 = 0
        L_0x0295:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x02a8
            java.lang.String r3 = r3.c()
            goto L_0x02a9
        L_0x02a8:
            r3 = 0
        L_0x02a9:
            java.lang.String r14 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x02bc
            java.lang.String r3 = r3.d()
            goto L_0x02bd
        L_0x02bc:
            r3 = 0
        L_0x02bd:
            java.lang.String r12 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x02d4
            boolean r3 = r3.f()
            if (r3 != r15) goto L_0x02d4
            r16 = 1
            goto L_0x02d6
        L_0x02d4:
            r16 = 0
        L_0x02d6:
            java.lang.String r3 = r36.getLabel()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r5)
            r18 = r3 ^ 1
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x02f3
            boolean r3 = r3.i()
            if (r3 != r15) goto L_0x02f3
            r19 = 1
            goto L_0x02f5
        L_0x02f3:
            r19 = 0
        L_0x02f5:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0308
            boolean r3 = r3.g()
            if (r3 != r15) goto L_0x0308
            r17 = 1
            goto L_0x030a
        L_0x0308:
            r17 = 0
        L_0x030a:
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0316
            java.lang.String r8 = r3.f3745d
            if (r8 != 0) goto L_0x0313
            goto L_0x0316
        L_0x0313:
            r23 = r8
            goto L_0x0318
        L_0x0316:
            r23 = r6
        L_0x0318:
            if (r3 == 0) goto L_0x0324
            java.lang.Long r3 = r3.f3743b
            if (r3 == 0) goto L_0x0324
            long r8 = r3.longValue()
            r9 = r8
            goto L_0x0326
        L_0x0324:
            r9 = r20
        L_0x0326:
            N5.e r3 = new N5.e
            r8 = r3
            r13 = r2
            r7 = 1
            r15 = r23
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.r(r3)
            goto L_0x0335
        L_0x0334:
            r7 = 1
        L_0x0335:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x033c
            java.lang.String r3 = r1.f3760t
            goto L_0x033d
        L_0x033c:
            r3 = 0
        L_0x033d:
            if (r3 == 0) goto L_0x0576
            if (r1 == 0) goto L_0x0344
            java.lang.String r1 = r1.f3762v
            goto L_0x0345
        L_0x0344:
            r1 = 0
        L_0x0345:
            if (r1 == 0) goto L_0x0576
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0352
            java.lang.String r3 = r3.f3760t
            goto L_0x0353
        L_0x0352:
            r3 = 0
        L_0x0353:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.g(r3)
            if (r1 == 0) goto L_0x0373
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0368
            java.lang.String r3 = r3.f3762v
            goto L_0x0369
        L_0x0368:
            r3 = 0
        L_0x0369:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.h(r3)
            if (r1 != 0) goto L_0x03a7
        L_0x0373:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x037a
            java.lang.String r1 = r1.f3762v
            goto L_0x037b
        L_0x037a:
            r1 = 0
        L_0x037b:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 == 0) goto L_0x0576
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x0398
            long r8 = r1.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            java.lang.String r1 = r1.toString()
            goto L_0x0399
        L_0x0398:
            r1 = 0
        L_0x0399:
            java.lang.Integer r3 = r36.getJadwalDetailId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 == 0) goto L_0x0576
        L_0x03a7:
            M5.b r1 = r35.u()
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x03ba
            java.lang.String r3 = r3.a()
            goto L_0x03bb
        L_0x03ba:
            r3 = 0
        L_0x03bb:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x03ce
            java.lang.String r3 = r3.b()
            goto L_0x03cf
        L_0x03ce:
            r3 = 0
        L_0x03cf:
            java.lang.String r13 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x03e2
            java.lang.String r3 = r3.d()
            goto L_0x03e3
        L_0x03e2:
            r3 = 0
        L_0x03e3:
            java.lang.String r12 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x03fa
            boolean r3 = r3.f()
            if (r3 != r7) goto L_0x03fa
            r16 = 1
            goto L_0x03fc
        L_0x03fa:
            r16 = 0
        L_0x03fc:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x040f
            boolean r3 = r3.h()
            if (r3 != r7) goto L_0x040f
            r18 = 1
            goto L_0x0411
        L_0x040f:
            r18 = 0
        L_0x0411:
            java.lang.String r3 = r36.getWaktuScan()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r5)
            r19 = r3 ^ 1
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x042e
            boolean r3 = r3.g()
            if (r3 != r7) goto L_0x042e
            r17 = 1
            goto L_0x0430
        L_0x042e:
            r17 = 0
        L_0x0430:
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x043b
            java.lang.String r5 = r3.f3745d
            if (r5 != 0) goto L_0x0439
            goto L_0x043b
        L_0x0439:
            r15 = r5
            goto L_0x043c
        L_0x043b:
            r15 = r6
        L_0x043c:
            if (r3 == 0) goto L_0x0448
            java.lang.Long r3 = r3.f3743b
            if (r3 == 0) goto L_0x0448
            long r8 = r3.longValue()
            r9 = r8
            goto L_0x044a
        L_0x0448:
            r9 = r20
        L_0x044a:
            N5.e r3 = new N5.e
            r8 = r3
            r14 = r2
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.r(r3)
            goto L_0x0576
        L_0x0456:
            r7 = 1
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x045e
            java.lang.String r3 = r1.f3748g
            goto L_0x045f
        L_0x045e:
            r3 = 0
        L_0x045f:
            if (r3 == 0) goto L_0x0576
            if (r1 == 0) goto L_0x0466
            java.lang.String r1 = r1.f3749h
            goto L_0x0467
        L_0x0466:
            r1 = 0
        L_0x0467:
            if (r1 == 0) goto L_0x0576
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0474
            java.lang.String r3 = r3.f3748g
            goto L_0x0475
        L_0x0474:
            r3 = 0
        L_0x0475:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.g(r3)
            if (r1 == 0) goto L_0x0495
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x048a
            java.lang.String r3 = r3.f3749h
            goto L_0x048b
        L_0x048a:
            r3 = 0
        L_0x048b:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.h(r3)
            if (r1 != 0) goto L_0x04c9
        L_0x0495:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x049c
            java.lang.String r1 = r1.f3749h
            goto L_0x049d
        L_0x049c:
            r1 = 0
        L_0x049d:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 == 0) goto L_0x0576
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x04b6
            long r8 = r1.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            goto L_0x04b7
        L_0x04b6:
            r1 = 0
        L_0x04b7:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Integer r3 = r36.getJadwalDetailId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0576
        L_0x04c9:
            M5.b r1 = r35.u()
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x04dc
            java.lang.String r3 = r3.a()
            goto L_0x04dd
        L_0x04dc:
            r3 = 0
        L_0x04dd:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x04f0
            java.lang.String r3 = r3.c()
            goto L_0x04f1
        L_0x04f0:
            r3 = 0
        L_0x04f1:
            java.lang.String r14 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0504
            java.lang.String r3 = r3.d()
            goto L_0x0505
        L_0x0504:
            r3 = 0
        L_0x0505:
            java.lang.String r12 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x051c
            boolean r3 = r3.f()
            if (r3 != r7) goto L_0x051c
            r16 = 1
            goto L_0x051e
        L_0x051c:
            r16 = 0
        L_0x051e:
            java.lang.String r3 = r36.getLabel()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r5)
            r18 = r3 ^ 1
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x053b
            boolean r3 = r3.i()
            if (r3 != r7) goto L_0x053b
            r19 = 1
            goto L_0x053d
        L_0x053b:
            r19 = 0
        L_0x053d:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0550
            boolean r3 = r3.g()
            if (r3 != r7) goto L_0x0550
            r17 = 1
            goto L_0x0552
        L_0x0550:
            r17 = 0
        L_0x0552:
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x055d
            java.lang.String r5 = r3.f3745d
            if (r5 != 0) goto L_0x055b
            goto L_0x055d
        L_0x055b:
            r15 = r5
            goto L_0x055e
        L_0x055d:
            r15 = r6
        L_0x055e:
            if (r3 == 0) goto L_0x056a
            java.lang.Long r3 = r3.f3743b
            if (r3 == 0) goto L_0x056a
            long r8 = r3.longValue()
            r9 = r8
            goto L_0x056c
        L_0x056a:
            r9 = r20
        L_0x056c:
            N5.e r3 = new N5.e
            r8 = r3
            r13 = r2
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.r(r3)
        L_0x0576:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x057d
            java.lang.String r3 = r1.f3757q
            goto L_0x057e
        L_0x057d:
            r3 = 0
        L_0x057e:
            if (r3 == 0) goto L_0x06ad
            if (r1 == 0) goto L_0x0585
            java.lang.String r1 = r1.f3758r
            goto L_0x0586
        L_0x0585:
            r1 = 0
        L_0x0586:
            if (r1 == 0) goto L_0x06ad
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0593
            java.lang.String r3 = r3.f3757q
            goto L_0x0594
        L_0x0593:
            r3 = 0
        L_0x0594:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.g(r3)
            if (r1 == 0) goto L_0x05b4
            org.joda.time.LocalTime r1 = org.joda.time.LocalTime.n(r2)
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x05a9
            java.lang.String r3 = r3.f3758r
            goto L_0x05aa
        L_0x05a9:
            r3 = 0
        L_0x05aa:
            org.joda.time.LocalTime r3 = org.joda.time.LocalTime.n(r3)
            boolean r1 = r1.h(r3)
            if (r1 != 0) goto L_0x05e8
        L_0x05b4:
            L5.f r1 = r0.Q
            if (r1 == 0) goto L_0x05bb
            java.lang.String r1 = r1.f3758r
            goto L_0x05bc
        L_0x05bb:
            r1 = 0
        L_0x05bc:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 == 0) goto L_0x06ad
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x05d9
            long r8 = r1.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            java.lang.String r1 = r1.toString()
            goto L_0x05da
        L_0x05d9:
            r1 = 0
        L_0x05da:
            java.lang.Integer r3 = r36.getJadwalDetailId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 == 0) goto L_0x06ad
        L_0x05e8:
            M5.b r1 = r35.u()
            N5.e r1 = r1.d()
            if (r1 == 0) goto L_0x05f7
            java.lang.String r1 = r1.d()
            goto L_0x05f8
        L_0x05f7:
            r1 = 0
        L_0x05f8:
            boolean r1 = kotlin.jvm.internal.k.a(r1, r4)
            if (r1 == 0) goto L_0x06ad
            M5.b r1 = r35.u()
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0611
            java.lang.String r3 = r3.a()
            goto L_0x0612
        L_0x0611:
            r3 = 0
        L_0x0612:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0625
            java.lang.String r3 = r3.b()
            goto L_0x0626
        L_0x0625:
            r3 = 0
        L_0x0626:
            java.lang.String r13 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0639
            java.lang.String r3 = r3.c()
            goto L_0x063a
        L_0x0639:
            r3 = 0
        L_0x063a:
            java.lang.String r14 = java.lang.String.valueOf(r3)
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0651
            boolean r3 = r3.f()
            if (r3 != r7) goto L_0x0651
            r16 = 1
            goto L_0x0653
        L_0x0651:
            r16 = 0
        L_0x0653:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x0666
            boolean r3 = r3.h()
            if (r3 != r7) goto L_0x0666
            r18 = 1
            goto L_0x0668
        L_0x0666:
            r18 = 0
        L_0x0668:
            M5.b r3 = r35.u()
            N5.e r3 = r3.d()
            if (r3 == 0) goto L_0x067b
            boolean r3 = r3.i()
            if (r3 != r7) goto L_0x067b
            r19 = 1
            goto L_0x067d
        L_0x067b:
            r19 = 0
        L_0x067d:
            java.lang.String r3 = r36.getLabel()
            java.lang.String r4 = "Pulang Cepat"
            boolean r3 = kotlin.jvm.internal.k.a(r3, r4)
            r17 = r3 ^ 1
            L5.f r3 = r0.Q
            if (r3 == 0) goto L_0x0694
            java.lang.String r4 = r3.f3745d
            if (r4 != 0) goto L_0x0692
            goto L_0x0694
        L_0x0692:
            r15 = r4
            goto L_0x0695
        L_0x0694:
            r15 = r6
        L_0x0695:
            if (r3 == 0) goto L_0x06a1
            java.lang.Long r3 = r3.f3743b
            if (r3 == 0) goto L_0x06a1
            long r3 = r3.longValue()
            r9 = r3
            goto L_0x06a3
        L_0x06a1:
            r9 = r20
        L_0x06a3:
            N5.e r3 = new N5.e
            r8 = r3
            r12 = r2
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.r(r3)
        L_0x06ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.ui.MainActivity.C(id.masook.masookpersonal.data.remote.models.HistoryPresensi):void");
    }

    public final void D() {
        User i6 = u().i();
        if (i6 == null || i6.getPresensiBiometrik()) {
            User i9 = u().i();
            if (i9 == null || !i9.is2dVerified()) {
                C0997m mVar = this.f17633C;
                if (mVar != null) {
                    ((ConstraintLayout) mVar.f16651i).setBackground(K.e.e(getApplicationContext(), R.drawable.bg_left_semicircle_gold));
                    C0997m mVar2 = this.f17633C;
                    if (mVar2 != null) {
                        ((AppCompatImageView) mVar2.f16643a).setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_crown));
                        C0997m mVar3 = this.f17633C;
                        if (mVar3 != null) {
                            mVar3.f16644b.setText(getString(R.string.status_lisensi_berbayar_premium_label));
                            return;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
            C0997m mVar4 = this.f17633C;
            if (mVar4 != null) {
                ((ConstraintLayout) mVar4.f16651i).setBackground(K.e.e(getApplicationContext(), R.drawable.bg_left_semicircle_light_blue));
                C0997m mVar5 = this.f17633C;
                if (mVar5 != null) {
                    ((AppCompatImageView) mVar5.f16643a).setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_crown));
                    C0997m mVar6 = this.f17633C;
                    if (mVar6 != null) {
                        mVar6.f16644b.setText(getString(R.string.status_lisensi_berbayar_basic_label));
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        C0997m mVar7 = this.f17633C;
        if (mVar7 != null) {
            ((ConstraintLayout) mVar7.f16651i).setBackground(K.e.e(getApplicationContext(), R.drawable.bg_left_semicircle_red));
            C0997m mVar8 = this.f17633C;
            if (mVar8 != null) {
                ((AppCompatImageView) mVar8.f16643a).setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_love));
                C0997m mVar9 = this.f17633C;
                if (mVar9 != null) {
                    mVar9.f16644b.setText(getString(R.string.status_lisensi_gratis_label));
                    return;
                }
                k.m("binding");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }

    public final void E() {
        String str;
        try {
            Toolbar toolbar = (Toolbar) findViewById(R.id.mainToolbar);
            k.f(toolbar, "<set-?>");
            this.f17643M = toolbar;
            q(toolbar);
            Toolbar toolbar2 = this.f17643M;
            if (toolbar2 != null) {
                ImageView imageView = (ImageView) toolbar2.findViewById(R.id.ivAvatarUser);
                k.f(imageView, "<set-?>");
                this.f17644N = imageView;
                t().setVisibility(0);
                m8.e eVar = F.f16199a;
                C0966w.q(C0966w.b(m8.d.f20640c), (i) null, (C0965v) null, new j6.i(this, (d) null), 3);
                t().setOnClickListener(new C1297b(this, 1));
                Toolbar toolbar3 = this.f17643M;
                if (toolbar3 != null) {
                    TextView textView = (TextView) toolbar3.findViewById(R.id.title);
                    k.f(textView, "<set-?>");
                    this.f17645O = textView;
                    User i6 = u().i();
                    if (i6 != null) {
                        str = i6.getNama();
                    } else {
                        str = null;
                    }
                    v().setText(Html.fromHtml("Halo, <b>" + str + "</b>"));
                    v().setPadding(20, 0, 0, 0);
                    Toolbar toolbar4 = this.f17643M;
                    if (toolbar4 != null) {
                        TextView textView2 = (TextView) toolbar4.findViewById(R.id.titleDesc);
                        k.f(textView2, "<set-?>");
                        this.f17646P = textView2;
                        w().setVisibility(0);
                        w().setText(getString(R.string.title_toolbar_desc));
                        w().setPadding(20, 0, 0, 0);
                        return;
                    }
                    k.m("toolbar");
                    throw null;
                }
                k.m("toolbar");
                throw null;
            }
            k.m("toolbar");
            throw null;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void F() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z9;
        int i6;
        String str8;
        String str9;
        C0997m mVar = this.f17633C;
        if (mVar != null) {
            boolean z10 = false;
            View childAt = ((NavigationView) mVar.f16654m).f14098i.f24483b.getChildAt(0);
            TextView textView = (TextView) childAt.findViewById(R.id.tv_name_user_drawer);
            User i9 = u().i();
            if (i9 != null) {
                str = i9.getNama();
            } else {
                str = null;
            }
            textView.setText(str);
            User i10 = u().i();
            if (i10 != null) {
                str2 = i10.getEmail();
            } else {
                str2 = null;
            }
            if (str2 == null || l.N(str2)) {
                ((TextView) childAt.findViewById(R.id.tv_email_user_drawer)).setVisibility(8);
            } else {
                TextView textView2 = (TextView) childAt.findViewById(R.id.tv_email_user_drawer);
                User i11 = u().i();
                if (i11 != null) {
                    str9 = i11.getEmail();
                } else {
                    str9 = null;
                }
                textView2.setText(str9);
                ((TextView) childAt.findViewById(R.id.tv_email_user_drawer)).setVisibility(0);
            }
            User i12 = u().i();
            if (i12 != null) {
                str3 = i12.getNoHp();
            } else {
                str3 = null;
            }
            if (str3 == null || l.N(str3)) {
                ((TextView) childAt.findViewById(R.id.tv_nohp_user_drawer)).setVisibility(8);
            } else {
                TextView textView3 = (TextView) childAt.findViewById(R.id.tv_nohp_user_drawer);
                User i13 = u().i();
                if (i13 != null) {
                    str8 = i13.getNoHp();
                } else {
                    str8 = null;
                }
                textView3.setText(str8);
                ((TextView) childAt.findViewById(R.id.tv_nohp_user_drawer)).setVisibility(0);
            }
            User i14 = u().i();
            if (i14 != null) {
                str4 = i14.getGender();
            } else {
                str4 = null;
            }
            if (k.a(str4, "L")) {
                str5 = "Laki-laki";
            } else {
                str5 = "Perempuan";
            }
            ((TextView) childAt.findViewById(R.id.tv_gender_user_drawer)).setText(str5);
            User i15 = u().i();
            if (i15 != null) {
                str6 = i15.getGender();
            } else {
                str6 = null;
            }
            if (k.a(str6, "L")) {
                ((TextView) childAt.findViewById(R.id.tv_gender_user_drawer)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_male, 0, 0, 0);
            } else {
                ((TextView) childAt.findViewById(R.id.tv_gender_user_drawer)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_female, 0, 0, 0);
            }
            m8.e eVar = F.f16199a;
            C0966w.q(C0966w.b(m8.d.f20640c), (i) null, (C0965v) null, new j6.g(this, childAt, (d) null), 3);
            C0997m mVar2 = this.f17633C;
            if (mVar2 != null) {
                ((Button) mVar2.f16650h).setOnClickListener(new C1297b(this, 3));
                C0997m mVar3 = this.f17633C;
                if (mVar3 != null) {
                    Menu menu = ((NavigationView) mVar3.f16654m).getMenu();
                    k.e(menu, "getMenu(...)");
                    MenuItem findItem = menu.findItem(R.id.switch_organisasi);
                    k.e(findItem, "findItem(...)");
                    Organisasi h5 = u().h();
                    if (h5 != null) {
                        str7 = h5.getOrganisasiNama();
                    } else {
                        str7 = null;
                    }
                    findItem.setTitle(str7);
                    C0997m mVar4 = this.f17633C;
                    if (mVar4 != null) {
                        ((NavigationView) mVar4.f16654m).setNavigationItemSelectedListener(new C1299d(this));
                        Toolbar toolbar = (Toolbar) findViewById(R.id.mainToolbar);
                        C0997m mVar5 = this.f17633C;
                        if (mVar5 != null) {
                            k.d(toolbar, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
                            C1074a aVar = new C1074a(this, (DrawerLayout) mVar5.f16646d, toolbar);
                            boolean z11 = aVar.f17278e;
                            V v9 = aVar.f17274a;
                            if (z11) {
                                Drawable drawable = aVar.f17277d;
                                if (!aVar.f17281h && !v9.V()) {
                                    aVar.f17281h = true;
                                }
                                v9.b0(drawable, 0);
                                aVar.f17278e = false;
                            }
                            C0997m mVar6 = this.f17633C;
                            if (mVar6 != null) {
                                ((DrawerLayout) mVar6.f16646d).a(aVar);
                                DrawerLayout drawerLayout = aVar.f17275b;
                                View e9 = drawerLayout.e(8388611);
                                if (e9 != null) {
                                    z9 = DrawerLayout.n(e9);
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    aVar.d(1.0f);
                                } else {
                                    aVar.d(0.0f);
                                }
                                if (aVar.f17278e) {
                                    View e10 = drawerLayout.e(8388611);
                                    if (e10 != null) {
                                        z10 = DrawerLayout.n(e10);
                                    }
                                    if (z10) {
                                        i6 = aVar.f17280g;
                                    } else {
                                        i6 = aVar.f17279f;
                                    }
                                    C1318g gVar = aVar.f17276c;
                                    if (!aVar.f17281h && !v9.V()) {
                                        aVar.f17281h = true;
                                    }
                                    v9.b0(gVar, i6);
                                    return;
                                }
                                return;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }

    public final void G() {
        try {
            User i6 = u().i();
            j jVar = this.f17636F;
            if (i6 != null) {
                Integer userId = i6.getUserId();
                if (userId != null) {
                    ((P6.l) jVar.getValue()).e(userId.intValue());
                }
            }
            ((P6.l) jVar.getValue()).f4628g.d(this, new A6.i(new C1296a(this, 10), 17));
            ((P6.l) jVar.getValue()).f4629h.d(this, new A6.i(new C1296a(this, 11), 17));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void H() {
        try {
            this.f17639I = new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta")).g("yyyy-MM-dd");
            this.f17640J = true;
            C1465r s3 = s();
            String str = this.f17639I;
            k.e(str, "now");
            s3.getClass();
            C0966w.q(Q.g(s3), (i) null, (C0965v) null, new C1456i(s3, str, (d) null), 3);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void I() {
        Set set;
        Set set2;
        try {
            C0443l lVar = new C0443l(new LinkedHashMap());
            C0443l.f9035b.toByteArrayInternalV1(lVar);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            x xVar = x.f9058b;
            m1.f fVar = new m1.f((NetworkRequest) null);
            TimeUnit timeUnit = TimeUnit.MINUTES;
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            y yVar = new y(timeUnit, timeUnit2);
            ((q) yVar.f2246b).f20388e = lVar;
            ((LinkedHashSet) yVar.f2247c).add("uploadPeriodicMain");
            int i6 = Build.VERSION.SDK_INT;
            Set set3 = u.f2838a;
            if (i6 >= 24) {
                set = n.s0(linkedHashSet);
            } else {
                set = set3;
            }
            C0436e eVar = r6;
            m1.f fVar2 = fVar;
            C0436e eVar2 = new C0436e(fVar, xVar, false, false, false, false, -1, -1, set);
            y yVar2 = yVar;
            ((q) yVar2.f2246b).j = eVar;
            c1.F f9 = (c1.F) yVar2.b();
            y yVar3 = new y(timeUnit, timeUnit2);
            ((q) yVar3.f2246b).f20388e = lVar;
            ((LinkedHashSet) yVar3.f2247c).add("uploadAktivitasPeriodicMain");
            if (i6 >= 24) {
                set2 = n.s0(linkedHashSet);
            } else {
                set2 = set3;
            }
            y yVar4 = yVar3;
            ((q) yVar4.f2246b).j = new C0436e(fVar2, xVar, false, false, false, false, -1, -1, set2);
            Context applicationContext = getApplicationContext();
            k.e(applicationContext, "getApplicationContext(...)");
            r.F(applicationContext).D("postAbsen", f9);
            Context applicationContext2 = getApplicationContext();
            k.e(applicationContext2, "getApplicationContext(...)");
            r.F(applicationContext2).G("uploadPeriodicMain").d(this, new A6.i(new S6.e(17), 17));
            Context applicationContext3 = getApplicationContext();
            k.e(applicationContext3, "getApplicationContext(...)");
            r.F(applicationContext3).D("postAktivitas", (c1.F) yVar4.b());
            Context applicationContext4 = getApplicationContext();
            k.e(applicationContext4, "getApplicationContext(...)");
            r.F(applicationContext4).G("uploadAktivitasPeriodicMain").d(this, new A6.i(new S6.e(18), 17));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onAktivitasEvent(c cVar) {
        String str;
        k.f(cVar, "event");
        SharedPreferences.Editor edit = u().f4130c.edit();
        S4.n nVar = new S4.n();
        DataItemRiwayatPresensiByDate dataItemRiwayatPresensiByDate = cVar.f2709a;
        edit.putString("AktivitasPresnsi", nVar.f(dataItemRiwayatPresensiByDate));
        edit.apply();
        if (dataItemRiwayatPresensiByDate != null) {
            str = dataItemRiwayatPresensiByDate.getTanggal();
        } else {
            str = null;
        }
        String valueOf = String.valueOf(str);
        I6.i iVar = new I6.i();
        Bundle bundle = new Bundle();
        bundle.putString("tglAktivitas", valueOf);
        iVar.V(bundle);
        iVar.f0(n(), I6.i.class.getSimpleName());
    }

    public final void onBackPressed() {
        boolean z9;
        C0997m mVar = this.f17633C;
        if (mVar != null) {
            View e9 = ((DrawerLayout) mVar.f16646d).e(8388611);
            if (e9 != null) {
                z9 = DrawerLayout.n(e9);
            } else {
                z9 = false;
            }
            if (z9) {
                C0997m mVar2 = this.f17633C;
                if (mVar2 != null) {
                    ((DrawerLayout) mVar2.f16646d).d(false);
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                int i6 = this.f17642L;
                if (i6 != 0) {
                    C0997m mVar3 = this.f17633C;
                    if (mVar3 != null) {
                        ((BottomNavigationView) mVar3.f16649g).setSelectedItemId(R.id.menuHome);
                        A(new C1454g());
                        return;
                    }
                    k.m("binding");
                    throw null;
                } else if (i6 == 0) {
                    String string = getString(R.string.quitAppConfirmationText);
                    k.e(string, "getString(...)");
                    C1296a aVar = new C1296a(this, 12);
                    k.f(this, "<this>");
                    B5.c cVar = new B5.c(this);
                    cVar.f415a.setMessage(string);
                    aVar.invoke(cVar);
                    AlertDialog e10 = cVar.e();
                    Button button = e10.getButton(-2);
                    if (button != null) {
                        button.setTextColor(K.e.c(getApplicationContext(), R.color.colorPrimary));
                    }
                    Button button2 = e10.getButton(-1);
                    if (button2 != null) {
                        button2.setTextColor(K.e.c(getApplicationContext(), R.color.colorBlack));
                    }
                } else {
                    super.onBackPressed();
                }
            }
        } else {
            k.m("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                u().a();
                this.f17633C = C0997m.a(getLayoutInflater());
                Intent intent = getIntent();
                if (intent == null || !intent.hasExtra("locationMocked")) {
                    O3.e c9 = a.c(getApplicationContext());
                    this.f17648S = c9;
                    if (c9 != null) {
                        C0939p a3 = c9.a();
                        k.e(a3, "getAppUpdateInfo(...)");
                        a3.d(C0934k.f16152a, new C0.a(new C1296a(this, 0), 28));
                        z();
                        return;
                    }
                    k.m("appUpdateManager");
                    throw null;
                }
                new l6.j().f0(n(), l6.j.class.getSimpleName());
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        try {
            L8.d.b().k(this);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        if (aVar != null) {
            try {
                this.f17638H = aVar.f6559a;
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public final void onPause() {
        super.onPause();
        stopService(new Intent(getApplicationContext(), ConnectionService.class));
    }

    @L8.j
    public final void onRedirectToHistory(C1445A a3) {
        k.f(a3, "event");
        throw null;
    }

    public final void onResume() {
        super.onResume();
        int i6 = Settings.Global.getInt(getContentResolver(), "auto_time", 0);
        int i9 = Settings.Global.getInt(getContentResolver(), "auto_time_zone", 0);
        if (i6 == 0 || i9 == 0) {
            B5.c cVar = new B5.c(this);
            AlertDialog.Builder builder = cVar.f415a;
            builder.setTitle("Peringatan!!!");
            builder.setMessage("Harap mengaktifkan pengaturan waktu dan zona waktu otomatis dari jaringan sebelum menggunakan aplikasi");
            cVar.c("Atur Sekarang", new C1296a(this, 13));
            builder.setOnCancelListener(new B5.b(new C1296a(this, 14)));
            cVar.e();
        }
        try {
            startService(new Intent(this, ConnectionService.class));
            O3.e eVar = this.f17648S;
            if (eVar != null) {
                C0939p a3 = eVar.a();
                C0.a aVar = new C0.a(new C1296a(this, 16), 29);
                a3.getClass();
                a3.d(C0934k.f16152a, aVar);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onStart() {
        super.onStart();
        L8.d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        L8.d.b().k(this);
    }

    @L8.j
    public final void onTambahAktivitasEvent(A a3) {
        Konfigurasi konfigurasi;
        Konfigurasi konfigurasi2;
        k.f(a3, "event");
        User i6 = u().i();
        if (i6 == null || (konfigurasi = i6.getKonfigurasi()) == null || !konfigurasi.isSequentialActivity()) {
            W6.a.s(this, A1.s("0", "0", "0", "0", (String) null));
            return;
        }
        User i9 = u().i();
        if (i9 == null || (konfigurasi2 = i9.getKonfigurasi()) == null || !konfigurasi2.isRadius()) {
            V3.b.D(this, ScanAbsenUserActivity.class, new H7.g[]{new H7.g("internetAvailability", Boolean.valueOf(this.f17638H))});
            return;
        }
        V3.b.D(this, PresensiRebuildActivity.class, new H7.g[]{new H7.g("internetAvailability", Boolean.valueOf(this.f17638H)), new H7.g("fromHistoryAktivitas", m.class.getSimpleName())});
    }

    @L8.j
    public final void onTipePresensiTerpilih(z zVar) {
        k.f(zVar, "event");
    }

    public final void r() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            return;
        }
        if (K.e.a(getApplicationContext(), "android.permission.CAMERA") != 0 || K.e.a(getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || K.e.a(getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") != 0 || K.e.a(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 || K.e.a(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == -1 || K.e.a(getApplicationContext(), "android.permission.POST_NOTIFICATIONS") == -1) {
            if (i6 >= 33) {
                ActivityCompat.s(this, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.USE_EXACT_ALARM", "android.permission.SCHEDULE_EXACT_ALARM", "android.permission.POST_NOTIFICATIONS"}, CloseCodes.NORMAL_CLOSURE);
            } else {
                ActivityCompat.s(this, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, CloseCodes.NORMAL_CLOSURE);
            }
        }
    }

    public final C1465r s() {
        return (C1465r) this.f17635E.getValue();
    }

    public final ImageView t() {
        ImageView imageView = this.f17644N;
        if (imageView != null) {
            return imageView;
        }
        k.m("ivAvatarUser");
        throw null;
    }

    public final b u() {
        b bVar = this.f17632B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final TextView v() {
        TextView textView = this.f17645O;
        if (textView != null) {
            return textView;
        }
        k.m("title");
        throw null;
    }

    public final TextView w() {
        TextView textView = this.f17646P;
        if (textView != null) {
            return textView;
        }
        k.m("titleDesc");
        throw null;
    }

    public final void x() {
        Dialog dialog = new Dialog(this);
        this.f17641K = dialog;
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f17641K;
        if (dialog2 != null) {
            dialog2.setCancelable(true);
            Dialog dialog3 = this.f17641K;
            if (dialog3 != null) {
                dialog3.setContentView(R.layout.dialog_gps_off);
                Dialog dialog4 = this.f17641K;
                if (dialog4 != null) {
                    Window window = dialog4.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        return;
                    }
                    return;
                }
                k.m("dialogGps");
                throw null;
            }
            k.m("dialogGps");
            throw null;
        }
        k.m("dialogGps");
        throw null;
    }

    public final void y() {
        s().f20935p.d(this, new A6.i(new C1296a(this, 3), 17));
        s().j.d(this, new A6.i(new C1296a(this, 4), 17));
        s().f20934o.d(this, new A6.i(new C1296a(this, 5), 17));
        s().f20930k.d(this, new A6.i(new C1296a(this, 6), 17));
        s().f20931l.d(this, new A6.i(new C1296a(this, 7), 17));
        s().f20933n.d(this, new A6.i(new C1296a(this, 8), 17));
        ((I6.y) this.f17637G.getValue()).f2792h.d(this, new A6.i(new C1296a(this, 9), 17));
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0337 A[Catch:{ Exception -> 0x00c6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x033c A[Catch:{ Exception -> 0x00c6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x02de A[Catch:{ Exception -> 0x00c6 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z() {
        /*
            r13 = this;
            r0 = 2
            r1 = 17
            r2 = 1
            java.lang.String r3 = "getApplicationContext(...)"
            java.lang.String r4 = "Approv"
            java.lang.String r5 = "CutiID"
            android.content.Intent r6 = r13.getIntent()
            java.lang.String r7 = "from_simpatika"
            boolean r6 = r6.hasExtra(r7)
            r7 = 0
            java.lang.String r8 = "binding"
            r9 = 0
            if (r6 == 0) goto L_0x0080
            M5.b r1 = r13.u()
            boolean r1 = r1.l()
            java.lang.String r3 = "extra_ptk_id"
            if (r1 == 0) goto L_0x0073
            M5.b r1 = r13.u()
            id.masook.masookpersonal.data.remote.models.User r1 = r1.i()
            if (r1 == 0) goto L_0x0035
            java.lang.String r1 = r1.getDataId()
            goto L_0x0036
        L_0x0035:
            r1 = r9
        L_0x0036:
            android.content.Intent r4 = r13.getIntent()
            java.lang.String r4 = r4.getStringExtra(r3)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r4)
            if (r1 == 0) goto L_0x005f
            H7.g[] r1 = new H7.g[r7]
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity> r3 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.class
            android.content.Intent r1 = V3.b.f(r13, r3, r1)
            r3 = 32768(0x8000, float:4.5918E-41)
            r1.addFlags(r3)
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r3)
            r13.startActivity(r1)
            r13.finish()
            goto L_0x0367
        L_0x005f:
            M5.b r1 = r13.u()
            r1.m()
            android.content.Intent r1 = r13.getIntent()
            java.lang.String r1 = r1.getStringExtra(r3)
            r13.B(r1)
            goto L_0x0367
        L_0x0073:
            android.content.Intent r1 = r13.getIntent()
            java.lang.String r1 = r1.getStringExtra(r3)
            r13.B(r1)
            goto L_0x0367
        L_0x0080:
            android.content.Intent r6 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r10 = "click_action"
            java.lang.String r6 = r6.getStringExtra(r10)     // Catch:{ Exception -> 0x00c6 }
            android.content.Intent r10 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r10 = r10.getStringExtra(r5)     // Catch:{ Exception -> 0x00c6 }
            android.content.Intent r11 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r11 = r11.getStringExtra(r4)     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r12 = "OPEN_DETAIL_CUTI"
            boolean r6 = kotlin.jvm.internal.k.a(r6, r12)     // Catch:{ Exception -> 0x00c6 }
            if (r6 == 0) goto L_0x00c9
            y1.e r6 = U8.a.f5785a     // Catch:{ Exception -> 0x00c6 }
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x00c6 }
            r6.getClass()     // Catch:{ Exception -> 0x00c6 }
            y1.C1868e.j(r12)     // Catch:{ Exception -> 0x00c6 }
            H7.g r6 = new H7.g     // Catch:{ Exception -> 0x00c6 }
            r6.<init>(r5, r10)     // Catch:{ Exception -> 0x00c6 }
            H7.g r5 = new H7.g     // Catch:{ Exception -> 0x00c6 }
            r5.<init>(r4, r11)     // Catch:{ Exception -> 0x00c6 }
            H7.g[] r4 = new H7.g[r0]     // Catch:{ Exception -> 0x00c6 }
            r4[r7] = r6     // Catch:{ Exception -> 0x00c6 }
            r4[r2] = r5     // Catch:{ Exception -> 0x00c6 }
            java.lang.Class<id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity> r5 = id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity.class
            android.content.Intent r4 = V3.b.f(r13, r5, r4)     // Catch:{ Exception -> 0x00c6 }
            r13.startActivity(r4)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x00c9
        L_0x00c6:
            r1 = move-exception
            goto L_0x0364
        L_0x00c9:
            M5.b r4 = r13.u()     // Catch:{ Exception -> 0x00c6 }
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x00e4
            java.lang.Integer r4 = r4.getUserId()     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x00e4
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x00c6 }
            n6.r r5 = r13.s()     // Catch:{ Exception -> 0x00c6 }
            r5.f(r4)     // Catch:{ Exception -> 0x00c6 }
        L_0x00e4:
            r13.r()     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0360
            android.view.View r4 = r4.f16645c     // Catch:{ Exception -> 0x00c6 }
            androidx.drawerlayout.widget.DrawerLayout r4 = (androidx.drawerlayout.widget.DrawerLayout) r4     // Catch:{ Exception -> 0x00c6 }
            r13.setContentView((android.view.View) r4)     // Catch:{ Exception -> 0x00c6 }
            android.content.Intent r4 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r5 = "internetAvailability"
            boolean r4 = r4.getBooleanExtra(r5, r7)     // Catch:{ Exception -> 0x00c6 }
            r13.f17638H = r4     // Catch:{ Exception -> 0x00c6 }
            android.content.Intent r4 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0114
            java.lang.String r5 = "showNotifEnroll2D"
            boolean r4 = r4.getBooleanExtra(r5, r7)     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0114
            q6.b r4 = new q6.b     // Catch:{ Exception -> 0x00c6 }
            r4.<init>()     // Catch:{ Exception -> 0x00c6 }
            W6.a.s(r13, r4)     // Catch:{ Exception -> 0x00c6 }
        L_0x0114:
            r13.x()     // Catch:{ Exception -> 0x00c6 }
            r13.y()     // Catch:{ Exception -> 0x00c6 }
            r13.E()     // Catch:{ Exception -> 0x00c6 }
            M5.b r4 = r13.u()     // Catch:{ Exception -> 0x00c6 }
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0132
            java.lang.Boolean r4 = r4.isAjuanExist()     // Catch:{ Exception -> 0x00c6 }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00c6 }
            boolean r4 = kotlin.jvm.internal.k.a(r4, r5)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x0133
        L_0x0132:
            r4 = 0
        L_0x0133:
            if (r4 == 0) goto L_0x0145
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0141
            android.view.View r4 = r4.f16648f     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = (android.widget.ImageView) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r7)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x0145
        L_0x0141:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x0145:
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x035c
            android.view.View r4 = r4.f16649g     // Catch:{ Exception -> 0x00c6 }
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = (com.google.android.material.bottomnavigation.BottomNavigationView) r4     // Catch:{ Exception -> 0x00c6 }
            j6.d r5 = r13.f17649T     // Catch:{ Exception -> 0x00c6 }
            r4.setOnNavigationItemSelectedListener(r5)     // Catch:{ Exception -> 0x00c6 }
            android.content.Intent r4 = r13.getIntent()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r5 = "openPage"
            java.lang.String r4 = r4.getStringExtra(r5)     // Catch:{ Exception -> 0x00c6 }
            r5 = 3
            if (r4 == 0) goto L_0x02c8
            int r6 = r4.hashCode()     // Catch:{ Exception -> 0x00c6 }
            r10 = -243205072(0xfffffffff180fc30, float:-1.2774066E30)
            r11 = 2131034167(0x7f050037, float:1.7678844E38)
            r12 = 8
            if (r6 == r10) goto L_0x0251
            r10 = 351883587(0x14f95143, float:2.5174627E-26)
            if (r6 == r10) goto L_0x01d0
            r10 = 688354742(0x290775b6, float:3.007812E-14)
            if (r6 == r10) goto L_0x0179
            goto L_0x02c8
        L_0x0179:
            java.lang.String r6 = "CutiPage"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x00c6 }
            if (r4 != 0) goto L_0x0183
            goto L_0x02c8
        L_0x0183:
            r13.f17642L = r2     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = r13.t()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131820786(0x7f1100f2, float:1.9274297E38)
            java.lang.String r6 = r13.getString(r6)     // Catch:{ Exception -> 0x00c6 }
            r4.setText(r6)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x01cc
            java.lang.Object r4 = r4.f16653l     // Catch:{ Exception -> 0x00c6 }
            y1.e r4 = (y1.C1868e) r4     // Catch:{ Exception -> 0x00c6 }
            java.lang.Object r4 = r4.f24377b     // Catch:{ Exception -> 0x00c6 }
            androidx.appcompat.widget.Toolbar r4 = (androidx.appcompat.widget.Toolbar) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.w()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x01c8
            android.view.View r4 = r4.f16649g     // Catch:{ Exception -> 0x00c6 }
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = (com.google.android.material.bottomnavigation.BottomNavigationView) r4     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131231576(0x7f080358, float:1.8079237E38)
            r4.setSelectedItemId(r6)     // Catch:{ Exception -> 0x00c6 }
            v6.c r4 = new v6.c     // Catch:{ Exception -> 0x00c6 }
            r4.<init>()     // Catch:{ Exception -> 0x00c6 }
            r13.A(r4)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x02d0
        L_0x01c8:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x01cc:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x01d0:
            java.lang.String r6 = "historyPage"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x00c6 }
            if (r4 != 0) goto L_0x01da
            goto L_0x02c8
        L_0x01da:
            r4 = 4
            r13.f17642L = r4     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = r13.t()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x024d
            android.view.View r4 = r4.f16647e     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = (android.widget.ImageView) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0249
            java.lang.Object r4 = r4.f16653l     // Catch:{ Exception -> 0x00c6 }
            y1.e r4 = (y1.C1868e) r4     // Catch:{ Exception -> 0x00c6 }
            java.lang.Object r4 = r4.f24377b     // Catch:{ Exception -> 0x00c6 }
            androidx.appcompat.widget.Toolbar r4 = (androidx.appcompat.widget.Toolbar) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.w()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131821045(0x7f1101f5, float:1.9274822E38)
            java.lang.String r6 = r13.getString(r6)     // Catch:{ Exception -> 0x00c6 }
            r4.setText(r6)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r6 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            android.content.Context r6 = r6.getContext()     // Catch:{ Exception -> 0x00c6 }
            int r6 = K.e.c(r6, r11)     // Catch:{ Exception -> 0x00c6 }
            r4.setTextColor(r6)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.w()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x0245
            android.view.View r4 = r4.f16649g     // Catch:{ Exception -> 0x00c6 }
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = (com.google.android.material.bottomnavigation.BottomNavigationView) r4     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131231577(0x7f080359, float:1.8079239E38)
            r4.setSelectedItemId(r6)     // Catch:{ Exception -> 0x00c6 }
            I6.k r4 = new I6.k     // Catch:{ Exception -> 0x00c6 }
            r4.<init>()     // Catch:{ Exception -> 0x00c6 }
            r13.A(r4)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x02d0
        L_0x0245:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x0249:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x024d:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x0251:
            java.lang.String r6 = "uploadPage"
            boolean r4 = r4.equals(r6)     // Catch:{ Exception -> 0x00c6 }
            if (r4 != 0) goto L_0x025a
            goto L_0x02c8
        L_0x025a:
            r13.f17642L = r5     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x02c4
            android.view.View r4 = r4.f16647e     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = (android.widget.ImageView) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.ImageView r4 = r13.t()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131821046(0x7f1101f6, float:1.9274824E38)
            java.lang.String r6 = r13.getString(r6)     // Catch:{ Exception -> 0x00c6 }
            r4.setText(r6)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.w()     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x02c0
            java.lang.Object r4 = r4.f16653l     // Catch:{ Exception -> 0x00c6 }
            y1.e r4 = (y1.C1868e) r4     // Catch:{ Exception -> 0x00c6 }
            java.lang.Object r4 = r4.f24377b     // Catch:{ Exception -> 0x00c6 }
            androidx.appcompat.widget.Toolbar r4 = (androidx.appcompat.widget.Toolbar) r4     // Catch:{ Exception -> 0x00c6 }
            r4.setVisibility(r12)     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r4 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            android.widget.TextView r6 = r13.v()     // Catch:{ Exception -> 0x00c6 }
            android.content.Context r6 = r6.getContext()     // Catch:{ Exception -> 0x00c6 }
            int r6 = K.e.c(r6, r11)     // Catch:{ Exception -> 0x00c6 }
            r4.setTextColor(r6)     // Catch:{ Exception -> 0x00c6 }
            g6.m r4 = r13.f17633C     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x02bc
            android.view.View r4 = r4.f16649g     // Catch:{ Exception -> 0x00c6 }
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = (com.google.android.material.bottomnavigation.BottomNavigationView) r4     // Catch:{ Exception -> 0x00c6 }
            r6 = 2131231579(0x7f08035b, float:1.8079243E38)
            r4.setSelectedItemId(r6)     // Catch:{ Exception -> 0x00c6 }
            U6.g r4 = new U6.g     // Catch:{ Exception -> 0x00c6 }
            r4.<init>()     // Catch:{ Exception -> 0x00c6 }
            r13.A(r4)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x02d0
        L_0x02bc:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x02c0:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x02c4:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x02c8:
            n6.g r4 = new n6.g     // Catch:{ Exception -> 0x00c6 }
            r4.<init>()     // Catch:{ Exception -> 0x00c6 }
            r13.A(r4)     // Catch:{ Exception -> 0x00c6 }
        L_0x02d0:
            M5.b r4 = r13.u()     // Catch:{ Exception -> 0x00c6 }
            java.lang.String r6 = "keystoreStatus"
            android.content.SharedPreferences r4 = r4.f4130c     // Catch:{ Exception -> 0x00c6 }
            boolean r4 = r4.getBoolean(r6, r7)     // Catch:{ Exception -> 0x00c6 }
            if (r4 != 0) goto L_0x02e1
            r13.I()     // Catch:{ Exception -> 0x00c6 }
        L_0x02e1:
            r13.F()     // Catch:{ Exception -> 0x00c6 }
            n6.r r4 = r13.s()     // Catch:{ Exception -> 0x00c6 }
            r4.getClass()     // Catch:{ Exception -> 0x00c6 }
            x0.a r6 = androidx.lifecycle.Q.g(r4)     // Catch:{ Exception -> 0x00c6 }
            n6.l r10 = new n6.l     // Catch:{ Exception -> 0x00c6 }
            r10.<init>(r4, r9)     // Catch:{ Exception -> 0x00c6 }
            f8.C0966w.q(r6, r9, r9, r10, r5)     // Catch:{ Exception -> 0x00c6 }
            n6.r r4 = r13.s()     // Catch:{ Exception -> 0x00c6 }
            androidx.lifecycle.E r4 = r4.f20938s     // Catch:{ Exception -> 0x00c6 }
            j6.a r5 = new j6.a     // Catch:{ Exception -> 0x00c6 }
            r5.<init>(r13, r1)     // Catch:{ Exception -> 0x00c6 }
            A6.i r6 = new A6.i     // Catch:{ Exception -> 0x00c6 }
            r6.<init>(r5, r1)     // Catch:{ Exception -> 0x00c6 }
            r4.d(r13, r6)     // Catch:{ Exception -> 0x00c6 }
            android.content.Context r4 = r13.getApplicationContext()     // Catch:{ Exception -> 0x00c6 }
            kotlin.jvm.internal.k.e(r4, r3)     // Catch:{ Exception -> 0x00c6 }
            com.facetec.sdk.FaceTecCustomization r4 = d7.i.a(r4)     // Catch:{ Exception -> 0x00c6 }
            com.facetec.sdk.FaceTecSDK.setCustomization(r4)     // Catch:{ Exception -> 0x00c6 }
            android.content.Context r4 = r13.getApplicationContext()     // Catch:{ Exception -> 0x00c6 }
            kotlin.jvm.internal.k.e(r4, r3)     // Catch:{ Exception -> 0x00c6 }
            com.facetec.sdk.FaceTecCustomization r3 = d7.i.b(r4)     // Catch:{ Exception -> 0x00c6 }
            com.facetec.sdk.FaceTecSDK.setLowLightCustomization(r3)     // Catch:{ Exception -> 0x00c6 }
            r13.G()     // Catch:{ Exception -> 0x00c6 }
            n6.r r3 = r13.s()     // Catch:{ Exception -> 0x00c6 }
            M5.b r4 = r13.u()     // Catch:{ Exception -> 0x00c6 }
            id.masook.masookpersonal.data.remote.models.Organisasi r4 = r4.h()     // Catch:{ Exception -> 0x00c6 }
            if (r4 == 0) goto L_0x033c
            java.lang.String r4 = r4.getOrganisasiKode()     // Catch:{ Exception -> 0x00c6 }
            goto L_0x033d
        L_0x033c:
            r4 = r9
        L_0x033d:
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x00c6 }
            r3.g(r4)     // Catch:{ Exception -> 0x00c6 }
            H7.j r3 = r13.f17637G     // Catch:{ Exception -> 0x00c6 }
            java.lang.Object r3 = r3.getValue()     // Catch:{ Exception -> 0x00c6 }
            I6.y r3 = (I6.y) r3     // Catch:{ Exception -> 0x00c6 }
            androidx.lifecycle.F r3 = r3.f2788d     // Catch:{ Exception -> 0x00c6 }
            j6.a r4 = new j6.a     // Catch:{ Exception -> 0x00c6 }
            r4.<init>(r13, r2)     // Catch:{ Exception -> 0x00c6 }
            A6.i r5 = new A6.i     // Catch:{ Exception -> 0x00c6 }
            r5.<init>(r4, r1)     // Catch:{ Exception -> 0x00c6 }
            r3.d(r13, r5)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x0367
        L_0x035c:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x0360:
            kotlin.jvm.internal.k.m(r8)     // Catch:{ Exception -> 0x00c6 }
            throw r9     // Catch:{ Exception -> 0x00c6 }
        L_0x0364:
            r1.printStackTrace()
        L_0x0367:
            g6.m r1 = r13.f17633C
            if (r1 == 0) goto L_0x03a1
            j6.b r3 = new j6.b
            r3.<init>(r13, r0)
            android.view.View r0 = r1.j
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r0
            r0.setOnClickListener(r3)
            g.a r0 = new g.a
            r0.<init>(r2)
            X0.l r1 = new X0.l
            r2 = 25
            r1.<init>(r2)
            f.g r0 = r13.m(r0, r1)
            r13.f17647R = r0
            g6.m r0 = r13.f17633C
            if (r0 == 0) goto L_0x039d
            j6.b r1 = new j6.b
            r1.<init>(r13, r7)
            android.view.View r0 = r0.f16651i
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setOnClickListener(r1)
            r13.D()
            return
        L_0x039d:
            kotlin.jvm.internal.k.m(r8)
            throw r9
        L_0x03a1:
            kotlin.jvm.internal.k.m(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.ui.MainActivity.z():void");
    }

    @L8.j
    public final void onLanjutPresensiConfirmed(v vVar) {
    }
}
