package com.example.randomdogapp.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.example.randomdogapp.R;
import com.example.randomdogapp.model.DogPostRequest;
import com.example.randomdogapp.model.DogPostResponse;
import com.example.randomdogapp.model.DogResponse;
import com.example.randomdogapp.network.ApiService;
import com.example.randomdogapp.network.RetrofitClient;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Main screen that fetches and displays random dog images.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    private ShapeableImageView ivDog;
    private MaterialButton btnGetDog;
    private MaterialButton btnSendDog;
    private CircularProgressIndicator progressIndicator;
    private TextView tvStatusMessage;

    private final ApiService apiService = RetrofitClient.getApiService();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ivDog = findViewById(R.id.ivDog);
        btnGetDog = findViewById(R.id.btnGetDog);
        btnSendDog = findViewById(R.id.btnSendDog);
        progressIndicator = findViewById(R.id.progressIndicator);
        tvStatusMessage = findViewById(R.id.tvStatusMessage);

        btnGetDog.setOnClickListener(v -> fetchRandomDog());
        btnSendDog.setOnClickListener(v -> sendDogInfo());

        setStatusMessage(R.string.status_ready);
    }

    private void fetchRandomDog() {
        showProgress(true);
        setStatusMessage(R.string.status_loading);

        apiService.getRandomDog().enqueue(new Callback<DogResponse>() {
            @Override
            public void onResponse(Call<DogResponse> call, Response<DogResponse> response) {
                showProgress(false);
                if (!response.isSuccessful()) {
                    handleError(getString(R.string.status_error_response, response.code()));
                    return;
                }
                DogResponse dogResponse = response.body();
                if (dogResponse == null || dogResponse.getUrl() == null) {
                    handleError(getString(R.string.status_empty_body));
                    return;
                }
                String imageUrl = dogResponse.getUrl();
                if (!isImageUrl(imageUrl)) {
                    handleError(getString(R.string.status_invalid_image));
                    return;
                }

                Glide.with(MainActivity.this)
                        .load(imageUrl)
                        .placeholder(R.drawable.bg_image_placeholder)
                        .error(R.drawable.bg_image_placeholder)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                        .centerCrop()
                        .into(ivDog);

                setStatusMessage(R.string.status_image_loaded);
            }

            @Override
            public void onFailure(Call<DogResponse> call, Throwable t) {
                showProgress(false);
                Log.e(TAG, "fetchRandomDog onFailure", t);
                handleError(getString(R.string.status_network_error, resolveMessage(t)));
            }
        });
    }

    private void sendDogInfo() {
        showProgress(true);
        setStatusMessage(R.string.status_post_sending);

        DogPostRequest request = new DogPostRequest(
                "Lucky",
                "Ejemplo de descripción para envío de datos."
        );

        apiService.sendDogInfo(request).enqueue(new Callback<DogPostResponse>() {
            @Override
            public void onResponse(Call<DogPostResponse> call, Response<DogPostResponse> response) {
                showProgress(false);
                if (!response.isSuccessful()) {
                    if (response.code() == 404) {
                        setStatusMessage(R.string.status_post_not_supported);
                        showToast(getString(R.string.toast_post_not_supported));
                    } else {
                        handleError(getString(R.string.status_post_error, response.code()));
                    }
                    return;
                }
                DogPostResponse body = response.body();
                if (body == null) {
                    setStatusMessage(R.string.status_post_no_content);
                    showToast(getString(R.string.toast_post_no_content));
                } else {
                    setStatusMessage(R.string.status_post_success);
                    showToast(body.toString());
                }
            }

            @Override
            public void onFailure(Call<DogPostResponse> call, Throwable t) {
                showProgress(false);
                Log.e(TAG, "sendDogInfo onFailure", t);
                handleError(getString(R.string.status_post_failure, resolveMessage(t)));
            }
        });
    }

    private void showProgress(boolean show) {
        if (show) {
            progressIndicator.show();
            progressIndicator.setVisibility(View.VISIBLE);
            setButtonsEnabled(false);
        } else {
            progressIndicator.hide();
            progressIndicator.setVisibility(View.GONE);
            setButtonsEnabled(true);
        }
    }

    private void setStatusMessage(@StringRes int messageRes) {
        tvStatusMessage.setText(messageRes);
    }

    private void setStatusMessage(String message) {
        tvStatusMessage.setText(message);
    }

    private void handleError(String message) {
        setStatusMessage(message);
        showToast(message);
    }

    private String resolveMessage(Throwable throwable) {
        if (throwable == null) {
            return getString(R.string.status_unknown);
        }
        String localizedMessage = throwable.getLocalizedMessage();
        if (localizedMessage == null || localizedMessage.trim().isEmpty()) {
            return getString(R.string.status_unknown);
        }
        return localizedMessage;
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void setButtonsEnabled(boolean enabled) {
        btnGetDog.setEnabled(enabled);
        btnSendDog.setEnabled(enabled);
    }

    private boolean isImageUrl(String url) {
        if (url == null) {
            return false;
        }
        String lowerUrl = url.toLowerCase();
        return lowerUrl.endsWith(".jpg")
                || lowerUrl.endsWith(".jpeg")
                || lowerUrl.endsWith(".png")
                || lowerUrl.endsWith(".gif")
                || lowerUrl.endsWith(".webp");
    }
}
