package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTimestampRange(Instant start, Instant end) {
    public GitLabTimestampRange {
        requireNonNull(start, "start");
        requireNonNull(end, "end");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("start", start, Object::toString)
                .value("end", end, Object::toString)
                .build();
    }
}
