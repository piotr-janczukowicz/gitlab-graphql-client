package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPersonalAccessTokenCreateInput(
        @Nullable String clientMutationId,
        String name,
        @Nullable String description,
        @Nullable LocalDate expiresAt,
        @Nullable Boolean sudo,
        List<GitLabGranularScopeInput> granularScopes) {
    public GitLabPersonalAccessTokenCreateInput {
        requireNonNull(name, "name");
        granularScopes = ListUtils.copyOf(granularScopes, "granularScopes");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("description", description)
                .value("expiresAt", expiresAt, Object::toString)
                .value("sudo", sudo)
                .values("granularScopes", granularScopes, GitLabGranularScopeInput::toVariable)
                .build();
    }
}
