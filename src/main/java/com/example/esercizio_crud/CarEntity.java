package com.example.esercizio_crud;

import jakarta.persistence.*;


    @Entity
    @Table(name = "car")

    public class CarEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String modelName;
        private String type;

        public CarEntity(String modelName, String type) {
            this.modelName = modelName;
            this.type = type;
        }
        public CarEntity(){

        }

        public String getModelName() {
            return modelName;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Long getId() {
            return id;
        }
    }

