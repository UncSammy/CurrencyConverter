
package com.example.currencyconverter.controller;

import com.example.currencyconverter.model.Pet;

public class PetController {
    private final Pet pet;
    private final double speed = 180;

    public PetController(Pet pet) {
        this.pet = pet;
    }

    public void update(double targetX, double targetY, double deltaTime) {
        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < 2) {
            pet.setPosition(targetX, targetY);
            return;
        }

        double movement = speed * deltaTime;

        if (movement >= distance) {
            pet.setPosition(targetX, targetY);
        } else {
            double moveX = dx / distance * movement;
            double moveY = dy / distance * movement;

            pet.setPosition(
                    pet.getX() + moveX,
                    pet.getY() + moveY
            );
        }
    }

    public Pet getPet() {
        return pet;
    }
}
