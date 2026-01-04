package br.gov.detran.repository;

import java.util.ArrayList;
import java.util.List;

import br.gov.detran.model.Perfil;

public class ConfigsRepository {
    private static final List<Perfil> PERFILS = new ArrayList<Perfil>();

    static {
        PERFILS.add(new Perfil("ADMIN",true,true,true,true,true,true));
        PERFILS.add(new Perfil("USER",false,false,false,false,false,false));
        PERFILS.add(new Perfil("MANAGER",false,false,false,false,false,false));
    }
    
    public static List<Perfil>  retornaPerfis(String perfil){
        return PERFILS;
    }



}
