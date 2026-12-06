package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationDateInputType(String date, String time) {
    public GitLabOncallRotationDateInputType {
        requireNonNull(date, "date");
        requireNonNull(time, "time");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("date", date).value("time", time).build();
    }
}
