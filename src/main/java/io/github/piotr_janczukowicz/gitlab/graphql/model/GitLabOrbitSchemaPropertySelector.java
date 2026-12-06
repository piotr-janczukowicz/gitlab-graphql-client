package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitSchemaPropertySelector {

    String dataType();

    @Nullable Boolean defaultColumn();

    List<String> enumValues();

    String name();

    boolean nullable();

    @Nullable Boolean textSearchable();
}
