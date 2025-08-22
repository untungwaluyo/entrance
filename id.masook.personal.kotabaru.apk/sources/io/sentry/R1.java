package io.sentry;

import V2.n;
import io.sentry.clientreport.b;
import io.sentry.protocol.A;
import io.sentry.protocol.C1244g;

public enum R1 implements C1269y0 {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile("profile"),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log("log"),
    Unknown("__unknown__");
    
    private final String itemType;

    private R1(String str) {
        this.itemType = str;
    }

    public static R1 resolve(Object obj) {
        if (obj instanceof M1) {
            if (((C1244g) ((M1) obj).f17964b.u(C1244g.class, "feedback")) == null) {
                return Event;
            }
            return Feedback;
        } else if (obj instanceof A) {
            return Transaction;
        } else {
            if (obj instanceof v2) {
                return Session;
            }
            if (obj instanceof b) {
                return ClientReport;
            }
            return Attachment;
        }
    }

    public static R1 valueOfLabel(String str) {
        for (R1 r12 : values()) {
            if (r12.itemType.equals(str)) {
                return r12;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(this.itemType);
    }
}
