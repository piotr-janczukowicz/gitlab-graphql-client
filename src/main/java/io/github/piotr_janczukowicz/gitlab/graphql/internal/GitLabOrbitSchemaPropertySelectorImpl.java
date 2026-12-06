package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaPropertySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaPropertySelectorImpl implements GitLabOrbitSchemaPropertySelector {

    private final Cursor cursor;

    GitLabOrbitSchemaPropertySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String dataType() {
        return cursor.requiredScalar("dataType", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean defaultColumn() {
        return cursor.scalar("defaultColumn", LeafType.BOOLEAN);
    }

    @Override
    public List<String> enumValues() {
        return cursor.requiredScalarList("enumValues", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public boolean nullable() {
        return cursor.requiredScalar("nullable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean textSearchable() {
        return cursor.scalar("textSearchable", LeafType.BOOLEAN);
    }
}
