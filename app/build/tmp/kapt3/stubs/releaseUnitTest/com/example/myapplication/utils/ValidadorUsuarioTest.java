package com.example.myapplication.utils;

@org.junit.jupiter.api.DisplayName(value = "Tests para ValidadorUsuario")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\f\u001a\u00020\u0004H\u0007J\b\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\u0004H\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/utils/ValidadorUsuarioTest;", "", "()V", "testContrasenaMuyCorta", "", "testContrasenaVacia", "testContrasenaValida", "testCorreoSinArroba", "testCorreoSinPunto", "testCorreoVacio", "testCorreoValido", "testNombreMuyCorto", "testNombreMuyLargo", "testNombreVacio", "testNombreValido", "testRegistroConErrores", "testRegistroValido", "app_releaseUnitTest"})
public final class ValidadorUsuarioTest {
    
    public ValidadorUsuarioTest() {
        super();
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Nombre v\u00e1lido no debe tener errores")
    public final void testNombreValido() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Nombre vac\u00edo debe retornar error")
    public final void testNombreVacio() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Nombre muy corto debe retornar error")
    public final void testNombreMuyCorto() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Nombre muy largo debe retornar error")
    public final void testNombreMuyLargo() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Correo v\u00e1lido no debe tener errores")
    public final void testCorreoValido() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Correo vac\u00edo debe retornar error")
    public final void testCorreoVacio() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Correo sin @ debe retornar error")
    public final void testCorreoSinArroba() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Correo sin punto debe retornar error")
    public final void testCorreoSinPunto() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Contrase\u00f1a v\u00e1lida no debe tener errores")
    public final void testContrasenaValida() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Contrase\u00f1a vac\u00eda debe retornar error")
    public final void testContrasenaVacia() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Contrase\u00f1a muy corta debe retornar error")
    public final void testContrasenaMuyCorta() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Validar registro completo sin errores")
    public final void testRegistroValido() {
    }
    
    @org.junit.jupiter.api.Test()
    @org.junit.jupiter.api.DisplayName(value = "Validar registro con errores m\u00faltiples")
    public final void testRegistroConErrores() {
    }
}