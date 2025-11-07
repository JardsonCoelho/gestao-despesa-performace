package br.com.sysgerenciadordecustos.gestao_custos.Controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.sysgerenciadordecustos.gestao_custos.UseCase.BuscarDespesaUseCase;
import br.com.sysgerenciadordecustos.gestao_custos.UseCase.CadastroDespesaUseCasa;
import br.com.sysgerenciadordecustos.gestao_custos.custom_messeges.ErrorMessage;
import br.com.sysgerenciadordecustos.gestao_custos.entity.Despesa;

@RequestMapping("/gestao")
@RestController
public class GestaoDespesaController{

    @Autowired
    CadastroDespesaUseCasa cadastroDespesaUseCasa;

    @Autowired
    BuscarDespesaUseCase buscarDespesaUseCase;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Despesa despesa){
        
        try{
            var result = cadastroDespesaUseCasa.execute(despesa); 
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e){
            var erroMessage = new ErrorMessage(e.getMessage(), "INVALID_PARAMS");
           return ResponseEntity.status(400).body(erroMessage);
        }
    }   

    @GetMapping("/{email}")
    public List<Despesa> findbyEmailAndDate(@PathVariable String email, 
            @RequestParam(required = false) LocalDate data){
                return buscarDespesaUseCase.execute(email, data);


    }
        
}
