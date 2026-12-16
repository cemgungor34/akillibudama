
package com.akillibudama.app;

import android.Manifest;
import android.app.Activity;
import android.os.Bundle;
import android.content.pm.PackageManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.webkit.PermissionRequest;
import android.webkit.WebResourceRequest;

import androidx.webkit.WebViewAssetLoader;

public class MainActivity extends Activity {

    private WebView webView;
    private PermissionRequest cameraRequest;

    private final int CAMERA_PERMISSION = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        WebViewAssetLoader assetLoader =
            new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/",
                    new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public android.webkit.WebResourceResponse
            shouldInterceptRequest(WebView view,
                WebResourceRequest request) {
                return assetLoader.shouldInterceptRequest(
                    request.getUrl());
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(PermissionRequest request) {
                cameraRequest = request;

                if (checkSelfPermission(Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                    grantCamera(request);
                } else {
                    requestPermissions(
                        new String[]{Manifest.permission.CAMERA},
                        CAMERA_PERMISSION);
                }
            }
        });

        webView.loadUrl(
            "https://appassets.androidplatform.net/assets/index.html");
    }

    private void grantCamera(PermissionRequest request) {
        for (String resource : request.getResources()) {
            if (PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(resource)) {
                request.grant(new String[]{resource});
                return;
            }
        }
        request.deny();
    }

    @Override
    public void onRequestPermissionsResult(
        int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);

        if (requestCode == CAMERA_PERMISSION && cameraRequest != null) {
            if (results.length > 0 &&
                results[0] == PackageManager.PERMISSION_GRANTED) {
                grantCamera(cameraRequest);
            } else {
                cameraRequest.deny();
            }
            cameraRequest = null;
        }
    }
}
