package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyzerGroupStatusTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"analyzerType\":\"DEPENDENCY_SCANNING_POST_PROCESSING\"" + ","
            + "\"failure\":1" + "," + "\"namespaceId\":1" + "," + "\"notConfigured\":1" + "," + "\"stale\":1" + ","
            + "\"success\":1" + "," + "\"totalProjectsCount\":1" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAnalyzerGroupStatusTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.analyzerType());
        values.add(selector.failure());
        values.add(selector.namespaceId());
        values.add(selector.notConfigured());
        values.add(selector.stale());
        values.add(selector.success());
        values.add(selector.totalProjectsCount());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAnalyzerGroupStatusTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAnalyzerGroupStatusTypeSelectorImpl::new,
                GitLabAnalyzerGroupStatusTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAnalyzerTypeForStatus.DEPENDENCY_SCANNING_POST_PROCESSING,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
