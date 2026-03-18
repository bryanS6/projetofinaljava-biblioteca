/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author Aluno 32
 */
public class Autores {
    private int codigoAut;
    private String nomeAutor;
    private String generoAutor;
    private String dataNascimento;

    public int getCodigo() {
        return codigoAut;
    }

    public void setCodigo(int codigo) {
        this.codigoAut = codigo;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public String getGeneroAutor() {
        return generoAutor;
    }

    public void setGeneroAutor(String generoAutor) {
        this.generoAutor = generoAutor;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    
    public Autores(){
    }
    
    public Autores(String nomeAutor, int codigoAut){
        this.nomeAutor = nomeAutor;
        this.codigoAut = codigoAut;
    }
    

}
