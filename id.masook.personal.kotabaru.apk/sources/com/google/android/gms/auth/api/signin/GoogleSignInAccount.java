package com.google.android.gms.auth.api.signin;

import A3.m;
import I2.D;
import J2.a;
import K5.e;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new m(1);

    /* renamed from: a  reason: collision with root package name */
    public final int f13169a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13170b;

    /* renamed from: c  reason: collision with root package name */
    public final String f13171c;

    /* renamed from: d  reason: collision with root package name */
    public final String f13172d;

    /* renamed from: e  reason: collision with root package name */
    public final String f13173e;

    /* renamed from: f  reason: collision with root package name */
    public final Uri f13174f;

    /* renamed from: g  reason: collision with root package name */
    public String f13175g;

    /* renamed from: h  reason: collision with root package name */
    public final long f13176h;

    /* renamed from: i  reason: collision with root package name */
    public final String f13177i;
    public final ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public final String f13178k;

    /* renamed from: l  reason: collision with root package name */
    public final String f13179l;

    /* renamed from: m  reason: collision with root package name */
    public final HashSet f13180m = new HashSet();

    public GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j5, String str6, ArrayList arrayList, String str7, String str8) {
        this.f13169a = i6;
        this.f13170b = str;
        this.f13171c = str2;
        this.f13172d = str3;
        this.f13173e = str4;
        this.f13174f = uri;
        this.f13175g = str5;
        this.f13176h = j5;
        this.f13177i = str6;
        this.j = arrayList;
        this.f13178k = str7;
        this.f13179l = str8;
    }

    public static GoogleSignInAccount a(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(1, jSONArray.getString(i6)));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        String string = jSONObject.getString("obfuscatedIdentifier");
        D.d(string);
        GoogleSignInAccount googleSignInAccount = r3;
        GoogleSignInAccount googleSignInAccount2 = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, (String) null, parseLong, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        googleSignInAccount.f13175g = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (googleSignInAccount.f13177i.equals(this.f13177i)) {
            HashSet hashSet = new HashSet(googleSignInAccount.j);
            hashSet.addAll(googleSignInAccount.f13180m);
            HashSet hashSet2 = new HashSet(this.j);
            hashSet2.addAll(this.f13180m);
            if (hashSet.equals(hashSet2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        HashSet hashSet = new HashSet(this.j);
        hashSet.addAll(this.f13180m);
        return ((this.f13177i.hashCode() + 527) * 31) + hashSet.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f13169a);
        e.B(parcel, 2, this.f13170b);
        e.B(parcel, 3, this.f13171c);
        e.B(parcel, 4, this.f13172d);
        e.B(parcel, 5, this.f13173e);
        e.A(parcel, 6, this.f13174f, i6);
        e.B(parcel, 7, this.f13175g);
        e.G(parcel, 8, 8);
        parcel.writeLong(this.f13176h);
        e.B(parcel, 9, this.f13177i);
        e.D(parcel, 10, this.j);
        e.B(parcel, 11, this.f13178k);
        e.B(parcel, 12, this.f13179l);
        e.F(parcel, E9);
    }
}
