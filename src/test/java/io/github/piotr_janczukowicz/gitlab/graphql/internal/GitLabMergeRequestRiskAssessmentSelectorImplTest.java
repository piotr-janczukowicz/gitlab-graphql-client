package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskAssessmentSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"areaResults\":[{\"assessedRiskLevel\": \"LOW\"}]" + "," + "\"assessedFilesCount\":1" + ","
                    + "\"changedFilesCount\":1" + "," + "\"completedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"criteriaFiles\":[{\"commitSha\": \"x\"}]"
                    + "," + "\"duoWorkflowId\":1" + "," + "\"headSha\":\"x\"" + "," + "\"id\":\"x\"" + ","
                    + "\"riskLevel\":\"LOW\"" + "," + "\"stale\":true" + "," + "\"status\":\"RUNNING\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskAssessmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.areaResults(GitLabMergeRequestRiskAreaResultSelector::assessedRiskLevel));
        values.add(selector.assessedFilesCount());
        values.add(selector.changedFilesCount());
        values.add(selector.completedAt());
        values.add(selector.createdAt());
        values.add(selector.criteriaFiles(GitLabMergeRequestRiskCriteriaFileSelector::commitSha));
        values.add(selector.duoWorkflowId());
        values.add(selector.headSha());
        values.add(selector.id());
        values.add(selector.riskLevel());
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
                        List.of(GitLabMergeRequestRiskLevel.LOW),
                        1,
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        1,
                        "x",
                        "x",
                        GitLabMergeRequestRiskLevel.LOW,
                        true,
                        GitLabMergeRequestRiskAssessmentStatus.RUNNING);
    }
}
