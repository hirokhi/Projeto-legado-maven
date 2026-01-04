package br.gov.detran.model;

public class Perfil {

    private String nome = "";
    private boolean permissaoA = false;
    private boolean permissaoB = false;
    private boolean permissaoC = false;
    
    private boolean permissaoTelaA = false;
    private boolean permissaoTelaB = false;
    private boolean permissaoTelaC = false;


    public Perfil(String nome,Boolean permissaoA,Boolean permissaoB,boolean permissaoC,
        Boolean permissaoTelaA,Boolean permissaoTelaB,boolean permissaoTelaC){
            this.nome = nome;
            this.permissaoA = permissaoA;
            this.permissaoB = permissaoA;
            this.permissaoC = permissaoA;

            this.permissaoTelaA = permissaoTelaA;
            this.permissaoTelaB = permissaoTelaB;
            this.permissaoTelaC = permissaoTelaC;
        }


    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(String nome){
        return this.nome;
    }

    public boolean isPermissaoA() {
        return permissaoA;
    }

    public void setPermissaoA(boolean permissaoA) {
        this.permissaoA = permissaoA;
    }

    public boolean isPermissaoB() {
        return permissaoB;
    }

    public void setPermissaoB(boolean permissaoB) {
        this.permissaoB = permissaoB;
    }

    public boolean isPermissaoC() {
        return permissaoC;
    }

    public void setPermissaoC(boolean permissaoC) {
        this.permissaoC = permissaoC;
    }

    // Getters e Setters para permissaoTelaA, B, C
    public boolean isPermissaoTelaA() {
        return permissaoTelaA;
    }

    public void setPermissaoTelaA(boolean permissaoTelaA) {
        this.permissaoTelaA = permissaoTelaA;
    }

    public boolean isPermissaoTelaB() {
        return permissaoTelaB;
    }

    public void setPermissaoTelaB(boolean permissaoTelaB) {
        this.permissaoTelaB = permissaoTelaB;
    }

    public boolean isPermissaoTelaC() {
        return permissaoTelaC;
    }

    public void setPermissaoTelaC(boolean permissaoTelaC) {
        this.permissaoTelaC = permissaoTelaC;
    }

}
