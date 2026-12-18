package com.google.firebase.perf;

import com.google.firebase.Firebase;
import com.google.firebase.perf.metrics.HttpMetric;
import com.google.firebase.perf.metrics.Trace;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class PerformanceKt {
    public static final FirebasePerformance getPerformance(Firebase firebase) {
        j.f(firebase, "<this>");
        FirebasePerformance firebasePerformance = FirebasePerformance.getInstance();
        j.e(firebasePerformance, "getInstance(...)");
        return firebasePerformance;
    }

    public static final void trace(HttpMetric httpMetric, l block) {
        j.f(httpMetric, "<this>");
        j.f(block, "block");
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
        j.f(trace, "<this>");
        j.f(block, "block");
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
        j.f(name, "name");
        j.f(block, "block");
        Trace traceCreate = Trace.create(name);
        j.e(traceCreate, "create(...)");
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
