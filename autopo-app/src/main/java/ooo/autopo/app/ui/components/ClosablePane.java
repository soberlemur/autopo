package ooo.autopo.app.ui.components;

/*
 * This file is part of the Autopo project
 * Created 17/02/25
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

import atlantafx.base.theme.Tweaks;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;

/**
 * Pane with a close button and a scrollable content, so that the content is always reachable regardless of the window size
 *
 * @author Andrea Vacondio
 */
public class ClosablePane extends BorderPane implements NotClosable {

    public ClosablePane(Node toClose) {
        this.setTop(new ToolBar(new CloseOverlayButton()));
        var scroll = new ScrollPane(toClose);
        scroll.getStyleClass().add(Tweaks.EDGE_TO_EDGE);
        scroll.setFitToWidth(true);
        this.setCenter(scroll);
    }
}
