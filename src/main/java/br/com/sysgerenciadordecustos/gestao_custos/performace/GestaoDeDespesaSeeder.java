package br.com.sysgerenciadordecustos.gestao_custos.performace;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.com.sysgerenciadordecustos.gestao_custos.entity.Despesa;
import br.com.sysgerenciadordecustos.gestao_custos.repository.DespesaRepository;

//@Component
public class GestaoDeDespesaSeeder implements CommandLineRunner{

    @Autowired
    DespesaRepository despesaRepository;
    


    @Override
    public void run(String... args) throws Exception {
       //Test  throw new UnsupportedOperationException("Unimplemented method 'run'");
            List<Despesa> despesas = new ArrayList<>();
            System.out.println("Inicializable Gerator Seed");

            for(int i =0; i <= 270000; i++){
                Despesa despesa = new Despesa();
                despesa.setDescricao( "Gasto Numero:" + i) ;
                despesa.setValor(BigDecimal.valueOf(10 + (i % 50)));
                despesa.setData(LocalDate.now().minusDays(i % 30));; //1-30
                despesa.setCategoria("TESTE");
                despesa.setEmail("test.performace@outlook.com.br");
                
                despesas.add(despesa);

         }

        despesaRepository.saveAll(despesas);
    }

   
}
