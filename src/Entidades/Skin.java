package Entidades;
public class Skin {
    private String dominio;         // Direccion absoluta del dominio en el arbol de archivos
    private String entidad;         // Directorio de la entidad
    private String texturaActual;   // Direccion relativa al dominio de la textura actual

    public Skin(String dominio, String entidad){
        this.dominio = dominio;
        this.entidad = entidad;
        texturaActual = "";
    }

    public void setTexturas(String textura){
        texturaActual = textura;
    }

    public String getTexturaActual(){
        return dominio+entidad+texturaActual;
    }
}
