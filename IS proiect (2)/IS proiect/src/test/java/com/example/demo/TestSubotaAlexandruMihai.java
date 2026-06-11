package com.example.demo;

import com.example.demo.controller.ClientController;
import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Produs;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.ProdusRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestSubotaAlexandruMihai {

	@Mock
	private ProdusRepository produsRepository;

	@Mock
	private ComandaRepository comandaRepository;

	@InjectMocks
	private ClientController clientController;


	@Test
	void test1_ObtineProduseDupaCategorie_Succes() {
		Produs p1 = new Produs();
		p1.setNume("Bruschete");
		p1.setCategorie(CategorieProdus.APERITIV);
		p1.setDisponibil(true);

		when(produsRepository.findAll()).thenReturn(List.of(p1));

		List<Produs> rezultat = clientController.obtineProduseDupaCategorie(CategorieProdus.APERITIV);

		assertEquals(1, rezultat.size());
		assertEquals("Bruschete", rezultat.get(0).getNume());
	}

	@Test
	void test2_ObtineProduseDupaCategorie_FiltrareIndisponibile() {
		Produs p1 = new Produs();
		p1.setCategorie(CategorieProdus.APERITIV);
		p1.setDisponibil(false);

		when(produsRepository.findAll()).thenReturn(List.of(p1));

		List<Produs> rezultat = clientController.obtineProduseDupaCategorie(CategorieProdus.APERITIV);

		assertTrue(rezultat.isEmpty());
	}

	@Test
	void test3_ObtineProduseDupaCategorie_BazaDeDateGoala() {
		when(produsRepository.findAll()).thenReturn(Collections.emptyList());

		List<Produs> rezultat = clientController.obtineProduseDupaCategorie(CategorieProdus.APERITIV);

		assertTrue(rezultat.isEmpty());
	}

	@Test
	void test4_ObtineProduseDupaCategorie_NiciunProdusNuSePotriveste() {
		Produs p1 = new Produs();
		p1.setCategorie(CategorieProdus.FEL_PRINCIPAL);
		p1.setDisponibil(true);

		when(produsRepository.findAll()).thenReturn(List.of(p1));

		List<Produs> rezultat = clientController.obtineProduseDupaCategorie(CategorieProdus.APERITIV);

		assertTrue(rezultat.isEmpty());
	}

	@Test
	void test5_ObtineProduseDupaCategorie_ParametruNull() {
		List<Produs> rezultat = clientController.obtineProduseDupaCategorie(null);
		assertNotNull(rezultat);
		assertTrue(rezultat.isEmpty());
	}


	@Test
	void test6_PlaseazaComanda_ListaNull() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			clientController.plaseazaComanda(null);
		});
		assertEquals("Coșul este gol!", ex.getMessage());
	}

	@Test
	void test7_PlaseazaComanda_ListaGoala() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			clientController.plaseazaComanda(Collections.emptyList());
		});
		assertEquals("Coșul este gol!", ex.getMessage());
	}

	@Test
	void test8_PlaseazaComanda_SuccesCuUnProdus() {
		Produs produs = new Produs();
		produs.setNume("Pizza");
		produs.setDisponibil(true);

		clientController.plaseazaComanda(List.of(produs));

		verify(comandaRepository, times(1)).save(any());
	}

	@Test
	void test9_PlaseazaComanda_SuccesCuMaiMulteProduse() {
		Produs p1 = new Produs();
		p1.setNume("Pizza");
		p1.setDisponibil(true);

		Produs p2 = new Produs();
		p2.setNume("Cola");
		p2.setDisponibil(true);

		clientController.plaseazaComanda(List.of(p1, p2));

		verify(comandaRepository, times(1)).save(any());
	}

	@Test
	void test10_PlaseazaComanda_ContineProdusIndisponibil() {
		Produs p1 = new Produs();
		p1.setNume("Paste");
		p1.setDisponibil(false);

		clientController.plaseazaComanda(List.of(p1));

		verify(comandaRepository, times(1)).save(any());
	}
}