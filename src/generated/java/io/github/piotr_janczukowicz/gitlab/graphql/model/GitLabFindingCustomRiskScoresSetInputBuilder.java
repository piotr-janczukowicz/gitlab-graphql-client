package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabFindingCustomRiskScoresSetInputBuilder {

    private String findingUuid;
    private OptionalNull<Double> riskScore;

    private GitLabFindingCustomRiskScoresSetInputBuilder() {}

    public static GitLabFindingCustomRiskScoresSetInputBuilder builder() {
        return new GitLabFindingCustomRiskScoresSetInputBuilder();
    }

    public static GitLabFindingCustomRiskScoresSetInputBuilder builder(final GitLabFindingCustomRiskScoresSetInput from) {
        return new GitLabFindingCustomRiskScoresSetInputBuilder()
                .findingUuid(from.findingUuid())
                .riskScore(from.riskScore());
    }

    public GitLabFindingCustomRiskScoresSetInputBuilder findingUuid(final String findingUuid) {
        this.findingUuid = findingUuid;
        return this;
    }

    public GitLabFindingCustomRiskScoresSetInputBuilder riskScore(final OptionalNull<Double> riskScore) {
        this.riskScore = riskScore;
        return this;
    }

    public GitLabFindingCustomRiskScoresSetInput build() {
        return new GitLabFindingCustomRiskScoresSetInput(findingUuid, riskScore);
    }
}
