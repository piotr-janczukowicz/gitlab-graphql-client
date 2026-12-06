package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWikiPageSubscribeInput(@Nullable String clientMutationId, String id, Boolean subscribed) {
    public GitLabWikiPageSubscribeInput {
        requireNonNull(id, "id");
        requireNonNull(subscribed, "subscribed");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("subscribed", subscribed)
                .build();
    }
}
