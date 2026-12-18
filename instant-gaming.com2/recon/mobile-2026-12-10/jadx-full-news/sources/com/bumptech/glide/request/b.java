package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements RequestCoordinator, l3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RequestCoordinator f7118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile l3.b f7119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile l3.b f7120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f7121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f7122f;

    public b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f7121e = requestState;
        this.f7122f = requestState;
        this.f7117a = obj;
        this.f7118b = requestCoordinator;
    }

    private boolean a(l3.b bVar) {
        RequestCoordinator.RequestState requestState = this.f7121e;
        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.FAILED;
        if (requestState != requestState2) {
            return bVar.equals(this.f7119c);
        }
        if (!bVar.equals(this.f7120d)) {
            return false;
        }
        RequestCoordinator.RequestState requestState3 = this.f7122f;
        return requestState3 == RequestCoordinator.RequestState.SUCCESS || requestState3 == requestState2;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7118b;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7118b;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f7118b;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, l3.b
    public boolean b() {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                z10 = this.f7119c.b() || this.f7120d.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(l3.b bVar) {
        synchronized (this.f7117a) {
            try {
                if (bVar.equals(this.f7119c)) {
                    this.f7121e = RequestCoordinator.RequestState.SUCCESS;
                } else if (bVar.equals(this.f7120d)) {
                    this.f7122f = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f7118b;
                if (requestCoordinator != null) {
                    requestCoordinator.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public void clear() {
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f7121e = requestState;
                this.f7119c.clear();
                if (this.f7122f != requestState) {
                    this.f7122f = requestState;
                    this.f7120d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(l3.b bVar) {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                z10 = m() && a(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean e(l3.b bVar) {
        boolean zN;
        synchronized (this.f7117a) {
            zN = n();
        }
        return zN;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(l3.b bVar) {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                z10 = l() && bVar.equals(this.f7119c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean g() {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = this.f7121e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z10 = requestState == requestState2 && this.f7122f == requestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f7117a) {
            try {
                RequestCoordinator requestCoordinator = this.f7118b;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // l3.b
    public void h() {
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = this.f7121e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f7121e = requestState2;
                    this.f7119c.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(l3.b bVar) {
        synchronized (this.f7117a) {
            try {
                if (bVar.equals(this.f7120d)) {
                    this.f7122f = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f7118b;
                    if (requestCoordinator != null) {
                        requestCoordinator.i(this);
                    }
                    return;
                }
                this.f7121e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f7122f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f7122f = requestState2;
                    this.f7120d.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = this.f7121e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z10 = requestState == requestState2 || this.f7122f == requestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean j() {
        boolean z10;
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = this.f7121e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z10 = requestState == requestState2 || this.f7122f == requestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean k(l3.b bVar) {
        if (bVar instanceof b) {
            b bVar2 = (b) bVar;
            if (this.f7119c.k(bVar2.f7119c) && this.f7120d.k(bVar2.f7120d)) {
                return true;
            }
        }
        return false;
    }

    public void o(l3.b bVar, l3.b bVar2) {
        this.f7119c = bVar;
        this.f7120d = bVar2;
    }

    @Override // l3.b
    public void pause() {
        synchronized (this.f7117a) {
            try {
                RequestCoordinator.RequestState requestState = this.f7121e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f7121e = RequestCoordinator.RequestState.PAUSED;
                    this.f7119c.pause();
                }
                if (this.f7122f == requestState2) {
                    this.f7122f = RequestCoordinator.RequestState.PAUSED;
                    this.f7120d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
