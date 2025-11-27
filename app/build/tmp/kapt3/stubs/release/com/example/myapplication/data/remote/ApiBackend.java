package com.example.myapplication.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2 = {"Lcom/example/myapplication/data/remote/ApiBackend;", "", "getAllProductos", "", "Lcom/example/myapplication/data/model/Producto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUsuarios", "Lcom/example/myapplication/data/model/Usuario;", "getProductoById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsuarioById", "loginUsuario", "correo", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registrarUsuario", "usuarioRegistro", "Lcom/example/myapplication/data/model/UsuarioRegistro;", "(Lcom/example/myapplication/data/model/UsuarioRegistro;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public abstract interface ApiBackend {
    
    @retrofit2.http.GET(value = "api/v1/productos")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllProductos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Producto>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/productos/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProductoById(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.model.Producto> $completion);
    
    @retrofit2.http.POST(value = "api/v1/usuarios")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registrarUsuario(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.model.UsuarioRegistro usuarioRegistro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.model.Usuario> $completion);
    
    @retrofit2.http.GET(value = "api/v1/usuarios/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsuarioById(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.model.Usuario> $completion);
    
    @retrofit2.http.GET(value = "api/v1/usuarios")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllUsuarios(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Usuario>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/usuarios")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object loginUsuario(@retrofit2.http.Query(value = "correo")
    @org.jetbrains.annotations.NotNull()
    java.lang.String correo, @retrofit2.http.Query(value = "password")
    @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Usuario>> $completion);
}