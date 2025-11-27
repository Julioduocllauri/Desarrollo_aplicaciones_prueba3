package com.example.myapplication.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00a6@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/example/myapplication/repository/ProductoRepository;", "", "obtenerProductoPorId", "Lcom/example/myapplication/data/model/Producto;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerTodosProductos", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public abstract interface ProductoRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTodosProductos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Producto>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerProductoPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.model.Producto> $completion);
}