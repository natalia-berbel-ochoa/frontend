package com.ufv.pokemon.views;

import java.util.List;
import java.util.stream.Collectors;

import com.ufv.pokemon.model.PokemonFrontendModel;
import com.ufv.pokemon.service.PokemonApiService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Vista principal construida con Vaadin 24.
 */
@Route("")
@PageTitle("Pokédex Completa")
// @CssImport(value = "./styles/shared-styles.css", themeFor = "vaadin-text-field")
public class PokemonView extends VerticalLayout {

    // 👇 Usamos el modelo del frontend, NO la entidad del backend
    private final Grid<PokemonFrontendModel> grid =
            new Grid<>(PokemonFrontendModel.class, false);

    private final TextField filterText = new TextField();
    private final PokemonApiService pokemonApiService;

    public PokemonView(PokemonApiService pokemonApiService) {
        this.pokemonApiService = pokemonApiService;
        setSizeFull();
        setPadding(true);
        setSpacing(false);

        configureGrid();
        add(buildToolbar(), grid);
        updateList();
    }

    private HorizontalLayout buildToolbar() {
        filterText.setPlaceholder("Filtrar por nombre...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.addValueChangeListener(event -> updateList());

        Button refreshButton = new Button("Actualizar", event -> updateList());
        Button openBackend = new Button("Abrir API",
                event -> UI.getCurrent().getPage().open("http://localhost:8081/api/pokemon"));

        HorizontalLayout layout = new HorizontalLayout(filterText, refreshButton, openBackend);
        layout.setAlignItems(Alignment.END);
        return layout;
    }

    private void configureGrid() {
        // Ajusta las columnas a los nombres reales de tu DTO
        grid.addColumn(PokemonFrontendModel::getId)
                .setHeader("#")
                .setAutoWidth(true);

        grid.addColumn(PokemonFrontendModel::getName)
                .setHeader("Nombre")
                .setAutoWidth(true);

        grid.addColumn(PokemonFrontendModel::getType1)
                .setHeader("Tipo 1");

        grid.addColumn(PokemonFrontendModel::getType2)
                .setHeader("Tipo 2");

        grid.addColumn(PokemonFrontendModel::getHp)
                .setHeader("HP");

        grid.addColumn(PokemonFrontendModel::getAttack)
                .setHeader("Ataque");

        grid.addColumn(PokemonFrontendModel::getDefense)
                .setHeader("Defensa");

        grid.addColumn(PokemonFrontendModel::getSpeed)
                .setHeader("Velocidad");

        grid.addColumn(PokemonFrontendModel::getGeneration)
                .setHeader("Gen");

        grid.getColumns().forEach(column -> column.setResizable(true));
        grid.setSizeFull();
    }

    private void updateList() {
        List<PokemonFrontendModel> pokemonList = pokemonApiService.getAllPokemon();

        if (!filterText.isEmpty()) {
            String filterValue = filterText.getValue().toLowerCase();
            pokemonList = pokemonList.stream()
                    .filter(pokemon -> pokemon.getName() != null &&
                            pokemon.getName().toLowerCase().contains(filterValue))
                    .collect(Collectors.toList());
        }

        grid.setItems(pokemonList);

        if (pokemonList.isEmpty()) {
            Notification.show("No se encontraron Pokémon con ese filtro",
                    3000, Notification.Position.TOP_CENTER);
        }
    }
}

