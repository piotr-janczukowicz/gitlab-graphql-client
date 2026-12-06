package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerSourceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyzerProjectStatusTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"analyzerType\":\"DEPENDENCY_SCANNING_POST_PROCESSING\"" + ","
            + "\"buildId\":\"x\"" + "," + "\"lastCall\":\"2024-05-01T10:15:30Z\"" + "," + "\"projectId\":1" + ","
            + "\"source\":\"SCAN_EXECUTION_POLICY\"" + "," + "\"status\":\"SUCCESS\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAnalyzerProjectStatusTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.analyzerType());
        values.add(selector.buildId());
        values.add(selector.lastCall());
        values.add(selector.projectId());
        values.add(selector.source());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAnalyzerProjectStatusTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAnalyzerProjectStatusTypeSelectorImpl::new,
                GitLabAnalyzerProjectStatusTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAnalyzerTypeForStatus.DEPENDENCY_SCANNING_POST_PROCESSING,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        GitLabAnalyzerSourceEnum.SCAN_EXECUTION_POLICY,
                        GitLabAnalyzerStatusEnum.SUCCESS,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
