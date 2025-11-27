package com.example.myapplication.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/example/myapplication/data/remote/RetrofitInstance;", "", "()V", "BACKEND_URL", "", "JSONPLACEHOLDER_URL", "apiBackend", "Lcom/example/myapplication/data/remote/ApiBackend;", "getApiBackend", "()Lcom/example/myapplication/data/remote/ApiBackend;", "apiBackend$delegate", "Lkotlin/Lazy;", "apiExterna", "Lcom/example/myapplication/data/remote/ApiExterna;", "getApiExterna", "()Lcom/example/myapplication/data/remote/ApiExterna;", "apiExterna$delegate", "gson", "Lcom/google/gson/Gson;", "httpClient", "Lokhttp3/OkHttpClient;", "app_release"})
public final class RetrofitInstance {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BACKEND_URL = "https://queledoy-backend-7ejz.onrender.com/";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String JSONPLACEHOLDER_URL = "http://jsonplaceholder.typicode.com/";
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient httpClient = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy apiBackend$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy apiExterna$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.myapplication.data.remote.RetrofitInstance INSTANCE = null;
    
    private RetrofitInstance() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.myapplication.data.remote.ApiBackend getApiBackend() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.myapplication.data.remote.ApiExterna getApiExterna() {
        return null;
    }
}