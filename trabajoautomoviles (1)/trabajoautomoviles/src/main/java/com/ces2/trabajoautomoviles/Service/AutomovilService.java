package com.ces2.trabajoautomoviles.Service;


import com.ces2.trabajoautomoviles.Model.Automovil;
import com.ces2.trabajoautomoviles.Model.Model_enums.Marca;
import com.ces2.trabajoautomoviles.Model.Model_enums.Tipo;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class AutomovilService {

    private List<Automovil> autos;

    public List<Automovil> generarAutomoviles() {
        if (autos != null) return autos;

        autos = new ArrayList<>();

        Map<Marca, Map<Tipo, List<String>>> modelos = new LinkedHashMap<>();

        modelos.put(Marca.TOYOTA, Map.of(
                Tipo.SEDAN, Arrays.asList("Corolla", "Yaris"),
                Tipo.SUV, Arrays.asList("RAV4", "Fortuner")
        ));
        modelos.put(Marca.CHEVROLET, Map.of(
                Tipo.SEDAN, Arrays.asList("Onix", "Aveo"),
                Tipo.SUV, Arrays.asList("Tracker", "Captiva")
        ));
        modelos.put(Marca.KIA, Map.of(
                Tipo.SEDAN, Arrays.asList("Rio", "Cerato"),
                Tipo.SUV, Arrays.asList("Sportage", "Seltos")
        ));
        modelos.put(Marca.RENAULT, Map.of(
                Tipo.SEDAN, Arrays.asList("Logan", "Symbol"),
                Tipo.SUV, Arrays.asList("Duster", "Koleos")
        ));
        modelos.put(Marca.NISSAN, Map.of(
                Tipo.SEDAN, Arrays.asList("Versa", "Sentra"),
                Tipo.SUV, Arrays.asList("X-Trail", "Kicks")
        ));
        modelos.put(Marca.HONDA, Map.of(
                Tipo.SEDAN, Arrays.asList("Civic", "Accord"),
                Tipo.SUV, Arrays.asList("CR-V", "HR-V")
        ));
        modelos.put(Marca.MAZDA, Map.of(
                Tipo.SEDAN, Arrays.asList("Mazda3"),
                Tipo.SUV, Arrays.asList("CX-5")
        ));

        for (var entryMarca : modelos.entrySet()) {
            for (var entryTipo : entryMarca.getValue().entrySet()) {
                for (String modelo : entryTipo.getValue()) {
                    autos.add(new Automovil(modelo, entryTipo.getKey(), entryMarca.getKey()));
                }
            }
        }

        Random rnd = new Random();
        for (Automovil a : autos) {
            for (int i = 0; i < 5; i++) {
                a.agregarKilometraje(100 + rnd.nextInt(500));
            }
        }

        return autos;
    }

    // ✅ PUNTO 2 - Iteradores: Stack
    public List<Automovil> getStackListIterator() {
        Stack<Automovil> stack = new Stack<>();
        stack.addAll(generarAutomoviles());

        List<Automovil> list = new ArrayList<>();
        ListIterator<Automovil> it = stack.listIterator();
        while (it.hasNext()) list.add(it.next());
        return list;
    }

    // ✅ PUNTO 2 - Iteradores: Deque
    public List<Automovil> getDequeIterator() {
        Deque<Automovil> deque = new ArrayDeque<>(generarAutomoviles());

        List<Automovil> list = new ArrayList<>();
        Iterator<Automovil> it = deque.iterator();
        while (it.hasNext()) list.add(it.next());
        return list;
    }

    // ✅ PUNTO 3 - Filter (ejemplo con marca MAZDA)
    public List<Automovil> getAutosMazda() {
        return generarAutomoviles().stream()
                .filter(a -> a.getMarca() == Marca.MAZDA)
                .collect(Collectors.toList());
    }

    // ✅ PUNTO 4 - Function para sumar km
    public Map<Automovil, Integer> getTotalKmPorAuto() {
        Function<Automovil, Integer> fx =
                a -> a.getKilometrajes().stream().reduce(0, Integer::sum);

        Map<Automovil, Integer> result = new LinkedHashMap<>();
        for (Automovil a : generarAutomoviles()) {
            result.put(a, fx.apply(a));
        }
        return result;
    }

    // ✅ PUNTO 5 - Ejemplo método en Automóvil
    public int getTotalKmDePrimero() {
        Automovil primero = generarAutomoviles().get(0);
        return primero.totalKilometraje(a ->
                a.getKilometrajes().stream().reduce(0, Integer::sum)
        );
    }
}