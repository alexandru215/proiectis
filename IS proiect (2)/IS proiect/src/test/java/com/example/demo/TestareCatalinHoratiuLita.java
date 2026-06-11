package com.example.demo;

import com.example.demo.controller.ManagerController;
import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Produs;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.PersonalRepository;
import com.example.demo.repository.ProdusRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestareCatalinHoratiuLita {

	@Mock
	private ProdusRepository produsRepository;

	@Mock
	private ComandaRepository comandaRepository;

	@InjectMocks
	private ManagerController managerController;


	@Test
	void test1_Autentificare_Succes() {
		boolean rezultat = managerController.autentificare("admin@restaurant.null", "adminRestaurantMagic12");

		assertTrue(rezultat);
	}

	@Test
	void test2_Autentificare_ParolaGresita() {
		boolean rezultat = managerController.autentificare("admin@restaurant.null", "parolaGresita");

		assertFalse(rezultat);
	}

	@Test
	void test3_Autentificare_EmailGresit() {
		boolean rezultat = managerController.autentificare("altcineva@email.com", "adminRestaurantMagic12");

		assertFalse(rezultat);
	}

	@Test
	void test4_AdaugaProdus_Succes() {
		managerController.adaugaProdus("Pizza Margherita", 35.0, CategorieProdus.FEL_PRINCIPAL,
				"blat, rosii, mozzarella", false, true);

		ArgumentCaptor<Produs> produsCaptor = ArgumentCaptor.forClass(Produs.class);
		verify(produsRepository, times(1)).save(produsCaptor.capture());

		Produs produsSalvat = produsCaptor.getValue();
		assertNotNull(produsSalvat);
		assertEquals("Pizza Margherita", produsSalvat.getNume());
		assertEquals(35.0, produsSalvat.getPret());
		assertEquals(CategorieProdus.FEL_PRINCIPAL, produsSalvat.getCategorie());
		assertEquals("blat, rosii, mozzarella", produsSalvat.getIngrediente());
		assertFalse(produsSalvat.isPicant());
		assertTrue(produsSalvat.isVegetarian());
	}

	@Test
	void test5_AdaugaProdus_NumeGol() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			managerController.adaugaProdus("   ", 10.0, CategorieProdus.APERITIV, null, false, false);
		});
		assertEquals("Numele produsului este obligatoriu!", ex.getMessage());
	}

	@Test
	void test6_AdaugaProdus_PretNegativ() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			managerController.adaugaProdus("Test", -5.0, CategorieProdus.APERITIV, null, false, false);
		});
		assertEquals("Prețul trebuie să fie un număr pozitiv!", ex.getMessage());
	}

	@Test
	void test7_AdaugaProdus_PretZero() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			managerController.adaugaProdus("Test", 0.0, CategorieProdus.APERITIV, null, false, false);
		});
		assertEquals("Prețul trebuie să fie un număr pozitiv!", ex.getMessage());
	}

	@Test
	void test8_AdaugaProdus_CategorieNull() {
		Exception ex = assertThrows(IllegalArgumentException.class, () -> {
			managerController.adaugaProdus("Test", 10.0, null, null, false, false);
		});
		assertEquals("Categoria produsului este obligatorie!", ex.getMessage());
	}

	@Test
	void test9_ModificaProdus_Succes() {
		Produs produs = new Produs();
		produs.setNume("Nume vechi");
		produs.setPret(10.0);
		produs.setCategorie(CategorieProdus.APERITIV);

		when(produsRepository.findById(1L)).thenReturn(Optional.of(produs));

		managerController.modificaProdus(1L, "Nume nou", 20.0, CategorieProdus.FEL_PRINCIPAL,
				"ingrediente noi", true, false);

		assertEquals("Nume nou", produs.getNume());
		assertEquals(20.0, produs.getPret());
		assertEquals(CategorieProdus.FEL_PRINCIPAL, produs.getCategorie());
		assertEquals("ingrediente noi", produs.getIngrediente());
		assertTrue(produs.isPicant());
		verify(produsRepository, times(1)).save(produs);
	}

	@Test
	void test10_StergeProdus_Succes() {
		Produs produs = new Produs();
		produs.setId(1L);
		produs.setNume("Tort de proba");

		when(produsRepository.findById(1L)).thenReturn(Optional.of(produs));
		when(comandaRepository.findAll()).thenReturn(Collections.emptyList());

		managerController.stergeProdus(1L);

		verify(produsRepository, times(1)).deleteById(1L);
	}
}
