/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author Aluno 32
 */
public class Usuario {
    private String cpf;
    private String nomeUser;
    private String telefoneUser;
    private String enderecoUser;
    private String generoUser;
    
    
   
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNomeUser() {
        return nomeUser;
    }

    public void setNomeUser(String nomeUser) {
        this.nomeUser = nomeUser;
    }

    public String getTelefoneUser() {
        return telefoneUser;
    }

    public void setTelefoneUser(String telefoneUser) {
        this.telefoneUser = telefoneUser;
    }

    public String getEnderecoUser() {
        return enderecoUser;
    }

    public void setEnderecoUser(String enderecoUser) {
        this.enderecoUser = enderecoUser;
    }

    public String getGeneroUser() {
        return generoUser;
    }

    public void setGeneroUser(String generoUser) {
        this.generoUser = generoUser;
    }
    
    public Usuario(){}
    
    public Usuario(String nomeUser, String telefoneUser, String cpf, String enderecoUser){
        this.nomeUser = nomeUser;
        this.telefoneUser = telefoneUser;
        this.cpf = cpf;
        this.enderecoUser = enderecoUser;
    }
    
}
