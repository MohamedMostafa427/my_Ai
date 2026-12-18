package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzxa {
    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final Runnable zza(Runnable runnable) {
        k.f(runnable, "runnable");
        return new zzwz(new Ref$ObjectRef(), zzvy.zzb(false), runnable);
    }

    public static final h zzb(h asyncCallable) {
        k.f(asyncCallable, "asyncCallable");
        return new zzwx(zzvy.zzb(false), asyncCallable);
    }

    public static final i zzc(i asyncFunction) {
        k.f(asyncFunction, "asyncFunction");
        return new zzwy(zzvy.zzb(false), asyncFunction);
    }
}
