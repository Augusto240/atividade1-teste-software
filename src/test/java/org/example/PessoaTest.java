package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PessoaTest {

    @Test
    void testaPessoaValida() {
        Pessoa p1 = new Pessoa(25, 70.5, "Maria", false, 'F');

        assertEquals(25, p1.getIdade());
        assertEquals(70.5, p1.getPeso());
        assertEquals("Maria", p1.getNome());
        assertEquals(false, p1.getCasada());
        assertEquals('F', p1.getGenero());
    }

    @Test
    void testaIdadeMenorQueZero() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(-1, 70.5, "Maria", false, 'F'));
    }

    @Test
    void testaIdadeMaiorOuIgual120() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(120, 70.5, "Maria", false, 'F'));
    }

    @Test
    void testaPesoZero() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 0, "Maria", false, 'F'));
    }

    @Test
    void testaPesoMaiorOuIgual300() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 300, "Maria", false, 'F'));
    }

    @Test
    void testaNomeMuitoCurto() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 70.5, "A", false, 'F'));
    }

    @Test
    void testaNomeNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 70.5, null, false, 'F'));
    }

    @Test
    void testaCasadaNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 70.5, "Maria", null, 'F'));
    }

    @Test
    void testaGeneroErrado() {
        assertThrows(IllegalArgumentException.class, () -> new Pessoa(25, 70.5, "Maria", false, 'X'));
    }
}
