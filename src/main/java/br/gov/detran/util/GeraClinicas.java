package br.gov.detran.util;

import java.util.ArrayList;

import br.gov.detran.model.ClinicaPagCNHSocialDTO;
import br.gov.detran.model.RenachPessoasCNHSocial;
import br.gov.detran.model.ServicoPrestCNHSocial;

public class GeraClinicas {
    

    public ArrayList<ClinicaPagCNHSocialDTO> geraListaClinicas(){

            ArrayList<ClinicaPagCNHSocialDTO> listaClinicas = new ArrayList<ClinicaPagCNHSocialDTO>();
    //criar objetos preenchidos e testar com objetos
    ClinicaPagCNHSocialDTO clinica1 = new ClinicaPagCNHSocialDTO();

    clinica1.setNome("Capital Clinica");
    clinica1.setCnpj("54226651000123");
    
    RenachPessoasCNHSocial renach1 = new RenachPessoasCNHSocial();
    renach1.setRenach("DF783659075");
    renach1.setNome("Matheus Medeiros de Sousa");
    renach1.setEdicao("3");
    clinica1.addRenachPessoa("DF783659075", renach1);

    ServicoPrestCNHSocial servico1 = new ServicoPrestCNHSocial();
    servico1.setNomeServico("Medico");
    servico1.setValorUnitario("231,00");
    servico1.setValorTotal("231,00");
    servico1.setQuantidade("1");
    clinica1.retornaListaRenachPessoas().get("DF783659075").addServico(servico1);

    ServicoPrestCNHSocial servico2 = new ServicoPrestCNHSocial();
    servico2.setNomeServico("Psico");
    servico2.setValorUnitario("256,00");
    servico2.setValorTotal("256,00");
    servico2.setQuantidade("1");
    clinica1.retornaListaRenachPessoas().get("DF783659075").addServico(servico2);

    listaClinicas.add(clinica1);
    
    ClinicaPagCNHSocialDTO clinica2 = new ClinicaPagCNHSocialDTO();

    clinica2.setNome("Clinica Medica Psica Habilita Mais");
    clinica2.setCnpj("58999068000106");
    
    RenachPessoasCNHSocial renach2 = new RenachPessoasCNHSocial();
    renach2.setRenach("DF783599269");
    renach2.setNome("Juliana Emilia da Rocha Silva Souza");
    renach2.setEdicao("3");
    clinica2.addRenachPessoa("DF783599269", renach2);

    ServicoPrestCNHSocial servico3 = new ServicoPrestCNHSocial();
    servico3.setNomeServico("Medico");
    servico3.setValorUnitario("231,00");
    servico3.setValorTotal("231,00");
    servico3.setQuantidade("1");
    clinica2.retornaListaRenachPessoas().get("DF783599269").addServico(servico3);

    ServicoPrestCNHSocial servico4 = new ServicoPrestCNHSocial();
    servico4.setNomeServico("Psico");
    servico4.setValorUnitario("256,00");
    servico4.setValorTotal("256,00");
    servico4.setQuantidade("1");
    clinica2.retornaListaRenachPessoas().get("DF783599269").addServico(servico4);
    
    RenachPessoasCNHSocial renach3 = new RenachPessoasCNHSocial();
    renach3.setRenach("DF783598203");
    renach3.setNome("Simone Souza da Silva Cunha");
    renach3.setEdicao("3");
    clinica2.addRenachPessoa("DF783598203", renach3);

    ServicoPrestCNHSocial servico5 = new ServicoPrestCNHSocial();
    servico5.setNomeServico("Medico");
    servico5.setValorUnitario("231,00");
    servico5.setValorTotal("231,00");
    servico5.setQuantidade("1");
    clinica2.retornaListaRenachPessoas().get("DF783598203").addServico(servico5);    

    listaClinicas.add(clinica2);


        return listaClinicas;
    }


}
