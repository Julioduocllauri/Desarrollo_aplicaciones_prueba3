package com.example.myapplication.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/example/myapplication/data/remote/ApiExterna;", "", "getCommentsByPostId", "", "Lcom/example/myapplication/data/model/Comment;", "postId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostById", "Lcom/example/myapplication/data/model/Post;", "id", "getPosts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public abstract interface ApiExterna {
    
    @retrofit2.http.GET(value = "posts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPosts(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Post>> $completion);
    
    @retrofit2.http.GET(value = "posts/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPostById(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.model.Post> $completion);
    
    @retrofit2.http.GET(value = "posts/{postId}/comments")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCommentsByPostId(@retrofit2.http.Path(value = "postId")
    int postId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.model.Comment>> $completion);
}