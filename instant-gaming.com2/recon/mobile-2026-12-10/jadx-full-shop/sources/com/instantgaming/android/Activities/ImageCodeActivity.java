package com.instantgaming.android.Activities;

import Model.DownloadDataFile;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import c.w;
import com.instantgaming.android.Activities.ImageCodeActivity;
import com.instantgaming.android.R;
import com.ortiz.touchview.TouchImageView;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class ImageCodeActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TouchImageView f12909e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ProgressBar f12910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f12911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DownloadDataFile f12912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f12913k = new w();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Bitmap f12914l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements w.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f12915a;

        /* JADX INFO: renamed from: com.instantgaming.android.Activities.ImageCodeActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class C0156a extends m3.a {
            C0156a() {
            }

            @Override // m3.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void g(Bitmap bitmap, n3.b bVar) {
                ImageCodeActivity.this.f12910h.setVisibility(8);
                a.this.f12915a.a(bitmap);
            }

            @Override // m3.a, m3.d
            public void d(Drawable drawable) {
                ImageCodeActivity.this.f12910h.setVisibility(8);
                Toast.makeText(ImageCodeActivity.this, R.string.error_please_try_again, 0).show();
            }

            @Override // m3.d
            public void i(Drawable drawable) {
                ImageCodeActivity.this.f12910h.setVisibility(8);
            }
        }

        a(b bVar) {
            this.f12915a = bVar;
        }

        @Override // c.w.b
        public void a(File file) {
            com.bumptech.glide.b.u(ImageCodeActivity.this).f().i0(file).e0(new C0156a());
        }

        @Override // c.w.b
        public void onFailure(Exception exc) {
            ImageCodeActivity.this.f12910h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface b {
        void a(Bitmap bitmap);
    }

    public static /* synthetic */ void S(ImageCodeActivity imageCodeActivity, Bitmap bitmap) {
        imageCodeActivity.f12909e.setImageBitmap(bitmap);
        imageCodeActivity.f12914l = bitmap;
    }

    public static /* synthetic */ boolean U(ImageCodeActivity imageCodeActivity, View view) {
        imageCodeActivity.a0();
        return true;
    }

    private void W() {
        androidx.appcompat.app.a aVarG = G();
        if (aVarG != null) {
            aVarG.t(false);
            aVarG.r(true);
            aVarG.u(false);
            aVarG.s(true);
        }
        Drawable navigationIcon = this.f12911i.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
    }

    private void X(String str, b bVar) {
        this.f12913k.e(this, str, "image_" + System.currentTimeMillis() + ".jpeg", new a(bVar));
    }

    private void Y() {
        Bundle extras;
        DownloadDataFile downloadDataFile;
        String str;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (downloadDataFile = (DownloadDataFile) extras.getParcelable("metadata")) == null || (str = downloadDataFile.f1a) == null) {
            return;
        }
        this.f12912j = downloadDataFile;
        X(str, new b() { // from class: com.instantgaming.android.Activities.b
            @Override // com.instantgaming.android.Activities.ImageCodeActivity.b
            public final void a(Bitmap bitmap) {
                ImageCodeActivity.S(this.f12944a, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(Bitmap bitmap) {
        if (bitmap != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", "");
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(MediaStore.Images.Media.insertImage(getContentResolver(), bitmap, "", (String) null)));
            intent.setType("image/*");
            startActivity(Intent.createChooser(intent, getString(R.string.share_image_export_title)));
        }
    }

    private void a0() {
        String str;
        DownloadDataFile downloadDataFile = this.f12912j;
        if (downloadDataFile == null || (str = downloadDataFile.f1a) == null || str.isEmpty()) {
            return;
        }
        Bitmap bitmap = this.f12914l;
        if (bitmap == null) {
            X(this.f12912j.f1a, new b() { // from class: com.instantgaming.android.Activities.a
                @Override // com.instantgaming.android.Activities.ImageCodeActivity.b
                public final void a(Bitmap bitmap2) {
                    this.f12943a.Z(bitmap2);
                }
            });
        } else {
            Z(bitmap);
        }
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_image_code);
        this.f12909e = (TouchImageView) findViewById(R.id.touchImageView);
        this.f12910h = (ProgressBar) findViewById(R.id.progress);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f12911i = toolbar;
        P(toolbar);
        W();
        Y();
        this.f12909e.setOnLongClickListener(new View.OnLongClickListener() { // from class: w7.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ImageCodeActivity.U(this.f18006a, view);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_image_code_view, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
        } else if (itemId == R.id.downloadMenuItem || itemId == R.id.shareMenuItem) {
            a0();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
