package com.instantgaming.android.Activities;

import Model.DownloadDataFile;
import a3.k;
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
import com.instantgaming.android.Activities.ImageCodeActivity;
import com.instantgaming.android.news.R;
import com.ortiz.touchview.TouchImageView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class ImageCodeActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TouchImageView f12895e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ProgressBar f12896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f12897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DownloadDataFile f12898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f12899k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends m3.a {
        a() {
        }

        @Override // m3.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void g(Bitmap bitmap, n3.b bVar) {
            ImageCodeActivity.this.f12896h.setVisibility(8);
            ImageCodeActivity.this.f12895e.setImageBitmap(bitmap);
            ImageCodeActivity.this.f12899k = bitmap;
        }

        @Override // m3.d
        public void i(Drawable drawable) {
            ImageCodeActivity.this.f12896h.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends m3.a {
        b() {
        }

        @Override // m3.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void g(Bitmap bitmap, n3.b bVar) {
            ImageCodeActivity.this.a0(bitmap);
        }

        @Override // m3.d
        public void i(Drawable drawable) {
            Toast.makeText(ImageCodeActivity.this.getApplicationContext(), ImageCodeActivity.this.getString(R.string.error_please_try_again), 0).show();
        }
    }

    public static /* synthetic */ boolean S(ImageCodeActivity imageCodeActivity, View view) {
        imageCodeActivity.b0();
        return true;
    }

    private void X() {
        androidx.appcompat.app.a aVarG = G();
        if (aVarG != null) {
            aVarG.t(false);
            aVarG.r(true);
            aVarG.u(false);
            aVarG.s(true);
        }
        Drawable navigationIcon = this.f12897i.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
    }

    private a3.h Y(String str) {
        k.a aVar = new k.a();
        String strB = a.g.b(this);
        if (strB != null) {
            aVar.b("Cookie", strB);
        }
        return new a3.h(str, aVar.c());
    }

    private void Z() {
        Bundle extras;
        DownloadDataFile downloadDataFile;
        String str;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (downloadDataFile = (DownloadDataFile) extras.getParcelable("metadata")) == null || (str = downloadDataFile.f1a) == null) {
            return;
        }
        this.f12898j = downloadDataFile;
        com.bumptech.glide.b.u(this).f().i0(Y(str)).e0(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Bitmap bitmap) {
        if (bitmap != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", "");
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(MediaStore.Images.Media.insertImage(getContentResolver(), bitmap, "", (String) null)));
            intent.setType("image/*");
            startActivity(Intent.createChooser(intent, getString(R.string.share_image_export_title)));
        }
    }

    private void b0() {
        String str;
        DownloadDataFile downloadDataFile = this.f12898j;
        if (downloadDataFile == null || (str = downloadDataFile.f1a) == null || str.isEmpty()) {
            return;
        }
        Bitmap bitmap = this.f12899k;
        if (bitmap == null) {
            com.bumptech.glide.b.u(this).f().i0(Y(this.f12898j.f1a)).e0(new b());
        } else {
            a0(bitmap);
        }
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_image_code);
        this.f12895e = (TouchImageView) findViewById(R.id.touchImageView);
        this.f12896h = (ProgressBar) findViewById(R.id.progress);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f12897i = toolbar;
        P(toolbar);
        X();
        Z();
        this.f12895e.setOnLongClickListener(new View.OnLongClickListener() { // from class: w7.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ImageCodeActivity.S(this.f17990a, view);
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
            b0();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
