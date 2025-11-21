package com.ufv.pokemon.model;

public class PokemonFrontendModel {

    private Long id;
    private String name;
    private String type1;
    private String type2;

    private Integer total;
    private Integer hp;
    private Integer attack;
    private Integer defense;
    private Integer speedAttack;
    private Integer speedDefense;
    private Integer speed;

    private Integer generation;
    private Boolean legendary;

    public PokemonFrontendModel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType1() {
        return type1;
    }

    public void setType1(String type1) {
        this.type1 = type1;
    }

    public String getType2() {
        return type2;
    }

    public void setType2(String type2) {
        this.type2 = type2;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    public Integer getAttack() {
        return attack;
    }

    public void setAttack(Integer attack) {
        this.attack = attack;
    }

    public Integer getDefense() {
        return defense;
    }

    public void setDefense(Integer defense) {
        this.defense = defense;
    }

    public Integer getSpeedAttack() {
        return speedAttack;
    }

    public void setSpeedAttack(Integer speedAttack) {
        this.speedAttack = speedAttack;
    }

    public Integer getSpeedDefense() {
        return speedDefense;
    }

    public void setSpeedDefense(Integer speedDefense) {
        this.speedDefense = speedDefense;
    }

    public Integer getSpeed() {
        return speed;
    }

    public void setSpeed(Integer speed) {
        this.speed = speed;
    }

    public Integer getGeneration() {
        return generation;
    }

    public void setGeneration(Integer generation) {
        this.generation = generation;
    }

    public Boolean getLegendary() {
        return legendary;
    }

    public void setLegendary(Boolean legendary) {
        this.legendary = legendary;
    }

    public boolean isLegendary() {
        return Boolean.TRUE.equals(legendary);
    }
}
