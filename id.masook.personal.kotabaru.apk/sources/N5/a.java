package N5;

import V2.m;
import V2.o;
import V2.p;
import V2.q;
import V2.y;
import Y.i;
import Y2.e;
import Y2.g;
import Y2.h;
import Y2.j;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import b3.C0344d;
import b3.C0347e;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;

public final class a implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4288a;

    public /* synthetic */ a(int i6) {
        this.f4288a = i6;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v29, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v30, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v34, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r2v14, types: [android.view.View$BaseSavedState, Y.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v29, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v31, types: [android.support.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0184  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r42) {
        /*
            r41 = this;
            r0 = r41
            r1 = r42
            int r2 = r0.f4288a
            switch(r2) {
                case 0: goto L_0x0691;
                case 1: goto L_0x066e;
                case 2: goto L_0x0656;
                case 3: goto L_0x060c;
                case 4: goto L_0x05bb;
                case 5: goto L_0x054b;
                case 6: goto L_0x04f5;
                case 7: goto L_0x0498;
                case 8: goto L_0x046f;
                case 9: goto L_0x0463;
                case 10: goto L_0x045d;
                case 11: goto L_0x040b;
                case 12: goto L_0x0339;
                case 13: goto L_0x0311;
                case 14: goto L_0x02d7;
                case 15: goto L_0x02a1;
                case 16: goto L_0x025c;
                case 17: goto L_0x0217;
                case 18: goto L_0x01a0;
                case 19: goto L_0x019a;
                case 20: goto L_0x012f;
                case 21: goto L_0x0129;
                case 22: goto L_0x011b;
                case 23: goto L_0x0115;
                case 24: goto L_0x0105;
                case 25: goto L_0x00fa;
                case 26: goto L_0x00d6;
                case 27: goto L_0x00d0;
                case 28: goto L_0x0092;
                default: goto L_0x0009;
            }
        L_0x0009:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = r3
            r9 = r8
            r10 = r9
            r14 = r10
            r15 = r14
            r18 = r15
            r21 = r18
            r11 = r4
            r16 = r11
            r19 = r16
            r13 = 0
        L_0x0020:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0088
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x0082;
                case 3: goto L_0x007c;
                case 4: goto L_0x0072;
                case 5: goto L_0x006c;
                case 6: goto L_0x0066;
                case 7: goto L_0x0060;
                case 8: goto L_0x0056;
                case 9: goto L_0x004f;
                case 10: goto L_0x0044;
                case 11: goto L_0x003d;
                case 12: goto L_0x0032;
                default: goto L_0x002e;
            }
        L_0x002e:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0020
        L_0x0032:
            android.os.Parcelable$Creator<b3.w> r4 = b3.C0397w.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            b3.w r3 = (b3.C0397w) r3
            r21 = r3
            goto L_0x0020
        L_0x003d:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r19 = r3
            goto L_0x0020
        L_0x0044:
            android.os.Parcelable$Creator<b3.w> r4 = b3.C0397w.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            b3.w r3 = (b3.C0397w) r3
            r18 = r3
            goto L_0x0020
        L_0x004f:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r16 = r3
            goto L_0x0020
        L_0x0056:
            android.os.Parcelable$Creator<b3.w> r4 = b3.C0397w.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            b3.w r3 = (b3.C0397w) r3
            r15 = r3
            goto L_0x0020
        L_0x0060:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r14 = r3
            goto L_0x0020
        L_0x0066:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r13 = r3
            goto L_0x0020
        L_0x006c:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r11 = r3
            goto L_0x0020
        L_0x0072:
            android.os.Parcelable$Creator<b3.M1> r4 = b3.M1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            b3.M1 r3 = (b3.M1) r3
            r10 = r3
            goto L_0x0020
        L_0x007c:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r9 = r3
            goto L_0x0020
        L_0x0082:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r8 = r3
            goto L_0x0020
        L_0x0088:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            b3.e r1 = new b3.e
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r21)
            return r1
        L_0x0092:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r5 = 0
            r8 = r3
            r10 = r8
            r7 = 0
        L_0x009c:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x00c6
            int r3 = r42.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x00c0
            r5 = 2
            if (r4 == r5) goto L_0x00ba
            r5 = 3
            if (r4 == r5) goto L_0x00b4
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x009c
        L_0x00b4:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r10 = r3
            goto L_0x009c
        L_0x00ba:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r7 = r3
            goto L_0x009c
        L_0x00c0:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r8 = r3
            goto L_0x009c
        L_0x00c6:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            b3.d r1 = new b3.d
            r6 = r1
            r6.<init>(r7, r8, r10)
            return r1
        L_0x00d0:
            android.support.v4.media.session.PlaybackStateCompat r2 = new android.support.v4.media.session.PlaybackStateCompat
            r2.<init>(r1)
            return r2
        L_0x00d6:
            android.support.v4.media.session.ParcelableVolumeInfo r2 = new android.support.v4.media.session.ParcelableVolumeInfo
            r2.<init>()
            int r3 = r42.readInt()
            r2.f6797a = r3
            int r3 = r42.readInt()
            r2.f6799c = r3
            int r3 = r42.readInt()
            r2.f6800d = r3
            int r3 = r42.readInt()
            r2.f6801e = r3
            int r1 = r42.readInt()
            r2.f6798b = r1
            return r2
        L_0x00fa:
            r2 = 0
            android.os.Parcelable r1 = r1.readParcelable(r2)
            android.support.v4.media.session.MediaSessionCompat$Token r3 = new android.support.v4.media.session.MediaSessionCompat$Token
            r3.<init>(r1, r2)
            return r3
        L_0x0105:
            android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper r2 = new android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper
            r2.<init>()
            android.os.Parcelable$Creator r3 = android.os.ResultReceiver.CREATOR
            java.lang.Object r1 = r3.createFromParcel(r1)
            android.os.ResultReceiver r1 = (android.os.ResultReceiver) r1
            r2.f6794a = r1
            return r2
        L_0x0115:
            android.support.v4.media.session.MediaSessionCompat$QueueItem r2 = new android.support.v4.media.session.MediaSessionCompat$QueueItem
            r2.<init>(r1)
            return r2
        L_0x011b:
            android.support.v4.media.RatingCompat r2 = new android.support.v4.media.RatingCompat
            int r3 = r42.readInt()
            float r1 = r42.readFloat()
            r2.<init>(r3, r1)
            return r2
        L_0x0129:
            android.support.v4.media.MediaMetadataCompat r2 = new android.support.v4.media.MediaMetadataCompat
            r2.<init>(r1)
            return r2
        L_0x012f:
            int r2 = android.os.Build.VERSION.SDK_INT
            android.os.Parcelable$Creator r3 = android.media.MediaDescription.CREATOR
            java.lang.Object r1 = r3.createFromParcel(r1)
            if (r1 == 0) goto L_0x0198
            r4 = r1
            android.media.MediaDescription r4 = (android.media.MediaDescription) r4
            java.lang.String r6 = r4.getMediaId()
            java.lang.CharSequence r7 = r4.getTitle()
            java.lang.CharSequence r8 = r4.getSubtitle()
            java.lang.CharSequence r9 = r4.getDescription()
            android.graphics.Bitmap r10 = r4.getIconBitmap()
            android.net.Uri r11 = r4.getIconUri()
            android.os.Bundle r5 = r4.getExtras()
            java.lang.String r12 = "android.support.v4.media.description.MEDIA_URI"
            if (r5 == 0) goto L_0x0166
            android.support.v4.media.session.i.o(r5)
            android.os.Parcelable r13 = r5.getParcelable(r12)
            android.net.Uri r13 = (android.net.Uri) r13
            goto L_0x0167
        L_0x0166:
            r13 = 0
        L_0x0167:
            if (r13 == 0) goto L_0x0180
            java.lang.String r14 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r15 = r5.containsKey(r14)
            if (r15 == 0) goto L_0x017a
            int r15 = r5.size()
            r3 = 2
            if (r15 != r3) goto L_0x017a
            r12 = 0
            goto L_0x0181
        L_0x017a:
            r5.remove(r12)
            r5.remove(r14)
        L_0x0180:
            r12 = r5
        L_0x0181:
            if (r13 == 0) goto L_0x0184
            goto L_0x018f
        L_0x0184:
            r3 = 23
            if (r2 < r3) goto L_0x018e
            android.net.Uri r3 = r4.getMediaUri()
            r13 = r3
            goto L_0x018f
        L_0x018e:
            r13 = 0
        L_0x018f:
            android.support.v4.media.MediaDescriptionCompat r3 = new android.support.v4.media.MediaDescriptionCompat
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r3.f6774i = r1
            goto L_0x0199
        L_0x0198:
            r3 = 0
        L_0x0199:
            return r3
        L_0x019a:
            android.support.v4.media.MediaBrowserCompat$MediaItem r2 = new android.support.v4.media.MediaBrowserCompat$MediaItem
            r2.<init>(r1)
            return r2
        L_0x01a0:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            android.os.WorkSource r3 = new android.os.WorkSource
            r3.<init>()
            r4 = 0
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 102(0x66, float:1.43E-43)
            r18 = r3
            r19 = r4
            r10 = r6
            r14 = r10
            r12 = 0
            r13 = 102(0x66, float:1.43E-43)
            r16 = 0
            r17 = 0
        L_0x01bf:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x020d
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0207;
                case 2: goto L_0x0201;
                case 3: goto L_0x01fb;
                case 4: goto L_0x01f5;
                case 5: goto L_0x01ee;
                case 6: goto L_0x01e3;
                case 7: goto L_0x01dc;
                case 8: goto L_0x01cd;
                case 9: goto L_0x01d1;
                default: goto L_0x01cd;
            }
        L_0x01cd:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x01bf
        L_0x01d1:
            android.os.Parcelable$Creator<V2.m> r4 = V2.m.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            V2.m r3 = (V2.m) r3
            r19 = r3
            goto L_0x01bf
        L_0x01dc:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r17 = r3
            goto L_0x01bf
        L_0x01e3:
            android.os.Parcelable$Creator r4 = android.os.WorkSource.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            android.os.WorkSource r3 = (android.os.WorkSource) r3
            r18 = r3
            goto L_0x01bf
        L_0x01ee:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r16 = r3
            goto L_0x01bf
        L_0x01f5:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r14 = r3
            goto L_0x01bf
        L_0x01fb:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r13 = r3
            goto L_0x01bf
        L_0x0201:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r12 = r3
            goto L_0x01bf
        L_0x0207:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r10 = r3
            goto L_0x01bf
        L_0x020d:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            Y2.a r1 = new Y2.a
            r9 = r1
            r9.<init>(r10, r12, r13, r14, r16, r17, r18, r19)
            return r1
        L_0x0217:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = -1
            r5 = 1
            r9 = r3
            r11 = r9
            r7 = 1
            r8 = 1
        L_0x0222:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0252
            int r3 = r42.readInt()
            char r4 = (char) r3
            if (r4 == r5) goto L_0x024d
            r6 = 2
            if (r4 == r6) goto L_0x0248
            r6 = 3
            if (r4 == r6) goto L_0x0242
            r6 = 4
            if (r4 == r6) goto L_0x023c
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0222
        L_0x023c:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r11 = r3
            goto L_0x0222
        L_0x0242:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r9 = r3
            goto L_0x0222
        L_0x0248:
            int r8 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0222
        L_0x024d:
            int r7 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0222
        L_0x0252:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            Y2.j r1 = new Y2.j
            r6 = r1
            r6.<init>(r7, r8, r9, r11)
            return r1
        L_0x025c:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
        L_0x0267:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0297
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0292;
                case 2: goto L_0x028d;
                case 3: goto L_0x0288;
                case 4: goto L_0x0283;
                case 5: goto L_0x027e;
                case 6: goto L_0x0279;
                default: goto L_0x0275;
            }
        L_0x0275:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0267
        L_0x0279:
            boolean r10 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x027e:
            boolean r9 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x0283:
            boolean r8 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x0288:
            boolean r7 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x028d:
            boolean r6 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x0292:
            boolean r5 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0267
        L_0x0297:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            Y2.h r1 = new Y2.h
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r1
        L_0x02a1:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = r3
        L_0x02a7:
            int r5 = r42.dataPosition()
            if (r5 >= r2) goto L_0x02ce
            int r5 = r42.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x02c5
            r7 = 2
            if (r6 == r7) goto L_0x02bc
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r5)
            goto L_0x02a7
        L_0x02bc:
            android.os.Parcelable$Creator<Y2.h> r4 = Y2.h.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r5, r4)
            Y2.h r4 = (Y2.h) r4
            goto L_0x02a7
        L_0x02c5:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r3 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r5, r3)
            com.google.android.gms.common.api.Status r3 = (com.google.android.gms.common.api.Status) r3
            goto L_0x02a7
        L_0x02ce:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            Y2.g r1 = new Y2.g
            r1.<init>(r3, r4)
            return r1
        L_0x02d7:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = 0
        L_0x02df:
            int r6 = r42.dataPosition()
            if (r6 >= r2) goto L_0x0308
            int r6 = r42.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x0301
            r8 = 2
            if (r7 == r8) goto L_0x02fc
            r8 = 3
            if (r7 == r8) goto L_0x02f7
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r6)
            goto L_0x02df
        L_0x02f7:
            boolean r4 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r6)
            goto L_0x02df
        L_0x02fc:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r6)
            goto L_0x02df
        L_0x0301:
            android.os.Parcelable$Creator<com.google.android.gms.location.LocationRequest> r5 = com.google.android.gms.location.LocationRequest.CREATOR
            java.util.ArrayList r5 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r6, r5)
            goto L_0x02df
        L_0x0308:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            Y2.e r1 = new Y2.e
            r1.<init>(r5, r3, r4)
            return r1
        L_0x0311:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            java.util.List r3 = com.google.android.gms.location.LocationResult.f13751b
        L_0x0317:
            int r4 = r42.dataPosition()
            if (r4 >= r2) goto L_0x0330
            int r4 = r42.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x0329
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r4)
            goto L_0x0317
        L_0x0329:
            android.os.Parcelable$Creator r3 = android.location.Location.CREATOR
            java.util.ArrayList r3 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r4, r3)
            goto L_0x0317
        L_0x0330:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.location.LocationResult r1 = new com.google.android.gms.location.LocationResult
            r1.<init>(r3)
            return r1
        L_0x0339:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            android.os.WorkSource r3 = new android.os.WorkSource
            r3.<init>()
            r4 = 0
            r5 = 0
            r6 = -1
            r8 = 0
            r9 = 2147483647(0x7fffffff, float:NaN)
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r12 = 0
            r14 = 600000(0x927c0, double:2.964394E-318)
            r16 = 3600000(0x36ee80, double:1.7786363E-317)
            r18 = 102(0x66, float:1.43E-43)
            r39 = r3
            r40 = r4
            r34 = r6
            r27 = r10
            r29 = r27
            r25 = r12
            r23 = r14
            r21 = r16
            r20 = 102(0x66, float:1.43E-43)
            r31 = 2147483647(0x7fffffff, float:NaN)
            r32 = 0
            r33 = 0
            r36 = 0
            r37 = 0
            r38 = 0
        L_0x0378:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0400
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x03f8;
                case 2: goto L_0x03f1;
                case 3: goto L_0x03ea;
                case 4: goto L_0x0386;
                case 5: goto L_0x03e3;
                case 6: goto L_0x03dc;
                case 7: goto L_0x03d1;
                case 8: goto L_0x03ca;
                case 9: goto L_0x03c3;
                case 10: goto L_0x03bc;
                case 11: goto L_0x03b5;
                case 12: goto L_0x03ae;
                case 13: goto L_0x03a7;
                case 14: goto L_0x0386;
                case 15: goto L_0x03a0;
                case 16: goto L_0x0395;
                case 17: goto L_0x038a;
                default: goto L_0x0386;
            }
        L_0x0386:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0378
        L_0x038a:
            android.os.Parcelable$Creator<V2.m> r4 = V2.m.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            V2.m r3 = (V2.m) r3
            r40 = r3
            goto L_0x0378
        L_0x0395:
            android.os.Parcelable$Creator r4 = android.os.WorkSource.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            android.os.WorkSource r3 = (android.os.WorkSource) r3
            r39 = r3
            goto L_0x0378
        L_0x03a0:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r38 = r3
            goto L_0x0378
        L_0x03a7:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r37 = r3
            goto L_0x0378
        L_0x03ae:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r36 = r3
            goto L_0x0378
        L_0x03b5:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r34 = r3
            goto L_0x0378
        L_0x03bc:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r29 = r3
            goto L_0x0378
        L_0x03c3:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r33 = r3
            goto L_0x0378
        L_0x03ca:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r25 = r3
            goto L_0x0378
        L_0x03d1:
            r4 = 4
            com.google.android.gms.internal.measurement.C0540e2.K(r1, r3, r4)
            float r3 = r42.readFloat()
            r32 = r3
            goto L_0x0378
        L_0x03dc:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r31 = r3
            goto L_0x0378
        L_0x03e3:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r27 = r3
            goto L_0x0378
        L_0x03ea:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r23 = r3
            goto L_0x0378
        L_0x03f1:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r21 = r3
            goto L_0x0378
        L_0x03f8:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r20 = r3
            goto L_0x0378
        L_0x0400:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.location.LocationRequest r1 = new com.google.android.gms.location.LocationRequest
            r19 = r1
            r19.<init>(r20, r21, r23, r25, r27, r29, r31, r32, r33, r34, r36, r37, r38, r39, r40)
            return r1
        L_0x040b:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 0
            r6 = 1
            r7 = 1000(0x3e8, float:1.401E-42)
            r14 = r3
            r12 = r4
            r9 = 1000(0x3e8, float:1.401E-42)
            r10 = 1
            r11 = 1
        L_0x041b:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0453
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x044d;
                case 2: goto L_0x0447;
                case 3: goto L_0x0441;
                case 4: goto L_0x043b;
                case 5: goto L_0x0431;
                case 6: goto L_0x042d;
                default: goto L_0x0429;
            }
        L_0x0429:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x041b
        L_0x042d:
            com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x041b
        L_0x0431:
            android.os.Parcelable$Creator<Y2.j> r4 = Y2.j.CREATOR
            java.lang.Object[] r3 = com.google.android.gms.internal.measurement.C0540e2.j(r1, r3, r4)
            Y2.j[] r3 = (Y2.j[]) r3
            r14 = r3
            goto L_0x041b
        L_0x043b:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r9 = r3
            goto L_0x041b
        L_0x0441:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r12 = r3
            goto L_0x041b
        L_0x0447:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r11 = r3
            goto L_0x041b
        L_0x044d:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r10 = r3
            goto L_0x041b
        L_0x0453:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.location.LocationAvailability r1 = new com.google.android.gms.location.LocationAvailability
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r14)
            return r1
        L_0x045d:
            androidx.versionedparcelable.ParcelImpl r2 = new androidx.versionedparcelable.ParcelImpl
            r2.<init>(r1)
            return r2
        L_0x0463:
            Y.i r2 = new Y.i
            r2.<init>(r1)
            int r1 = r42.readInt()
            r2.f6429a = r1
            return r2
        L_0x046f:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
        L_0x0474:
            int r4 = r42.dataPosition()
            if (r4 >= r2) goto L_0x048f
            int r4 = r42.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x0486
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r4)
            goto L_0x0474
        L_0x0486:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r3 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r4, r3)
            com.google.android.gms.common.api.Status r3 = (com.google.android.gms.common.api.Status) r3
            goto L_0x0474
        L_0x048f:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            V2.y r1 = new V2.y
            r1.<init>(r3)
            return r1
        L_0x0498:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 0
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r6 = 0
        L_0x04a4:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x04eb
            int r3 = r42.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x04e6
            r5 = 3
            if (r4 == r5) goto L_0x04e1
            r5 = 4
            if (r4 == r5) goto L_0x04dc
            r5 = 6
            if (r4 == r5) goto L_0x04d7
            r5 = 7
            if (r4 == r5) goto L_0x04cd
            r5 = 8
            if (r4 == r5) goto L_0x04c6
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x04a4
        L_0x04c6:
            android.os.Parcelable$Creator<F2.d> r4 = F2.d.CREATOR
            java.util.ArrayList r10 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r3, r4)
            goto L_0x04a4
        L_0x04cd:
            android.os.Parcelable$Creator<V2.m> r4 = V2.m.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r11 = r3
            V2.m r11 = (V2.m) r11
            goto L_0x04a4
        L_0x04d7:
            java.lang.String r9 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x04a4
        L_0x04dc:
            java.lang.String r8 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x04a4
        L_0x04e1:
            java.lang.String r7 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x04a4
        L_0x04e6:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x04a4
        L_0x04eb:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            V2.m r1 = new V2.m
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r1
        L_0x04f5:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 1
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r6 = 1
        L_0x0502:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0541
            int r3 = r42.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x053c;
                case 2: goto L_0x0532;
                case 3: goto L_0x052d;
                case 4: goto L_0x0523;
                case 5: goto L_0x051e;
                case 6: goto L_0x0519;
                case 7: goto L_0x0510;
                case 8: goto L_0x0514;
                default: goto L_0x0510;
            }
        L_0x0510:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0502
        L_0x0514:
            java.lang.String r12 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x0502
        L_0x0519:
            android.os.IBinder r11 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x0502
        L_0x051e:
            android.os.IBinder r9 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x0502
        L_0x0523:
            android.os.Parcelable$Creator r4 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r10 = r3
            android.app.PendingIntent r10 = (android.app.PendingIntent) r10
            goto L_0x0502
        L_0x052d:
            android.os.IBinder r8 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x0502
        L_0x0532:
            android.os.Parcelable$Creator<V2.p> r4 = V2.p.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r7 = r3
            V2.p r7 = (V2.p) r7
            goto L_0x0502
        L_0x053c:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0502
        L_0x0541:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            V2.q r1 = new V2.q
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r1
        L_0x054b:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = 0
            r6 = 0
            r14 = r3
            r8 = r5
            r9 = r8
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
        L_0x055d:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x05b1
            int r3 = r42.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x05a7
            r5 = 5
            if (r4 == r5) goto L_0x059f
            r5 = 8
            if (r4 == r5) goto L_0x0599
            r5 = 9
            if (r4 == r5) goto L_0x0593
            switch(r4) {
                case 11: goto L_0x058d;
                case 12: goto L_0x0587;
                case 13: goto L_0x0583;
                case 14: goto L_0x057d;
                default: goto L_0x0579;
            }
        L_0x0579:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x055d
        L_0x057d:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r14 = r3
            goto L_0x055d
        L_0x0583:
            com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x055d
        L_0x0587:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r13 = r3
            goto L_0x055d
        L_0x058d:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r12 = r3
            goto L_0x055d
        L_0x0593:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r11 = r3
            goto L_0x055d
        L_0x0599:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            r10 = r3
            goto L_0x055d
        L_0x059f:
            android.os.Parcelable$Creator<I2.f> r4 = I2.C0074f.CREATOR
            java.util.ArrayList r3 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r3, r4)
            r9 = r3
            goto L_0x055d
        L_0x05a7:
            android.os.Parcelable$Creator<com.google.android.gms.location.LocationRequest> r4 = com.google.android.gms.location.LocationRequest.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            com.google.android.gms.location.LocationRequest r3 = (com.google.android.gms.location.LocationRequest) r3
            r8 = r3
            goto L_0x055d
        L_0x05b1:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            V2.p r1 = new V2.p
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return r1
        L_0x05bb:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r42)
            r3 = 0
            r4 = 0
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r6 = 0
        L_0x05c6:
            int r3 = r42.dataPosition()
            if (r3 >= r2) goto L_0x0602
            int r3 = r42.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x05fd
            r5 = 2
            if (r4 == r5) goto L_0x05f8
            r5 = 3
            if (r4 == r5) goto L_0x05f3
            r5 = 4
            if (r4 == r5) goto L_0x05e9
            r5 = 6
            if (r4 == r5) goto L_0x05e4
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x05c6
        L_0x05e4:
            java.lang.String r10 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x05c6
        L_0x05e9:
            android.os.Parcelable$Creator r4 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r9 = r3
            android.app.PendingIntent r9 = (android.app.PendingIntent) r9
            goto L_0x05c6
        L_0x05f3:
            android.os.IBinder r8 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x05c6
        L_0x05f8:
            android.os.IBinder r7 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x05c6
        L_0x05fd:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x05c6
        L_0x0602:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            V2.o r1 = new V2.o
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            return r1
        L_0x060c:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            N5.e r2 = new N5.e
            java.lang.String r6 = r42.readString()
            java.lang.String r7 = r42.readString()
            java.lang.String r8 = r42.readString()
            java.lang.String r9 = r42.readString()
            int r3 = r42.readInt()
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x062d
            r11 = 1
            goto L_0x062e
        L_0x062d:
            r11 = 0
        L_0x062e:
            int r3 = r42.readInt()
            if (r3 == 0) goto L_0x0636
            r12 = 1
            goto L_0x0637
        L_0x0636:
            r12 = 0
        L_0x0637:
            int r3 = r42.readInt()
            if (r3 == 0) goto L_0x063f
            r13 = 1
            goto L_0x0640
        L_0x063f:
            r13 = 0
        L_0x0640:
            int r3 = r42.readInt()
            if (r3 == 0) goto L_0x0648
            r14 = 1
            goto L_0x0649
        L_0x0648:
            r14 = 0
        L_0x0649:
            long r4 = r42.readLong()
            java.lang.String r10 = r42.readString()
            r3 = r2
            r3.<init>(r4, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r2
        L_0x0656:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            N5.d r2 = new N5.d
            java.lang.String r3 = r42.readString()
            int r1 = r42.readInt()
            if (r1 == 0) goto L_0x0669
            r1 = 1
            goto L_0x066a
        L_0x0669:
            r1 = 0
        L_0x066a:
            r2.<init>(r3, r1)
            return r2
        L_0x066e:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            N5.c r2 = new N5.c
            java.lang.Class<N5.c> r3 = N5.c.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r3 = r1.readParcelable(r3)
            L5.f r3 = (L5.f) r3
            android.os.Parcelable$Creator<N5.e> r4 = N5.e.CREATOR
            java.lang.Object r4 = r4.createFromParcel(r1)
            N5.e r4 = (N5.e) r4
            int r1 = r42.readInt()
            r2.<init>(r3, r4, r1)
            return r2
        L_0x0691:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            N5.b r2 = new N5.b
            java.lang.String r3 = r42.readString()
            java.lang.String r4 = r42.readString()
            int r1 = r42.readInt()
            if (r1 == 0) goto L_0x06a8
            r1 = 1
            goto L_0x06a9
        L_0x06a8:
            r1 = 0
        L_0x06a9:
            r2.<init>(r3, r4, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N5.a.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i6) {
        switch (this.f4288a) {
            case 0:
                return new b[i6];
            case 1:
                return new c[i6];
            case 2:
                return new d[i6];
            case 3:
                return new e[i6];
            case 4:
                return new o[i6];
            case 5:
                return new p[i6];
            case 6:
                return new q[i6];
            case 7:
                return new m[i6];
            case 8:
                return new y[i6];
            case 9:
                return new i[i6];
            case 10:
                return new ParcelImpl[i6];
            case 11:
                return new LocationAvailability[i6];
            case 12:
                return new LocationRequest[i6];
            case 13:
                return new LocationResult[i6];
            case 14:
                return new e[i6];
            case 15:
                return new g[i6];
            case 16:
                return new h[i6];
            case 17:
                return new j[i6];
            case 18:
                return new Y2.a[i6];
            case 19:
                return new MediaBrowserCompat$MediaItem[i6];
            case 20:
                return new MediaDescriptionCompat[i6];
            case 21:
                return new MediaMetadataCompat[i6];
            case 22:
                return new RatingCompat[i6];
            case 23:
                return new MediaSessionCompat$QueueItem[i6];
            case 24:
                return new MediaSessionCompat$ResultReceiverWrapper[i6];
            case 25:
                return new MediaSessionCompat$Token[i6];
            case 26:
                return new ParcelableVolumeInfo[i6];
            case 27:
                return new PlaybackStateCompat[i6];
            case 28:
                return new C0344d[i6];
            default:
                return new C0347e[i6];
        }
    }
}
