package Problema1;

public class Cotxe {
    private String model;
    private String matricula;
    public Cotxe(String model, String matricula){
        this.model = model;
        this.matricula = matricula;
    }
    public String getModel() {
        return model;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setModel(String nouModel){
        model = nouModel;
    }
    public void setMatricula(String novaMatricula){
        matricula = novaMatricula;
    }
}
