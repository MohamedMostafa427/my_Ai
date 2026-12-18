package w9;

import java.nio.ByteBuffer;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f18084a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f18085c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18086e;

    public q(u sink) {
        kotlin.jvm.internal.j.f(sink, "sink");
        this.f18084a = sink;
        this.f18085c = new c();
    }

    @Override // w9.d
    public d C0(long j10) {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.C0(j10);
        return a();
    }

    @Override // w9.d
    public d S(String string) {
        kotlin.jvm.internal.j.f(string, "string");
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.S(string);
        return a();
    }

    public d a() {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        long jF = this.f18085c.f();
        if (jF > 0) {
            this.f18084a.r0(this.f18085c, jF);
        }
        return this;
    }

    @Override // w9.d
    public d a0(long j10) {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.a0(j10);
        return a();
    }

    @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f18086e) {
            return;
        }
        if (this.f18085c.size() > 0) {
            u uVar = this.f18084a;
            c cVar = this.f18085c;
            uVar.r0(cVar, cVar.size());
        }
        th = null;
        try {
            this.f18084a.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f18086e = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // w9.d, w9.u, java.io.Flushable
    public void flush() {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        if (this.f18085c.size() > 0) {
            u uVar = this.f18084a;
            c cVar = this.f18085c;
            uVar.r0(cVar, cVar.size());
        }
        this.f18084a.flush();
    }

    @Override // w9.d
    public c h() {
        return this.f18085c;
    }

    @Override // w9.u
    public x i() {
        return this.f18084a.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f18086e;
    }

    @Override // w9.u
    public void r0(c source, long j10) {
        kotlin.jvm.internal.j.f(source, "source");
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.r0(source, j10);
        a();
    }

    @Override // w9.d
    public d t0(ByteString byteString) {
        kotlin.jvm.internal.j.f(byteString, "byteString");
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.t0(byteString);
        return a();
    }

    public String toString() {
        return "buffer(" + this.f18084a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.j.f(source, "source");
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f18085c.write(source);
        a();
        return iWrite;
    }

    @Override // w9.d
    public d writeByte(int i10) {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.writeByte(i10);
        return a();
    }

    @Override // w9.d
    public d writeInt(int i10) {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.writeInt(i10);
        return a();
    }

    @Override // w9.d
    public d writeShort(int i10) {
        if (this.f18086e) {
            throw new IllegalStateException("closed");
        }
        this.f18085c.writeShort(i10);
        return a();
    }

    @Override // w9.d
    public d write(byte[] source) {
        kotlin.jvm.internal.j.f(source, "source");
        if (!this.f18086e) {
            this.f18085c.write(source);
            return a();
        }
        throw new IllegalStateException("closed");
    }

    @Override // w9.d
    public d write(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.j.f(source, "source");
        if (!this.f18086e) {
            this.f18085c.write(source, i10, i11);
            return a();
        }
        throw new IllegalStateException("closed");
    }
}
