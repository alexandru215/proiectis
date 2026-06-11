package com.example.demo;

import com.example.demo.controller.PersonalController;
import com.example.demo.model.Comanda;
import com.example.demo.model.Personal;
import com.example.demo.model.StatusComanda;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.PersonalRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestareVictorPopescu {

	@Mock
	private ComandaRepository comandaRepository;

	@Mock
	private PersonalRepository personalRepository;

	@InjectMocks
	private PersonalController personalController;


	@Test
	void test1_Autentificare_Succes() {
		Personal angajat = new Personal("maria.ionescu", "parola123");

		when(personalRepository.findByUsername("maria.ionescu")).thenReturn(Optional.of(angajat));

		Personal rezultat = personalController.autentificare("maria.ionescu", "parola123");

		assertNotNull(rezultat);
		assertEquals("maria.ionescu", rezultat.getUsername());
	}

	@Test
	void test2_Autentificare_ParolaGresita() {
		Personal angajat = new Personal("maria.ionescu", "parola123");

		when(personalRepository.findByUsername("maria.ionescu")).thenReturn(Optional.of(angajat));

		Personal rezultat = personalController.autentificare("maria.ionescu", "parolaGresita");

		assertNull(rezultat);
	}

	@Test
	void test3_Autentificare_UsernameInexistent() {
		when(personalRepository.findByUsername("nu.exista")).thenReturn(Optional.empty());

		Personal rezultat = personalController.autentificare("nu.exista", "oriceParola");

		assertNull(rezultat);
	}

	@Test
	void test4_Autentificare_CampuriNull() {
		Personal rezultat = personalController.autentificare(null, null);

		assertNull(rezultat);
	}

	@Test
	void test5_Autentificare_UsernameCuSpatii() {
		Personal angajat = new Personal("maria.ionescu", "parola123");

		when(personalRepository.findByUsername("maria.ionescu")).thenReturn(Optional.of(angajat));

		Personal rezultat = personalController.autentificare("  maria.ionescu  ", "parola123");

		assertNotNull(rezultat);
	}

	@Test
	void test6_ObtineComenziActive_Succes() {
		Comanda c1 = new Comanda();
		Comanda c2 = new Comanda();

		when(comandaRepository.findByStatusNot(StatusComanda.SERVITA)).thenReturn(List.of(c1, c2));

		List<Comanda> rezultat = personalController.obtineComenziActive();

		assertEquals(2, rezultat.size());
	}

	@Test
	void test7_ObtineComenziActive_NicioComandaActiva() {
		when(comandaRepository.findByStatusNot(StatusComanda.SERVITA)).thenReturn(Collections.emptyList());

		List<Comanda> rezultat = personalController.obtineComenziActive();

		assertTrue(rezultat.isEmpty());
	}

	@Test
	void test8_PreiaComanda_Succes() {
		Comanda comanda = new Comanda();

		when(comandaRepository.findById(1L)).thenReturn(Optional.of(comanda));

		personalController.preiaComanda(1L, 25);

		assertEquals(StatusComanda.PREPARARE, comanda.getStatus());
		assertEquals(25, comanda.getTimpEstimat());
		verify(comandaRepository, times(1)).save(comanda);
	}

	@Test
	void test9_PreiaComanda_ComandaInexistenta() {
		when(comandaRepository.findById(99L)).thenReturn(Optional.empty());

		personalController.preiaComanda(99L, 25);

		verify(comandaRepository, never()).save(any());
	}

	@Test
	void test10_ProceseazaPlata_SuccesCash() {
		Comanda comanda = new Comanda();

		when(comandaRepository.findById(1L)).thenReturn(Optional.of(comanda));

		String nrChitanta = personalController.proceseazaPlata(1L, "CASH");

		assertEquals(StatusComanda.SERVITA, comanda.getStatus());
		assertEquals("CASH", comanda.getTipPlata());
		assertNotNull(nrChitanta);
		assertTrue(nrChitanta.startsWith("CH-"));
		verify(comandaRepository, times(1)).save(comanda);
	}
}
