package N0;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.k;

public final class g implements Cursor {

    /* renamed from: a  reason: collision with root package name */
    public final Cursor f4184a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4185b;

    public g(Cursor cursor, b bVar) {
        k.f(cursor, "delegate");
        this.f4184a = cursor;
        this.f4185b = bVar;
    }

    public final void close() {
        this.f4184a.close();
        this.f4185b.a();
    }

    public final void copyStringToBuffer(int i6, CharArrayBuffer charArrayBuffer) {
        this.f4184a.copyStringToBuffer(i6, charArrayBuffer);
    }

    public final void deactivate() {
        this.f4184a.deactivate();
    }

    public final byte[] getBlob(int i6) {
        return this.f4184a.getBlob(i6);
    }

    public final int getColumnCount() {
        return this.f4184a.getColumnCount();
    }

    public final int getColumnIndex(String str) {
        return this.f4184a.getColumnIndex(str);
    }

    public final int getColumnIndexOrThrow(String str) {
        return this.f4184a.getColumnIndexOrThrow(str);
    }

    public final String getColumnName(int i6) {
        return this.f4184a.getColumnName(i6);
    }

    public final String[] getColumnNames() {
        return this.f4184a.getColumnNames();
    }

    public final int getCount() {
        return this.f4184a.getCount();
    }

    public final double getDouble(int i6) {
        return this.f4184a.getDouble(i6);
    }

    public final Bundle getExtras() {
        return this.f4184a.getExtras();
    }

    public final float getFloat(int i6) {
        return this.f4184a.getFloat(i6);
    }

    public final int getInt(int i6) {
        return this.f4184a.getInt(i6);
    }

    public final long getLong(int i6) {
        return this.f4184a.getLong(i6);
    }

    public final Uri getNotificationUri() {
        return this.f4184a.getNotificationUri();
    }

    public final int getPosition() {
        return this.f4184a.getPosition();
    }

    public final short getShort(int i6) {
        return this.f4184a.getShort(i6);
    }

    public final String getString(int i6) {
        return this.f4184a.getString(i6);
    }

    public final int getType(int i6) {
        return this.f4184a.getType(i6);
    }

    public final boolean getWantsAllOnMoveCalls() {
        return this.f4184a.getWantsAllOnMoveCalls();
    }

    public final boolean isAfterLast() {
        return this.f4184a.isAfterLast();
    }

    public final boolean isBeforeFirst() {
        return this.f4184a.isBeforeFirst();
    }

    public final boolean isClosed() {
        return this.f4184a.isClosed();
    }

    public final boolean isFirst() {
        return this.f4184a.isFirst();
    }

    public final boolean isLast() {
        return this.f4184a.isLast();
    }

    public final boolean isNull(int i6) {
        return this.f4184a.isNull(i6);
    }

    public final boolean move(int i6) {
        return this.f4184a.move(i6);
    }

    public final boolean moveToFirst() {
        return this.f4184a.moveToFirst();
    }

    public final boolean moveToLast() {
        return this.f4184a.moveToLast();
    }

    public final boolean moveToNext() {
        return this.f4184a.moveToNext();
    }

    public final boolean moveToPosition(int i6) {
        return this.f4184a.moveToPosition(i6);
    }

    public final boolean moveToPrevious() {
        return this.f4184a.moveToPrevious();
    }

    public final void registerContentObserver(ContentObserver contentObserver) {
        this.f4184a.registerContentObserver(contentObserver);
    }

    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.f4184a.registerDataSetObserver(dataSetObserver);
    }

    public final boolean requery() {
        return this.f4184a.requery();
    }

    public final Bundle respond(Bundle bundle) {
        return this.f4184a.respond(bundle);
    }

    public final void setExtras(Bundle bundle) {
        this.f4184a.setExtras(bundle);
    }

    public final void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        this.f4184a.setNotificationUri(contentResolver, uri);
    }

    public final void unregisterContentObserver(ContentObserver contentObserver) {
        this.f4184a.unregisterContentObserver(contentObserver);
    }

    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.f4184a.unregisterDataSetObserver(dataSetObserver);
    }
}
