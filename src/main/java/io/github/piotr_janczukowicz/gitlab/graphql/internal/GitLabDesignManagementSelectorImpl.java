package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignManagementSelectorImpl implements GitLabDesignManagementSelector {
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabDesignManagementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R designAtVersion(
            final String id, final Function<GitLabDesignAtVersionSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "designAtVersion",
                child -> selection.apply(new GitLabDesignAtVersionSelectorImpl(child)),
                Argument.of(PARAM_ID, "DesignManagementDesignAtVersionID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final String id, final Function<GitLabDesignVersionSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "version",
                child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)),
                Argument.of(PARAM_ID, "DesignManagementVersionID!", id));
    }
}
