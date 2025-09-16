package AtvVisEncp;
import java.util.Date;

public class Funcionario {
    private String nome;
    private Date dataAdmissao;
    private double salario;
    private int identificador; 
    private static int contador = 0; 
   
    public Funcionario() {
        contador++;
        this.identificador = contador;
    }

 
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(Date dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public double getSalario() {
        return salario;
    }

    
    public void setSalario(double salario) {
        if (salario < 1100) {
            System.out.println("Salário não pode ser inferior a R$ 1100,00.");
        } else {
            this.salario = salario;
        }
    }

  
    public int getIdentificador() {
        return identificador;
    }
}

