package br.com.sysgerenciadordecustos.gestao_custos.UseCase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.sysgerenciadordecustos.gestao_custos.entity.Despesa;
import br.com.sysgerenciadordecustos.gestao_custos.repository.DespesaRepository;



@Service
public class CadastroDespesaUseCasa {
    //SOLID
    
    
    @Autowired
    private final DespesaRepository despesaRepository;

    CadastroDespesaUseCasa(DespesaRepository despesaRepository) {
        this.despesaRepository = despesaRepository;
    }

    public Despesa execute(Despesa despesa){

        /*TEST DE VERIFICACAO  DE DADOS 
        if(despesa.getCategoria() == null || despesa.getData() == null || despesa.getDescricao() == 
            null ||  despesa.getEmail() == null) {

                throw new IllegalArgumentException("Preencher Todos os Campos");
                //System.out.println("");
            }*/
        
        despesa = despesaRepository.save(despesa);
        return despesa;

    }
    
}
