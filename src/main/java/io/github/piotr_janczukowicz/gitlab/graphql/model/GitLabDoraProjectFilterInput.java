package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDoraProjectFilterInput(@Nullable List<String> topic) {
    public GitLabDoraProjectFilterInput {
        topic = ListUtils.copy(topic);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("topic", topic).build();
    }
}
