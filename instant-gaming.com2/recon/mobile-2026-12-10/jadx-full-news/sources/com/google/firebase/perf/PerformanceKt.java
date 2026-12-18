package com.google.firebase.perf;

import com.google.firebase.Firebase;
import com.google.firebase.perf.metrics.HttpMetric;
import com.google.firebase.perf.metrics.Trace;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class PerformanceKt {
    public static final FirebasePerformance getPerformance(Firebase firebase) {
        k.f(firebase, "<this>");
        FirebasePerformance firebasePerformance = FirebasePerformance.getInstance();
        k.e(firebasePerformance, "getInstance(...)");
        return firebasePerformance;
    }

    public static final void trace(HttpMetric httpMetric, l block) {
        k.f(httpMetric, "<this>");
        k.f(block, "block");
        httpMetric.start();
        try {
            block.invoke(httpMetric);
        } finally {
            i.b(1);
            httpMetric.stop();
            i.a(1);
        }
    }

    public static final <T> T trace(Trace trace, l block) {
        k.f(trace, "<this>");
        k.f(block, "block");
        trace.start();
        try {
            return (T) block.invoke(trace);
        } finally {
            i.b(1);
            trace.stop();
            i.a(1);
        }
    }

    public static final <T> T trace(String name, l block) {
        k.f(name, "name");
        k.f(block, "block");
        Trace traceCreate = Trace.create(name);
        k.e(traceCreate, "create(...)");
        traceCreate.start();
        try {
            return (T) block.invoke(traceCreate);
        } finally {
            i.b(1);
            traceCreate.stop();
            i.a(1);
        }
    }
}
