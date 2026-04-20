package org.example.hack.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Animal {
    private Long id;
    private String name;
    private String species;
    private Integer age;
    private String animalImage;

    public Animal(Long id, String name, String species, Integer age, String animalImage) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.age = age;
        this.animalImage = animalImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Size(min = 5, max = 150, message = "Name can't be blank")
    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    @NotBlank(message = "Species can't be blank")
    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Min(value = 0, message = "Age must be higher than 0")
    public Integer getAge() {
        return age;
    }


    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAnimalImage() {
        return animalImage;
    }

    public void setAnimalImage(String animalImage) {
        this.animalImage = animalImage;
    }

    public Animal() {
    }
}
