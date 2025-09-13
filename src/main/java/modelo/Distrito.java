package modelo;

public class Distrito {
    private int id;
    private String distrito;

    public Distrito(int id, String distrito) {
        this.id = id;
        this.distrito = distrito;
    }

    public Distrito(String distrito) {
        this.distrito = distrito;
    }

    public int getId() {
        return id;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }
}
