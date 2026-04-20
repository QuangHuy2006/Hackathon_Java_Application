package org.example.hack.controller;

import jakarta.validation.Valid;
import org.example.hack.model.Animal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/animal")
public class ZooController {

    List<Animal> listAnimal = new ArrayList<>(Arrays.asList(
            new Animal(1L, "Lion", "Predator", 18, ""),
            new Animal(2L, "Eagle", "Bird", 18, ""),
            new Animal(3L, "Tiger", "Predator", 18, "")
    ));

    static Long nextId = 4L;

    @GetMapping("/list")
    public String showList(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Animal> animals = new ArrayList<>(listAnimal);

        if (keyword != null && !keyword.isBlank()) {
            animals = animals.stream()
                    .filter(a -> a.getName().equalsIgnoreCase(keyword))
                    .collect(Collectors.toList());
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("animals", animals);
        return "animal-list";
    }

    @GetMapping("/create")
    public String addAnimal(Model model) {
        model.addAttribute("animal", new Animal());
        model.addAttribute("isEdit", false);
        return "animal-form";
    }

    @PostMapping("/create")
    public String createAnimal(@Valid @ModelAttribute("animal") Animal animal,
                               BindingResult rs,
                               Model model) {

        if (rs.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "animal-form";
        }

        animal.setId(nextId++);
        listAnimal.add(animal);

        return "redirect:/animal/list";
    }

    @GetMapping("/update/{id}")
    public String updateAnimal(@PathVariable("id") Long id, Model model) {
        Animal currAnimal = listAnimal.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("animal", currAnimal);
        model.addAttribute("isEdit", true);

        return "animal-form";
    }

    @PostMapping("/update/{id}")
    public String updateAnimalPostRequest(@PathVariable("id") Long id,
                                          @Valid @ModelAttribute("animal") Animal animal,
                                          BindingResult rs,
                                          Model model) {

        if (rs.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "animal-form";
        }

        for (int i = 0; i < listAnimal.size(); i++) {
            if (listAnimal.get(i).getId().equals(id)) {
                listAnimal.get(i).setSpecies(animal.getSpecies());
                listAnimal.get(i).setName(animal.getName());
                listAnimal.get(i).setAge(animal.getAge());
                break;
            }
        }

        return "redirect:/animal/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteAnimal(@PathVariable("id") Long id) {
        listAnimal.removeIf(a -> a.getId().equals(id));
        return "redirect:/animal/list";
    }
}