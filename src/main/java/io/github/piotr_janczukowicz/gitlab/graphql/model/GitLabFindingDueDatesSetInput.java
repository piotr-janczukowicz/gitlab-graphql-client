package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabFindingDueDatesSetInput(
        String findingUuid, @Nullable OptionalNull<LocalDate> dueDate) {
    public GitLabFindingDueDatesSetInput {
        requireNonNull(findingUuid, "findingUuid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("findingUuid", findingUuid)
                .clearable("dueDate", dueDate, Object::toString)
                .build();
    }
}
