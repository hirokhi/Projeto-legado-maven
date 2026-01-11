package br.gov.detran.model;

import java.util.HashMap;

public class ClinicaPagCNHSocialDTO {
    
	private String nome = "";
	private String cnpj = "";
	private HashMap<String,RenachPessoasCNHSocial> pessoaRenach = new HashMap<String,RenachPessoasCNHSocial>();

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	
	
	public void addRenachPessoa(String renach,RenachPessoasCNHSocial servico) {
		this.pessoaRenach.put(renach,servico);
	}
	
	public HashMap<String,RenachPessoasCNHSocial> retornaListaRenachPessoas(){
		
		return this.pessoaRenach;
	}


}
