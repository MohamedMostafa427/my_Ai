package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.LocalTestingException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class w2 implements t4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c6.f0 f11158i = new c6.f0("FakeAssetPackService");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicInteger f11159j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f11160k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f11162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f11163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f11164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m3 f11165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k3 f11166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f11167g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c6.m f11168h;

    w2(File file, a0 a0Var, z1 z1Var, Context context, m3 m3Var, c6.m mVar, k3 k3Var) {
        this.f11161a = file.getAbsolutePath();
        this.f11162b = a0Var;
        this.f11163c = z1Var;
        this.f11164d = context;
        this.f11165e = m3Var;
        this.f11168h = mVar;
        this.f11166f = k3Var;
    }

    static long g(int i10, long j10) {
        if (i10 == 2) {
            return j10 / 2;
        }
        if (i10 == 3 || i10 == 4) {
            return j10;
        }
        return 0L;
    }

    private final Bundle j(int i10, String str, int i11) throws LocalTestingException {
        Bundle bundle = new Bundle();
        bundle.putInt("app_version_code", this.f11165e.a());
        bundle.putInt("session_id", i10);
        File[] fileArrM = m(str);
        ArrayList<String> arrayList = new ArrayList<>();
        long length = 0;
        for (File file : fileArrM) {
            length += file.length();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add(i11 == 3 ? new Intent().setData(Uri.EMPTY) : null);
            String strA = c6.h.a(file);
            bundle.putParcelableArrayList(d6.b.b("chunk_intents", str, strA), arrayList2);
            bundle.putString(d6.b.b("uncompressed_hash_sha256", str, strA), k(file));
            bundle.putLong(d6.b.b("uncompressed_size", str, strA), file.length());
            arrayList.add(strA);
        }
        bundle.putStringArrayList(d6.b.a("slice_ids", str), arrayList);
        bundle.putLong(d6.b.a("pack_version", str), this.f11165e.a());
        bundle.putInt(d6.b.a("status", str), i11);
        bundle.putInt(d6.b.a("error_code", str), 0);
        bundle.putLong(d6.b.a("bytes_downloaded", str), g(i11, length));
        bundle.putLong(d6.b.a("total_bytes_to_download", str), length);
        bundle.putStringArrayList("pack_names", new ArrayList<>(Arrays.asList(str)));
        bundle.putLong("bytes_downloaded", g(i11, length));
        bundle.putLong("total_bytes_to_download", length);
        final Intent intentPutExtra = new Intent("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE").putExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE", bundle);
        this.f11167g.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.v2
            @Override // java.lang.Runnable
            public final void run() {
                w2 w2Var = this.f11135a;
                w2Var.f11162b.b(w2Var.f11164d, intentPutExtra);
            }
        });
        return bundle;
    }

    private static String k(File file) throws LocalTestingException {
        try {
            return y2.a(Arrays.asList(file));
        } catch (IOException e10) {
            throw new LocalTestingException(String.format("Could not digest file: %s.", file), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new LocalTestingException("SHA256 algorithm not supported.", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ void l(int i10, String str) {
        try {
            j(i10, str, 4);
        } catch (LocalTestingException e10) {
            f11158i.e("notifyModuleCompleted failed", e10);
        }
    }

    private final File[] m(final String str) throws LocalTestingException {
        File file = new File(this.f11161a);
        if (!file.isDirectory()) {
            throw new LocalTestingException(String.format("Local testing directory '%s' not found.", file));
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.google.android.play.core.assetpacks.s2
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                int i10 = w2.f11160k;
                return str2.startsWith(String.valueOf(str).concat("-")) && str2.endsWith(".apk");
            }
        });
        if (fileArrListFiles == null) {
            throw new LocalTestingException(String.format("Failed fetching APKs for pack '%s'.", str));
        }
        if (fileArrListFiles.length == 0) {
            throw new LocalTestingException(String.format("No APKs available for pack '%s'.", str));
        }
        for (File file2 : fileArrListFiles) {
            if (c6.h.a(file2).equals(str)) {
                return fileArrListFiles;
            }
        }
        throw new LocalTestingException(String.format("No main slice available for pack '%s'.", str));
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void a(int i10) {
        f11158i.d("notifySessionFailed", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void b(final int i10, final String str) {
        f11158i.d("notifyModuleCompleted", new Object[0]);
        ((Executor) this.f11168h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.t2
            @Override // java.lang.Runnable
            public final void run() {
                this.f11111a.l(i10, str);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void c(List list) {
        f11158i.d("cancelDownload(%s)", list);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final Task d(Map map) {
        f11158i.d("syncPacks()", new Object[0]);
        return Tasks.forResult(new ArrayList());
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void e(int i10, String str, String str2, int i11) {
        f11158i.d("notifyChunkTransferred", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final Task f(int i10, String str, String str2, int i11) {
        f11158i.d("getChunkFileDescriptor(session=%d, %s, %s, %d)", Integer.valueOf(i10), str, str2, Integer.valueOf(i11));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            for (File file : m(str)) {
                if (c6.h.a(file).equals(str2)) {
                    taskCompletionSource.setResult(ParcelFileDescriptor.open(file, 268435456));
                    return taskCompletionSource.getTask();
                }
            }
            throw new LocalTestingException(String.format("Local testing slice for '%s' not found.", str2));
        } catch (LocalTestingException e10) {
            f11158i.e("getChunkFileDescriptor failed", e10);
            taskCompletionSource.setException(e10);
        } catch (FileNotFoundException e11) {
            f11158i.e("getChunkFileDescriptor failed", e11);
            taskCompletionSource.setException(new LocalTestingException("Asset Slice file not found.", e11));
        }
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void f() {
        f11158i.d("keepAlive", new Object[0]);
    }
}
