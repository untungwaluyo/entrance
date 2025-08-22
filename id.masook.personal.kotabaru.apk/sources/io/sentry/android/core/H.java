package io.sentry.android.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import h0.C1015a;

public abstract class H extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    public final C1015a f18285a = new C1015a(5);

    public final int delete(Uri uri, String str, String[] strArr) {
        this.f18285a.f(this);
        return 0;
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        this.f18285a.f(this);
        return null;
    }

    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        this.f18285a.f(this);
        return null;
    }

    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        this.f18285a.f(this);
        return 0;
    }
}
