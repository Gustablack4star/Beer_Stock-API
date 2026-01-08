package org.example.service;

import org.example.dto.BeerDTO;
import org.example.entity.Beer;
import org.example.repository.BeerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BeerServiceTest {

    @Mock
    private BeerRepository beerRepository; // O dublê do banco de dados

    @InjectMocks
    private BeerService beerService; // A classe real que estamos testando

    @Test
    void quandoCervejaInformadaEntaoElaDeveSerCriada() {
        // Arrange (Dados de entrada)
        BeerDTO beerDTO = new BeerDTO(null, "Brahma", "Ambev", 100, 10);
        Beer expectedSavedBeer = new Beer(1L, "Brahma", "Ambev", 100, 10);

        // Configura o dublê para retornar a cerveja com ID 1 ao salvar
        when(beerRepository.save(any(Beer.class))).thenReturn(expectedSavedBeer);

        // Act (Executa a lógica)
        BeerDTO createdBeerDTO = beerService.createBeer(beerDTO);

        // Assert (Verifica se deu certo)
        assertEquals(expectedSavedBeer.getName(), createdBeerDTO.getName());
        assertEquals(1L, createdBeerDTO.getId());
    }
}
