package controller;

import entity.Veiculo;
import entity.VeiculoCreateDto;
import entity.mapper.VeiculoMapper;

import java.util.LinkedList;
import java.util.List;

public class VeiculoController {
    private List<Veiculo> veiculos;

    public VeiculoController() {
        this.veiculos = new LinkedList<>();
    }

    public synchronized String createVeiculo(VeiculoCreateDto veiculoCreateDto) {
        var novoVeiculo = VeiculoMapper.fromCreateDtoEntity(veiculoCreateDto);
        this.veiculos.add(novoVeiculo.getId(), novoVeiculo);
        Veiculo.countVeiculo++;

        return "Veículo de placa "+ veiculoCreateDto +" foi registrado com sucesso!";
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }



//    public Veiculo updateVeiculo(Veiculo v) {
//        return
//    }
//
//    public Veiculo deleteVeiculo(Veiculo v) {
//
//    }

}
