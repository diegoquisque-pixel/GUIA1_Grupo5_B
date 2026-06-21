public class SeguimientoRegistro {

    private int id;
    private String especie;
    private String raza;
    private String edad;
    private String peso;
    private String personalidad;
    private String puedeComer;
    private String noLeDes;
    private String raciones;
    private String recordatorioComida;
    private String recordatorioPaseoJuego;
    private String recordatorioVacunas;

    public SeguimientoRegistro() {
    }

    public SeguimientoRegistro(String especie, String raza, String edad, String peso, String personalidad,
            String puedeComer, String noLeDes, String raciones,
            String recordatorioComida, String recordatorioPaseoJuego, String recordatorioVacunas) {
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.peso = peso;
        this.personalidad = personalidad;
        this.puedeComer = puedeComer;
        this.noLeDes = noLeDes;
        this.raciones = raciones;
        this.recordatorioComida = recordatorioComida;
        this.recordatorioPaseoJuego = recordatorioPaseoJuego;
        this.recordatorioVacunas = recordatorioVacunas;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public String getEdad() { return edad; }
    public void setEdad(String edad) { this.edad = edad; }

    public String getPeso() { return peso; }
    public void setPeso(String peso) { this.peso = peso; }

    public String getPersonalidad() { return personalidad; }
    public void setPersonalidad(String personalidad) { this.personalidad = personalidad; }

    public String getPuedeComer() { return puedeComer; }
    public void setPuedeComer(String puedeComer) { this.puedeComer = puedeComer; }

    public String getNoLeDes() { return noLeDes; }
    public void setNoLeDes(String noLeDes) { this.noLeDes = noLeDes; }

    public String getRaciones() { return raciones; }
    public void setRaciones(String raciones) { this.raciones = raciones; }

    public String getRecordatorioComida() { return recordatorioComida; }
    public void setRecordatorioComida(String recordatorioComida) { this.recordatorioComida = recordatorioComida; }

    public String getRecordatorioPaseoJuego() { return recordatorioPaseoJuego; }
    public void setRecordatorioPaseoJuego(String recordatorioPaseoJuego) { this.recordatorioPaseoJuego = recordatorioPaseoJuego; }

    public String getRecordatorioVacunas() { return recordatorioVacunas; }
    public void setRecordatorioVacunas(String recordatorioVacunas) { this.recordatorioVacunas = recordatorioVacunas; }
}
