package sistemaGerenciamentoFuncionários;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
   
    List<Funcionarios> funcionarios; 
     
    public Empresa() {
        funcionarios = new ArrayList<>();
    }
    //Escolher a opçao adicionar Funcionario, ele vai procurar se existe um CPF
    public boolean adicionarFuncionario(Funcionarios funcionario) {
    	 for (Funcionarios f : funcionarios) {
    	        if (f.getcpf().equals(funcionario.getcpf())) {
    	            return false;
    	        }
    	    }
    	    funcionarios.add(funcionario);
    	    return true;
    	}
    
    
    //
    public Funcionarios buscarFuncionarioPorId(int id) {
        for (Funcionarios fS : funcionarios) {
            if (fS.getId() == id) {
                return fS; 
            }
        }
		return null;
    }

    public Funcionarios buscarFuncionarioPorCpf(String cpf) {
    	for (Funcionarios cgss : funcionarios) {
    	    if (cgss.getcpf().equals(cpf)) {
    	    	 System.out.println("Este Cpf se encontra cadastrado!");
    	          return cgss ;
    	       
    	    }
    	}
		return null;
    	
    }

   //Pega todos os nomes listados e exibe
    public List<Funcionarios> listarFuncionarios(String nomeFiltro) {
    
        List<Funcionarios> filtrados = new ArrayList<>();

        for (Funcionarios f : funcionarios) {
            if (f.getNome().toLowerCase().contains(nomeFiltro.toLowerCase())) {
                filtrados.add(f);
            }
        }
        return filtrados; 
    }
   	  
      
}