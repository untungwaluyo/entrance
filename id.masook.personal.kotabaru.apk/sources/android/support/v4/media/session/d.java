package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

public final class d extends Binder implements IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final WeakReference f6818g = new WeakReference((Object) null);

    public d() {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
    }

    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        if (i6 != 1598968902) {
            switch (i6) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                        Bundle bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    throw new AssertionError();
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcel.readInt() != 0) {
                        PlaybackStateCompat createFromParcel = PlaybackStateCompat.CREATOR.createFromParcel(parcel);
                    }
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcel.readInt() != 0) {
                        MediaMetadataCompat createFromParcel2 = MediaMetadataCompat.CREATOR.createFromParcel(parcel);
                    }
                    throw new AssertionError();
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                    throw new AssertionError();
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcel.readInt() != 0) {
                        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                    }
                    throw new AssertionError();
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcel.readInt() != 0) {
                        Bundle bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    throw new AssertionError();
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcel.readInt() != 0) {
                        ParcelableVolumeInfo createFromParcel3 = ParcelableVolumeInfo.CREATOR.createFromParcel(parcel);
                    }
                    throw new AssertionError();
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readInt();
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readInt();
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readInt();
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readInt();
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (this.f6818g.get() == null) {
                        return true;
                    }
                    throw new ClassCastException();
                default:
                    return super.onTransact(i6, parcel, parcel2, i9);
            }
        } else {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
