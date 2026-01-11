package br.gov.detran.model;

import java.util.ArrayList;

public class RenachPessoasCNHSocial {
    

	private String nome = "";
	private String renach = "";
	private  String edicao = "";
	private ArrayList<ServicoPrestCNHSocial> servicos = new ArrayList<ServicoPrestCNHSocial>();
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getRenach() {
		return renach;
	}
	public void setRenach(String renach) {
		this.renach = renach;
	}
	public String getEdicao() {
		return edicao;
	}
	public void setEdicao(String edicao) {
		this.edicao = edicao;
	}
	
	
	public void addServico(ServicoPrestCNHSocial servico) {
		this.servicos.add(servico);
	}
	
	public ArrayList<ServicoPrestCNHSocial> retornaListaServico(){
		
		return this.servicos;
	}


}
