package com.microsoft.clarity.o;

import H7.g;
import I7.o;
import I7.t;
import I7.w;
import V7.l;
import android.content.Context;
import android.net.Uri;
import com.facebook.stetho.server.http.HttpHeaders;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.ingest.AssetCheck;
import com.microsoft.clarity.models.ingest.CollectRequest;
import com.microsoft.clarity.models.ingest.Envelope;
import com.microsoft.clarity.models.ingest.PayloadUploadResponse;
import com.microsoft.clarity.models.ingest.SerializedSessionPayload;
import com.microsoft.clarity.models.repositories.ImageRepositoryAsset;
import com.microsoft.clarity.models.repositories.RepositoryAsset;
import com.microsoft.clarity.models.repositories.WebRepositoryAsset;
import com.microsoft.clarity.q.i;
import d8.C0857a;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

public final class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15250a;

    /* renamed from: b  reason: collision with root package name */
    public final b0 f15251b;

    /* renamed from: c  reason: collision with root package name */
    public final F f15252c;

    public e(Context context, b0 b0Var, F f9) {
        k.f(context, "context");
        k.f(b0Var, "telemetryTracker");
        this.f15250a = context;
        this.f15251b = b0Var;
        this.f15252c = f9;
    }

    public final PayloadUploadResponse a(SessionMetadata sessionMetadata, SerializedSessionPayload serializedSessionPayload) {
        k.f(sessionMetadata, "sessionMetadata");
        k.f(serializedSessionPayload, "serializedSessionPayload");
        String uri = Uri.parse(sessionMetadata.getIngestUrl()).buildUpon().appendPath("collect").build().toString();
        k.e(uri, "parse(ingestUrl)\n       …)\n            .toString()");
        LinkedHashMap J9 = w.J(new g(HttpHeaders.CONTENT_TYPE, "application/json"));
        J9.put("Accept", "application/x-clarity-gzip");
        J9.put("Accept-Encoding", "gzip, deflate, br");
        String packageName = this.f15250a.getPackageName();
        k.e(packageName, "context.packageName");
        J9.put("ApplicationPackage", packageName);
        HttpURLConnection a3 = com.microsoft.clarity.q.k.a(uri, "POST", (Map) J9);
        try {
            byte[] bytes = new CollectRequest(new Envelope(sessionMetadata, serializedSessionPayload.getPageNum(), serializedSessionPayload.getSequence(), serializedSessionPayload.getStart(), serializedSessionPayload.getDuration()), serializedSessionPayload.getEvents(), serializedSessionPayload.getFrames()).serialize().getBytes(C0857a.f15772a);
            k.e(bytes, "this as java.lang.String).getBytes(charset)");
            k.f(a3, "urlConnection");
            long a7 = com.microsoft.clarity.q.k.a(a3, true, (l) new i(bytes));
            a3.connect();
            PayloadUploadResponse create = PayloadUploadResponse.Companion.create(a3.getResponseCode(), com.microsoft.clarity.q.k.a(a3));
            if (create.getSuccessful()) {
                a("Clarity_UploadSessionSegmentBytes", (double) a7);
                F f9 = this.f15252c;
                if (f9 != null) {
                    f9.a(a7);
                }
            }
            return create;
        } finally {
            a3.disconnect();
        }
    }

    public final boolean a(SessionMetadata sessionMetadata, RepositoryAsset repositoryAsset) {
        String str;
        String str2;
        boolean z9 = false;
        k.f(sessionMetadata, "sessionMetadata");
        k.f(repositoryAsset, "asset");
        LinkedHashMap J9 = w.J(new g(HttpHeaders.CONTENT_TYPE, "application/octet-stream"));
        if (!(repositoryAsset instanceof WebRepositoryAsset)) {
            Uri.Builder appendPath = Uri.parse(sessionMetadata.getIngestUrl()).buildUpon().appendPath(sessionMetadata.getProjectId()).appendPath("upload-asset").appendPath(repositoryAsset.getId()).appendPath(String.valueOf(repositoryAsset.getType().ordinal()));
            if (repositoryAsset instanceof ImageRepositoryAsset) {
                ImageRepositoryAsset imageRepositoryAsset = (ImageRepositoryAsset) repositoryAsset;
                appendPath.appendQueryParameter("width", Long.toString(((long) imageRepositoryAsset.getSize().m6getWidthpVg5ArA()) & 4294967295L, 10)).appendQueryParameter("height", Long.toString(((long) imageRepositoryAsset.getSize().m5getHeightpVg5ArA()) & 4294967295L, 10));
            }
            str = appendPath.build().toString();
            k.e(str, "uri\n            .build()\n            .toString()");
            J9.put("Content-Hash", repositoryAsset.getId());
            str2 = "Clarity_UploadAssetBytes";
        } else {
            str = Uri.parse(sessionMetadata.getIngestUrl()).buildUpon().appendPath(sessionMetadata.getProjectId()).appendPath("upload-web-asset").appendPath(((WebRepositoryAsset) repositoryAsset).getVersion()).build().toString();
            k.e(str, "parse(sessionMetadata.in…)\n            .toString()");
            J9.put("Content-Path", repositoryAsset.getId());
            str2 = "Clarity_UploadWebAssetBytes";
        }
        HttpURLConnection a3 = com.microsoft.clarity.q.k.a(str, "POST", (Map) J9);
        try {
            if (repositoryAsset.getType() == AssetType.Typeface) {
                z9 = true;
            }
            long a7 = com.microsoft.clarity.q.k.a(a3, z9, (l) new d(repositoryAsset));
            a3.connect();
            boolean b9 = com.microsoft.clarity.q.k.b(a3);
            if (b9) {
                a(str2, (double) a7);
                F f9 = this.f15252c;
                if (f9 != null) {
                    f9.a(a7);
                }
            }
            return b9;
        } finally {
            a3.disconnect();
        }
    }

    public final Map a(SessionMetadata sessionMetadata, ArrayList arrayList) {
        k.f(sessionMetadata, "sessionMetadata");
        k.f(arrayList, "assets");
        if (arrayList.isEmpty()) {
            return t.f2837a;
        }
        String ingestUrl = sessionMetadata.getIngestUrl();
        String uri = Uri.parse(ingestUrl).buildUpon().appendPath(sessionMetadata.getProjectId()).appendPath("check-asset").build().toString();
        k.e(uri, "parse(ingestUrl)\n       …)\n            .toString()");
        HttpURLConnection a3 = com.microsoft.clarity.q.k.a(uri, "POST", w.I(new g(HttpHeaders.CONTENT_TYPE, "application/json")));
        try {
            ArrayList arrayList2 = new ArrayList(o.L(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AssetCheck) it.next()).toJsonObject());
            }
            String jSONArray = new JSONArray(arrayList2).toString();
            k.e(jSONArray, "JSONArray(assets.map { i…sonObject() }).toString()");
            byte[] bytes = jSONArray.getBytes(C0857a.f15772a);
            k.e(bytes, "this as java.lang.String).getBytes(charset)");
            k.f(a3, "urlConnection");
            com.microsoft.clarity.q.k.a(a3, false, (l) new i(bytes));
            a3.connect();
            String a7 = com.microsoft.clarity.q.k.a(a3);
            long length = ((long) bytes.length) + ((long) a7.length());
            if (com.microsoft.clarity.q.k.b(a3)) {
                a("Clarity_CheckAssetBytes", (double) length);
                F f9 = this.f15252c;
                if (f9 != null) {
                    f9.a(length);
                }
            }
            JSONObject jSONObject = new JSONObject(a7);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> keys = jSONObject.keys();
            k.e(keys, "jsonObject.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                k.e(next, "key");
                Object obj = jSONObject.get(next);
                k.e(obj, "jsonObject.get(key)");
                linkedHashMap.put(next, obj);
            }
            a3.disconnect();
            return linkedHashMap;
        } catch (Throwable th) {
            a3.disconnect();
            throw th;
        }
    }

    public final void a(String str, double d9) {
        try {
            new c(str, d9, this).invoke();
        } catch (Exception unused) {
        }
    }
}
