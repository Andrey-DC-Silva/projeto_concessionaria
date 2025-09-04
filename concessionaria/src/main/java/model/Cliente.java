package model;

public class Cliente extends Pessoa {
    private String codigo;
    private String email;
    private String endereco;
    
    public Cliente(String nome, String cpf, String telefone, 
            String codigo, String email, String endereco){
        super(nome, cpf, telefone);
        this.codigo = codigo;
        this.email = email;
        this.endereco = endereco;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
}
