package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskConfidenceTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributingSignalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskMissingSignalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskTier;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskAssessmentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"assessedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"confidence\":1"
            + "," + "\"confidenceTier\":\"LOW\"" + "," + "\"contributingSignals\":[{\"contribution\": 1.5}]" + ","
            + "\"contributions\":[{\"contribution\": 1.5}]" + "," + "\"domainTags\":[\"x\"]" + ","
            + "\"duoWorkflowId\":1" + "," + "\"missingSignals\":[{\"label\": \"x\"}]" + "," + "\"rationale\":\"x\""
            + "," + "\"risk\":1" + "," + "\"riskTier\":\"LOW\"" + "," + "\"stale\":true" + ","
            + "\"status\":\"PENDING\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskAssessmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assessedAt());
        values.add(selector.confidence());
        values.add(selector.confidenceTier());
        values.add(selector.contributingSignals(GitLabMergeRequestRiskContributingSignalSelector::contribution));
        values.add(selector.contributions(GitLabMergeRequestRiskContributionSelector::contribution));
        values.add(selector.domainTags());
        values.add(selector.duoWorkflowId());
        values.add(selector.missingSignals(GitLabMergeRequestRiskMissingSignalSelector::label));
        values.add(selector.rationale());
        values.add(selector.risk());
        values.add(selector.riskTier());
        values.add(selector.stale());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestRiskAssessmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestRiskAssessmentSelectorImpl::new,
                GitLabMergeRequestRiskAssessmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        GitLabMergeRequestRiskConfidenceTier.LOW,
                        List.of(1.5),
                        List.of(1.5),
                        List.of("x"),
                        1,
                        List.of("x"),
                        "x",
                        1,
                        GitLabMergeRequestRiskTier.LOW,
                        true,
                        GitLabMergeRequestRiskAssessmentStatus.PENDING);
    }
}
