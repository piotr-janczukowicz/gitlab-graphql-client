package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabFindingCustomRiskScoresSetInput(
        String findingUuid, @Nullable OptionalNull<Double> riskScore) {
    public GitLabFindingCustomRiskScoresSetInput {
        requireNonNull(findingUuid, "findingUuid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("findingUuid", findingUuid)
                .clearable("riskScore", riskScore)
                .build();
    }
}
