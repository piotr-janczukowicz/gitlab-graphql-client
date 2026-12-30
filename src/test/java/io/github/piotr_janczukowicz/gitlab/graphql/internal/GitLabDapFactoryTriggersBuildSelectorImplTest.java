package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildFailureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryTriggersBuildSelectorImplTest {

    private static final String RESPONSE = "{" + "\"failures\":[{\"key\": \"x\"}]" + ","
            + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"message\":\"x\"" + "," + "\"retrying\":true" + ","
            + "\"status\":\"APPLIED\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryTriggersBuildSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.failures(GitLabDapFactoryTriggersBuildFailureSelector::key));
        values.add(selector.finishedAt());
        values.add(selector.message());
        values.add(selector.retrying());
        values.add(selector.status());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryTriggersBuildSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryTriggersBuildSelectorImpl::new,
                GitLabDapFactoryTriggersBuildSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        true,
                        GitLabDapFactoryTriggersBuildStatus.APPLIED,
                        "x");
    }
}
