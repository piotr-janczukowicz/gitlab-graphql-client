package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabQuickActionsStatusSelector {

    List<String> commandNames();

    @Nullable Boolean commandsOnly();

    List<String> errorMessages();

    List<String> messages();
}
