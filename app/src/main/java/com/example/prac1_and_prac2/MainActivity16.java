package com.example.prac1_and_prac2;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity16 extends AppCompatActivity {

    private ProgressDialog progressDialog;
    private ImageView imgDisplay;
    private Button b1;
    private static final String TAG = "MainActivity16"; // For logging

    // Using modern concurrency with ExecutorService and Handler for UI updates
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message msg) {
            if (progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }

            if (msg.what == 1) { // Success
                Bitmap bitmap = (Bitmap) msg.obj; // Changed how bitmap is passed
                if (bitmap != null) {
                    imgDisplay.setImageBitmap(bitmap);
                    Log.d(TAG, "Image displayed successfully.");
                } else {
                    imgDisplay.setImageResource(R.drawable.kohli); // Replace with your placeholder
                    Toast.makeText(MainActivity16.this, "Failed to decode image.", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Bitmap was null after decoding.");
                }
            } else if (msg.what == 0) { // Error
                imgDisplay.setImageResource(R.drawable.kohli); // Replace with your placeholder
                String errorMessage = (String) msg.obj;
                Toast.makeText(MainActivity16.this, "Error: " + errorMessage, Toast.LENGTH_LONG).show();
                Log.e(TAG, "Error message from background thread: " + errorMessage);
            }
            return true;
        }
    });


    private boolean isInternetAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager == null) {
            Log.e(TAG, "ConnectivityManager is null.");
            return false;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Network nw = connectivityManager.getActiveNetwork();
            if (nw == null) {
                Log.d(TAG, "No active network.");
                return false;
            }
            NetworkCapabilities actNw = connectivityManager.getNetworkCapabilities(nw);
            boolean isConnected = actNw != null &&
                    (actNw.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                            actNw.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                            actNw.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ||
                            actNw.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH));
            Log.d(TAG, "Internet available (API 23+): " + isConnected);
            return isConnected;
        } else {
            // For older versions (deprecated in API 29)
            android.net.NetworkInfo nwInfo = connectivityManager.getActiveNetworkInfo();
            boolean isConnected = nwInfo != null && nwInfo.isConnected();
            Log.d(TAG, "Internet available (pre-API 23): " + isConnected);
            return isConnected;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main16);

        imgDisplay = findViewById(R.id.imageView);
        b1 = findViewById(R.id.button);

        // Optional: Set a placeholder or default image
        imgDisplay.setImageResource(R.drawable.kohli); // Create ic_placeholder_image.xml or use a default

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isInternetAvailable()) {
                    String imageUrl = "https://hips.hearstapps.com/hmg-prod.s3.amazonaws.com/images/2022-chevrolet-corvette-z06-1607016574.jpg?crop=0.737xw:0.738xh;0.181xw,0.218xh&resize=980:*.jpg";
                    downloadImageExecutor(imageUrl);
                } else {
                    Toast.makeText(MainActivity16.this, "No internet connection.", Toast.LENGTH_LONG).show();
                    Log.w(TAG, "Download attempt without internet connection.");
                }
            }
        });
    }

    private void downloadImageExecutor(String urlStr) {
        if (progressDialog == null) {
            progressDialog = new ProgressDialog(this); // Initialize here
        }
        progressDialog.setMessage("Downloading Image from " + urlStr);
        progressDialog.setCancelable(false);
        progressDialog.show();

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                Bitmap bitmap = null;
                InputStream in = null;
                Message msg = Message.obtain();

                try {
                    Log.d(TAG, "Starting download for URL: " + urlStr);
                    URL url = new URL(urlStr);
                    URLConnection urlConn = url.openConnection();

                    if (!(urlConn instanceof HttpURLConnection)) {
                        throw new IOException("URL is not an Http URL");
                    }

                    HttpURLConnection httpConn = (HttpURLConnection) urlConn;
                    httpConn.setAllowUserInteraction(false);
                    httpConn.setInstanceFollowRedirects(true);
                    httpConn.setRequestMethod("GET");
                    httpConn.setConnectTimeout(15000); // 15 seconds
                    httpConn.setReadTimeout(15000);    // 15 seconds
                    httpConn.connect();

                    int resCode = httpConn.getResponseCode();
                    Log.d(TAG, "HTTP Response Code: " + resCode);

                    if (resCode == HttpURLConnection.HTTP_OK) {
                        in = httpConn.getInputStream();
                        if (in != null) {
                            bitmap = BitmapFactory.decodeStream(in);
                            if (bitmap != null) {
                                Log.d(TAG, "Bitmap decoded successfully.");
                                msg.what = 1; // Success
                                msg.obj = bitmap;
                            } else {
                                Log.e(TAG, "BitmapFactory.decodeStream returned null.");
                                msg.what = 0; // Error
                                msg.obj = "Failed to decode image stream.";
                            }
                        } else {
                            Log.e(TAG, "Input stream was null after HTTP_OK.");
                            msg.what = 0; // Error
                            msg.obj = "Empty response from server.";
                        }
                    } else {
                        Log.e(TAG, "HTTP Error: " + resCode + " " + httpConn.getResponseMessage());
                        msg.what = 0; // Error
                        msg.obj = "Server returned error: " + resCode;
                    }
                } catch (MalformedURLException e) {
                    Log.e(TAG, "Malformed URL Exception", e);
                    msg.what = 0;
                    msg.obj = "Invalid image URL.";
                } catch (IOException e) {
                    Log.e(TAG, "IOException during download", e);
                    msg.what = 0;
                    msg.obj = "Network error during download.";
                } catch (Exception e) {
                    Log.e(TAG, "Generic exception during download", e);
                    msg.what = 0;
                    msg.obj = "An unexpected error occurred.";
                } finally {
                    if (in != null) {
                        try {
                            in.close();
                        } catch (IOException e) {
                            Log.e(TAG, "IOException closing input stream", e);
                        }
                    }
                    uiHandler.sendMessage(msg);
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Shutdown executor service to prevent leaks
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
        }
        // Dismiss dialog if activity is destroyed
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }
}
