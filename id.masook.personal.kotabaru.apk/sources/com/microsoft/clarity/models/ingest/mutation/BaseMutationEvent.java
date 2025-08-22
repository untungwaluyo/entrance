package com.microsoft.clarity.models.ingest.mutation;

import com.microsoft.clarity.models.ingest.SessionEvent;

public abstract class BaseMutationEvent extends SessionEvent {
    public BaseMutationEvent(long j) {
        super(j);
    }
}
