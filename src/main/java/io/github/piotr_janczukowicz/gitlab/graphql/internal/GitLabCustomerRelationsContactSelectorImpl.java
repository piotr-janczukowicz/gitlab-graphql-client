package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsContactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomerRelationsContactSelectorImpl implements GitLabCustomerRelationsContactSelector {

    private final Cursor cursor;

    GitLabCustomerRelationsContactSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public String firstName() {
        return cursor.requiredScalar("firstName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String lastName() {
        return cursor.requiredScalar("lastName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitLabCustomerRelationsOrganizationSelector, R> selection) {
        return cursor.object(
                "organization", child -> selection.apply(new GitLabCustomerRelationsOrganizationSelectorImpl(child)));
    }

    @Override
    public @Nullable String phone() {
        return cursor.scalar("phone", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
