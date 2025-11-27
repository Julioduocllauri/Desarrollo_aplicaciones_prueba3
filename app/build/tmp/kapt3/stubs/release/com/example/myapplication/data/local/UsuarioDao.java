package com.example.myapplication.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ \u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/example/myapplication/data/local/UsuarioDao;", "", "getAllUsuarios", "", "Lcom/example/myapplication/data/local/UsuarioEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsuarioByCorreo", "correo", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsuarioByCorreoAndContrasena", "contrasena", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsuarioById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertUsuario", "", "usuario", "(Lcom/example/myapplication/data/local/UsuarioEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
@androidx.room.Dao()
public abstract interface UsuarioDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUsuario(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.local.UsuarioEntity usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuarios WHERE correo = :correo AND contrasena = :contrasena LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsuarioByCorreoAndContrasena(@org.jetbrains.annotations.NotNull()
    java.lang.String correo, @org.jetbrains.annotations.NotNull()
    java.lang.String contrasena, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.local.UsuarioEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsuarioByCorreo(@org.jetbrains.annotations.NotNull()
    java.lang.String correo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.local.UsuarioEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuarios WHERE id = :id LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsuarioById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.local.UsuarioEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuarios")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllUsuarios(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.local.UsuarioEntity>> $completion);
}