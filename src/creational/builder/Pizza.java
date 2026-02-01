package creational.builder;

public class Pizza {
    private final String base;

    // Optional
    private final String cheese;
    private final String toppings;

    public Pizza(Builder builder) {
        this.base = builder.base;
        this.cheese = builder.cheese;
        this.toppings = builder.toppings;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "base='" + base + '\'' +
                ", cheese='" + cheese + '\'' +
                ", toppings='" + toppings + '\'' +
                '}';
    }


    public static class Builder {
        private final String base;
        private String cheese = "Mozzarella";
        private String toppings = "None";

        public Builder(String base) {
            this.base = base;
        }

        public Builder cheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder toppings(String toppings) {
            this.toppings = toppings;
            return this;
        }

        public Pizza build() {
            if (this.base.isEmpty()) {
                throw new IllegalArgumentException("Base must be specified");
            }
            return new Pizza(this);
        }
    }
}
