package org.example.builderPattern;

public class Pizza {

    private final int size;
    private final boolean cheeze;
    private final boolean peperoni;
    private final boolean mushrooms;
    private final boolean sauce;

    private Pizza(int size, boolean cheeze, boolean peperoni, boolean mushrooms, boolean sauce) {
        this.size = size;
        this.cheeze = cheeze;
        this.peperoni = peperoni;
        this.mushrooms = mushrooms;
        this.sauce = sauce;
    }

    @Override
    public String toString() {
        return "Состав пиццы: " +
                "size=" + size +
                ", cheeze=" + cheeze +
                ", peperoni=" + peperoni +
                ", mushrooms=" + mushrooms +
                ", sauce=" + sauce;
    }

    public static class Builder {
        private int size;
        private boolean cheeze;
        private boolean peperoni;
        private boolean mushrooms;
        private boolean sauce;

        public Builder addSize(int size) {
            if (size < 0) {
                throw new IllegalArgumentException("Не может быть отрицательного размера");
            }
            this.size = size;
            return this;
        }

        public Builder addCheeze() {
            this.cheeze = true;
            return this;
        }

        public Builder addPeperoni() {
            this.peperoni = true;
            return this;
        }

        public Builder addMushrooms() {
            this.mushrooms = true;
            return this;
        }

        public Builder addSauce() {
            this.sauce = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(size, cheeze, peperoni, mushrooms, sauce);
        }

    }
}
