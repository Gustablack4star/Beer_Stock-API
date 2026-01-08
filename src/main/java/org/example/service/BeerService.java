package org.example.service;

import org.example.dto.BeerDTO;
import org.example.entity.Beer;
import org.example.repository.BeerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BeerService {

    private final BeerRepository beerRepository;

    @Autowired
    public BeerService(BeerRepository beerRepository) {
        this.beerRepository = beerRepository;
    }

    // Este método recebe os dados (DTO), cria uma Cerveja e salva no Banco
    public BeerDTO createBeer(BeerDTO beerDTO) {
        Beer beerToSave = new Beer(
                null,
                beerDTO.getName(),
                beerDTO.getBrand(),
                beerDTO.getMax(),
                beerDTO.getQuantity()
        );

        Beer savedBeer = beerRepository.save(beerToSave);

        return new BeerDTO(
                savedBeer.getId(),
                savedBeer.getName(),
                savedBeer.getBrand(),
                savedBeer.getMax(),
                savedBeer.getQuantity()
        );
    }
}
