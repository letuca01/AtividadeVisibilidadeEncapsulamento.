package AtvVisEncp;

import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Principal {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        
        Funcionario f1 = new Funcionario();
        f1.setNome("Maria Silva");
        f1.setSalario(2500.00);
        f1.setDataAdmissao(sdf.parse("01/02/2020"));

    
        Funcionario f2 = new Funcionario();
        f2.setNome("João Santos");
        f2.setSalario(1500.00);
        f2.setDataAdmissao(sdf.parse("15/03/2021"));

 
        Funcionario f3 = new Funcionario();
        f3.setNome("Ana Souza");
        f3.setSalario(1100.00);
        f3.setDataAdmissao(sdf.parse("10/08/2019"));


        System.out.println("ID: " + f1.getIdentificador() + ", Nome: " + f1.getNome() + ", Salário: " + f1.getSalario());
        System.out.println("ID: " + f2.getIdentificador() + ", Nome: " + f2.getNome() + ", Salário: " + f2.getSalario());
        System.out.println("ID: " + f3.getIdentificador() + ", Nome: " + f3.getNome() + ", Salário: " + f3.getSalario());
    }
}