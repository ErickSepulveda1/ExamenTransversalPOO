package cl.duoc.afinarte.examentranversalcommit1.model;

public class ReparacionInstrumento {
    private String codigo;
    private String descripcion;
    private String fecha;
    private String estado;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo ==null || codigo.trim().isEmpty()) {
            System.out.println("Debe ingresar un codigo valido");
        }else{
            int nuevonumero = Integer.parseInt(codigo);
            if (nuevonumero > 9999) {
                throw new IllegalStateException("Se alcanzó el límite máximo (MUS-9999).");
            }
            String nuevo = String.format("MUS-%04d", nuevonumero);
            this.codigo=nuevo;
        }

    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
