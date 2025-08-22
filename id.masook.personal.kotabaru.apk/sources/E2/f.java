package E2;

import S2.e;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import java.util.Objects;
import java.util.regex.Matcher;
import u.i;

public final class f extends e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f954a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(b bVar, Looper looper) {
        super(looper);
        this.f954a = bVar;
        Looper.getMainLooper();
    }

    public final void handleMessage(Message message) {
        b bVar = this.f954a;
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new g());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof h) {
                        bVar.f946g = (h) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        bVar.f945f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    String stringExtra = intent2.getStringExtra("registration_id");
                    if (stringExtra == null) {
                        stringExtra = intent2.getStringExtra("unregistered");
                    }
                    if (stringExtra == null) {
                        String stringExtra2 = intent2.getStringExtra("error");
                        if (stringExtra2 == null) {
                            "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras()));
                            return;
                        }
                        if (Log.isLoggable("Rpc", 3)) {
                            "Received InstanceID error ".concat(stringExtra2);
                        }
                        if (stringExtra2.startsWith("|")) {
                            String[] split = stringExtra2.split("\\|");
                            if (split.length <= 2 || !Objects.equals(split[1], "ID")) {
                                "Unexpected structured response ".concat(stringExtra2);
                                return;
                            }
                            String str = split[2];
                            String str2 = split[3];
                            if (str2.startsWith(":")) {
                                str2 = str2.substring(1);
                            }
                            bVar.d(str, intent2.putExtra("error", str2).getExtras());
                            return;
                        }
                        synchronized (bVar.f940a) {
                            int i6 = 0;
                            while (true) {
                                try {
                                    i iVar = bVar.f940a;
                                    if (i6 < iVar.f23408c) {
                                        bVar.d((String) iVar.f(i6), intent2.getExtras());
                                        i6++;
                                    }
                                } finally {
                                }
                            }
                        }
                        return;
                    }
                    Matcher matcher = b.j.matcher(stringExtra);
                    if (matcher.matches()) {
                        String group = matcher.group(1);
                        String group2 = matcher.group(2);
                        if (group != null) {
                            Bundle extras = intent2.getExtras();
                            extras.putString("registration_id", group2);
                            bVar.d(group, extras);
                        }
                    } else if (Log.isLoggable("Rpc", 3)) {
                        "Unexpected response string: ".concat(stringExtra);
                    }
                } else if (Log.isLoggable("Rpc", 3)) {
                    "Unexpected response action: ".concat(String.valueOf(action));
                }
            }
        }
    }
}
