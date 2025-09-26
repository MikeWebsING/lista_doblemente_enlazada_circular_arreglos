
package pkg23630159_21;


public class Herramienta {


    int Codigo;
    String Nombre;
    String Especificacion;
    int Existencia;
    float Precio;
    Herramienta Izquierda;
    Herramienta Derecha;

    public Herramienta(int Codigo, String Nombre, String Especificacion, int Existencia, float Precio, Herramienta Izquierda, Herramienta Derecha) {
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.Especificacion = Especificacion;
        this.Existencia = Existencia;
        this.Precio = Precio;
        this.Izquierda = Izquierda;
        this.Derecha = Derecha;
    }
    
    

        
    public Herramienta() {       
        this.Codigo = 0;
        this.Nombre = "*";
        this.Especificacion = "*";
        this.Existencia = 0;
        this.Precio = 0;
        this.Izquierda = null;
        this.Derecha =null;
    }

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecificacion() {
        return Especificacion;
    }

    public void setEspecificacion(String Especificacion) {
        this.Especificacion = Especificacion;
    }

    public int getExistencia() {
        return Existencia;
    }

    public void setExistencia(int Existencia) {
        this.Existencia = Existencia;
    }

    public float getPrecio() {
        return Precio;
    }

    public void setPrecio(float Precio) {
        this.Precio = Precio;
    }

    public Herramienta getIzquierda() {
        return Izquierda;
    }

    public void setIzquierda(Herramienta Izquierda) {
        this.Izquierda = Izquierda;
    }

    public Herramienta getDerecha() {
        return Derecha;
    }

    public void setDerecha(Herramienta Derecha) {
        this.Derecha = Derecha;
    }
    
}