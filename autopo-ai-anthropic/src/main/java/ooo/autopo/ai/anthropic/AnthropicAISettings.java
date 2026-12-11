package ooo.autopo.ai.anthropic;

/*
 * This file is part of the Autopo project
 * Created 18/03/25
 * Copyright 2025 by Sober Lemur S.r.l. (info@soberlemur.com).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import ooo.autopo.model.ui.ApiKeyTextField;
import ooo.autopo.model.ui.ComboItem;
import org.kordamp.ikonli.fluentui.FluentUiFilledAL;
import org.kordamp.ikonli.javafx.FontIcon;
import org.pdfsam.persistence.PreferencesRepository;

import static java.util.Optional.ofNullable;
import static ooo.autopo.i18n.I18nContext.i18n;
import static ooo.autopo.model.ui.Views.helpIcon;

/**
 * @author Andrea Vacondio
 */
public class AnthropicAISettings extends GridPane {

    public AnthropicAISettings(PreferencesRepository repo) {
        this.getStyleClass().addAll("ai-tab", "settings-panel");
        add(new Label(i18n().tr("Model:")), 0, 0);
        var modelCombo = new ComboBox<ComboItem<String>>();
        modelCombo.setId("anthropicAiModelCombo");
        modelCombo.getItems().add(new ComboItem<>("claude-fable-5-2", "Claude Fable 5.2"));
        modelCombo.getItems().add(new ComboItem<>("claude-fable-5-1", "Claude Fable 5.1"));
        modelCombo.getItems().add(new ComboItem<>("claude-fable-5", "Claude Fable 5"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-5-5", "Claude Opus 5.5"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-5", "Claude Opus 5"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-4-8", "Claude Opus 4.8"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-4-7", "Claude Opus 4.7"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-4-6", "Claude Opus 4.6"));
        modelCombo.getItems().add(new ComboItem<>("claude-opus-4-5", "Claude Opus 4.5"));
        modelCombo.getItems().add(new ComboItem<>("claude-sonnet-5-5", "Claude Sonnet 5.5"));
        modelCombo.getItems().add(new ComboItem<>("claude-sonnet-5", "Claude Sonnet 5"));
        modelCombo.getItems().add(new ComboItem<>("claude-sonnet-4-6", "Claude Sonnet 4.6"));
        modelCombo.getItems().add(new ComboItem<>("claude-haiku-5-5", "Claude Haiku 5.5"));
        modelCombo.getItems().add(new ComboItem<>("claude-haiku-4-5", "Claude Haiku 4.5"));

        modelCombo.setMaxWidth(Double.POSITIVE_INFINITY);
        modelCombo.valueProperty().subscribe((o, n) -> repo.saveString(AnthropicAIPersistentProperty.MODEL_NAME.key(), n.key()));
        ofNullable(repo.getString(AnthropicAIPersistentProperty.MODEL_NAME.key(), (String) null)).map(m -> new ComboItem<>(m, ""))
                                                                                                 .ifPresent(modelCombo::setValue);
        setFillWidth(modelCombo, true);
        add(modelCombo, 1, 0);
        add(helpIcon(i18n().tr("AI Model to use")), 2, 0);

        add(new Label(i18n().tr("API key:")), 0, 1);
        var apiField = new ApiKeyTextField();
        ofNullable(repo.getString(AnthropicAIPersistentProperty.API_KEY.key(), (String) null)).ifPresent(apiField::setText);
        apiField.passwordProperty().subscribe((o, n) -> repo.saveString(AnthropicAIPersistentProperty.API_KEY.key(), n));
        setFillWidth(apiField, true);
        add(apiField, 1, 1, 2, 1);

        var enableTemperature = new CheckBox(i18n().tr("Enable temperature:"));
        enableTemperature.selectedProperty().subscribe((o, n) -> repo.saveBoolean(AnthropicAIPersistentProperty.ENABLE_TEMPERATURE.key(), n));
        add(enableTemperature, 0, 2);
        var temperature = new Spinner<Double>(0.0, 2.0, 0.2, 0.1);
        temperature.getStyleClass().add(Spinner.STYLE_CLASS_SPLIT_ARROWS_HORIZONTAL);
        var temperatureValue = repo.getInt(AnthropicAIPersistentProperty.TEMPERATURE.key(), -1);
        if (temperatureValue >= 0) {
            temperature.getValueFactory().setValue(Math.round(temperatureValue / 10.0 * 10) / 10.0);
        }
        temperature.disableProperty().bind(enableTemperature.selectedProperty().not());
        temperature.valueProperty().subscribe((o, n) -> repo.saveInt(AnthropicAIPersistentProperty.TEMPERATURE.key(), (int) (n * 10)));
        enableTemperature.setSelected(repo.getBoolean(AnthropicAIPersistentProperty.ENABLE_TEMPERATURE.key(), false));

        add(temperature, 1, 2);
        add(helpIcon(i18n().tr("Higher values make the output more random, lower values make it more deterministic")), 2, 2);

        Button clearButton = new Button(i18n().tr("Clear"));
        clearButton.setTooltip(new Tooltip(i18n().tr("Clear Anthropic settings")));
        clearButton.setGraphic(FontIcon.of(FluentUiFilledAL.ERASER_24));
        clearButton.setOnAction(e -> {
            repo.clean();
            apiField.setText("");
            enableTemperature.setSelected(false);
            modelCombo.getSelectionModel().clearSelection();
        });
        add(clearButton, 0, 3);

    }
}
