public class MascotaInfo {
    private int idInfo;
    private String nombreAnimal;
    private String informacion;
    private String alimentacion;
    private String consejos;

    public MascotaInfo(int idInfo, String nombreAnimal, String informacion, String alimentacion, String consejos) {
        this.idInfo = idInfo;
        this.nombreAnimal = nombreAnimal;
        this.informacion = informacion;
        this.alimentacion = alimentacion;
        this.consejos = consejos;
    }

    public int getIdInfo() {
        return idInfo;
    }

    public String getNombreAnimal() {
        return nombreAnimal;
    }

    public String getInformacion() {
        return informacion;
    }

    public String getAlimentacion() {
        return alimentacion;
    }

    public String getConsejos() {
        return consejos;
    }
}
