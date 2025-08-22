package com.bumptech.glide.load.data;

import A1.b;
import A1.c;
import N1.h;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.g;
import d2.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

public final class k implements e {

    /* renamed from: a  reason: collision with root package name */
    public final h f9291a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9292b;

    /* renamed from: c  reason: collision with root package name */
    public HttpURLConnection f9293c;

    /* renamed from: d  reason: collision with root package name */
    public InputStream f9294d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f9295e;

    public k(h hVar, int i6) {
        this.f9291a = hVar;
        this.f9292b = i6;
    }

    public final Class a() {
        return InputStream.class;
    }

    public final void b() {
        InputStream inputStream = this.f9294d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f9293c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f9293c = null;
    }

    public final InputStream c(URL url, int i6, URL url2, Map map) {
        int i9;
        int i10 = -1;
        if (i6 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new b("In re-direct loop", -1, (IOException) null);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int i11 = this.f9292b;
                httpURLConnection.setConnectTimeout(i11);
                httpURLConnection.setReadTimeout(i11);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.f9293c = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.f9294d = this.f9293c.getInputStream();
                    if (this.f9295e) {
                        return null;
                    }
                    try {
                        i9 = this.f9293c.getResponseCode();
                    } catch (IOException unused2) {
                        Log.isLoggable("HttpUrlFetcher", 3);
                        i9 = -1;
                    }
                    int i12 = i9 / 100;
                    if (i12 == 2) {
                        HttpURLConnection httpURLConnection2 = this.f9293c;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.f9294d = new d(httpURLConnection2.getInputStream(), (long) httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                    httpURLConnection2.getContentEncoding();
                                }
                                this.f9294d = httpURLConnection2.getInputStream();
                            }
                            return this.f9294d;
                        } catch (IOException e9) {
                            try {
                                i10 = httpURLConnection2.getResponseCode();
                            } catch (IOException unused3) {
                                Log.isLoggable("HttpUrlFetcher", 3);
                            }
                            throw new b("Failed to obtain InputStream", i10, e9);
                        }
                    } else if (i12 == 3) {
                        String headerField = this.f9293c.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            try {
                                URL url3 = new URL(url, headerField);
                                b();
                                return c(url3, i6 + 1, url, map);
                            } catch (MalformedURLException e10) {
                                throw new b(c.j("Bad redirect url: ", headerField), i9, e10);
                            }
                        } else {
                            throw new b("Received empty or null redirect url", i9, (IOException) null);
                        }
                    } else if (i9 == -1) {
                        throw new b("Http request failed", i9, (IOException) null);
                    } else {
                        try {
                            throw new b(this.f9293c.getResponseMessage(), i9, (IOException) null);
                        } catch (IOException e11) {
                            throw new b("Failed to get a response message", i9, e11);
                        }
                    }
                } catch (IOException e12) {
                    try {
                        i10 = this.f9293c.getResponseCode();
                    } catch (IOException unused4) {
                        Log.isLoggable("HttpUrlFetcher", 3);
                    }
                    throw new b("Failed to connect or obtain data", i10, e12);
                }
            } catch (IOException e13) {
                throw new b("URL.openConnection threw", 0, e13);
            }
        } else {
            throw new b("Too many (> 5) redirects!", -1, (IOException) null);
        }
    }

    public final void cancel() {
        this.f9295e = true;
    }

    public final int f() {
        return 2;
    }

    /* JADX INFO: finally extract failed */
    public final void g(g gVar, d dVar) {
        h hVar = this.f9291a;
        int i6 = d2.h.f15662a;
        SystemClock.elapsedRealtimeNanos();
        try {
            if (hVar.f4219f == null) {
                hVar.f4219f = new URL(hVar.d());
            }
            dVar.d(c(hVar.f4219f, 0, (URL) null, hVar.f4215b.b()));
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                return;
            }
        } catch (IOException e9) {
            Log.isLoggable("HttpUrlFetcher", 3);
            dVar.c(e9);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                return;
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
            throw th;
        }
        SystemClock.elapsedRealtimeNanos();
    }
}
