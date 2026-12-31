package com.qflowlk.entity;

// Where a token is in its life, from taking it to finishing
public enum TokenStatus {
    WAITING,    // in the queue, not yet called
    CALLED,     // staff called this person; they must come in time
    SERVING,    // being served right now
    COMPLETED,  // finished
    SKIPPED,    // did not show up in time
    CANCELLED   // the person cancelled
}