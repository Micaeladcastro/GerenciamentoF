package sistemaGerenciamentoFuncionários;

import java.util.Objects;

public class Funcionarios {
    private String nome;
    private String cpf;
    private int id;
    private String cargo;
    private double salario;
    public Funcionarios(String nome, String cpf, int id,String cargo,double salario) {
		   this.nome = nome;
		   this.cpf = cpf;
		   this.id = id;
		   this.cargo = cargo;
		   this.salario = salario;

	}
	@Override
	public int hashCode() {
		return Objects.hash(cpf, id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Funcionarios other = (Funcionarios) obj;
		return Objects.equals(cpf, other.cpf) && id == other.id;
	}
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getcpf() {
		return cpf;
	}
	public void setcpf(String cpf) {
		this.cpf = cpf;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
    public void exibirDados() {
    	System.out.println("O Funcionário se chama: "+this.nome+"Seu cargo na empresa é "+this.cargo);
    }
	@Override
	public String toString() {
		return "Funcionarios [nome=" + nome + ", cpf=" + cpf + ", id=" + id + ", cargo=" + cargo + ", salario="
				+ salario + "]";
	}
 
    
     
}
