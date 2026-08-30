package org.example.builder;

public class Person {
    private String name;
    private String surname;
    private int age;
    private int height;
    private int weight;


    private Person(Builder builder) {
        this.name = builder.name;
        this.surname = builder.surname;
        this.age = builder.age;
        this.height = builder.height;
        this.weight = builder.weight;
    }

    public static class Builder {
        private String name;
        private String surname;
        private int age;
        private int height;
        private int weight;


        public Builder withName(String name) {
            this.name = name;
            return this;
        }


        public Builder withSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public Builder withAge(int age) {
            this.age = age;
            return this;
        }

        public Builder withHeight(int height) {
            this.height = height;
            return this;
        }

        public Builder withWeight(int weight) {
            this.weight = weight;
            return this;
        }


        public Person build() {
            return new Person(this);
        }
    }

}