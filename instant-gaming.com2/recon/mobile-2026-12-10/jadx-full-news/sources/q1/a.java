package q1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f16831f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f16832g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f16834b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f16835c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f16836d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f16837e;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class HandlerC0229a extends Handler {
        HandlerC0229a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f16839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f16840b;

        b(Intent intent, ArrayList arrayList) {
            this.f16839a = intent;
            this.f16840b = arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f16841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f16842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16844d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f16841a = intentFilter;
            this.f16842b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f16842b);
            sb.append(" filter=");
            sb.append(this.f16841a);
            if (this.f16844d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    private a(Context context) {
        this.f16833a = context;
        this.f16837e = new HandlerC0229a(context.getMainLooper());
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f16831f) {
            try {
                if (f16832g == null) {
                    f16832g = new a(context.getApplicationContext());
                }
                aVar = f16832g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f16834b) {
                try {
                    size = this.f16836d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f16836d.toArray(bVarArr);
                    this.f16836d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f16840b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = (c) bVar.f16840b.get(i11);
                    if (!cVar.f16844d) {
                        cVar.f16842b.onReceive(this.f16833a, bVar.f16839a);
                    }
                }
            }
        }
    }

    public void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f16834b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f16834b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f16834b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f16835c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f16835c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(Intent intent) {
        int iMatch;
        synchronized (this.f16834b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f16833a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.f16835c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        c cVar = (c) arrayList.get(i10);
                        if (z10) {
                            Objects.toString(cVar.f16841a);
                        }
                        if (!cVar.f16843c && (iMatch = cVar.f16841a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f16843c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f16843c = false;
                        }
                        this.f16836d.add(new b(intent, arrayList2));
                        if (!this.f16837e.hasMessages(1)) {
                            this.f16837e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f16834b) {
            try {
                ArrayList arrayList = (ArrayList) this.f16834b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f16844d = true;
                    for (int i10 = 0; i10 < cVar.f16841a.countActions(); i10++) {
                        String action = cVar.f16841a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f16835c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f16842b == broadcastReceiver) {
                                    cVar2.f16844d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f16835c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
