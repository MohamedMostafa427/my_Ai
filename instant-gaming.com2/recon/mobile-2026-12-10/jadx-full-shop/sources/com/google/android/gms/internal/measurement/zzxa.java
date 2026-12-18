package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"TikTok.UnpropagatedTraceOnStartActivity"})
public final class zzxa {
    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final Runnable zza(Runnable runnable) {
        j.f(runnable, "runnable");
        return new zzwz(new Ref$ObjectRef(), zzvy.zzb(false), runnable);
    }

    public static final h zzb(h asyncCallable) {
        j.f(asyncCallable, "asyncCallable");
        return new zzwx(zzvy.zzb(false), asyncCallable);
    }

    public static final i zzc(i asyncFunction) {
        j.f(asyncFunction, "asyncFunction");
        return new zzwy(zzvy.zzb(false), asyncFunction);
    }
}
