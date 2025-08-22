package androidx.media;

import java.util.Arrays;
import kotlin.jvm.internal.j;

class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    public int f7654a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f7655b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f7656c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f7657d = -1;

    public final boolean equals(Object obj) {
        int i6;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f7655b == audioAttributesImplBase.f7655b) {
            int i9 = this.f7656c;
            int i10 = audioAttributesImplBase.f7656c;
            int i11 = audioAttributesImplBase.f7657d;
            if (i11 == -1) {
                int i12 = audioAttributesImplBase.f7654a;
                int i13 = AudioAttributesCompat.f7650b;
                if ((i10 & 1) != 1) {
                    if ((i10 & 4) != 4) {
                        switch (i12) {
                            case 2:
                                i6 = 0;
                                break;
                            case 3:
                                i6 = 8;
                                break;
                            case 4:
                                i6 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i6 = 5;
                                break;
                            case 6:
                                i6 = 2;
                                break;
                            case 11:
                                i6 = 10;
                                break;
                            case 13:
                                i6 = 1;
                                break;
                            default:
                                i6 = 3;
                                break;
                        }
                    } else {
                        i6 = 6;
                    }
                } else {
                    i6 = 7;
                }
            } else {
                i6 = i11;
            }
            if (i6 == 6) {
                i10 |= 4;
            } else if (i6 == 7) {
                i10 |= 1;
            }
            if (i9 == (i10 & 273) && this.f7654a == audioAttributesImplBase.f7654a && this.f7657d == i11) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7655b), Integer.valueOf(this.f7656c), Integer.valueOf(this.f7654a), Integer.valueOf(this.f7657d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f7657d != -1) {
            sb.append(" stream=");
            sb.append(this.f7657d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i6 = this.f7654a;
        int i9 = AudioAttributesCompat.f7650b;
        switch (i6) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
            default:
                str = j.e(i6, "unknown usage ");
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f7655b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f7656c).toUpperCase());
        return sb.toString();
    }
}
