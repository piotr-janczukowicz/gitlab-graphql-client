package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactorySyncResultSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adoptedStages\":[\"x\"]" + "," + "\"commitSha\":\"x\"" + ","
            + "\"createdStages\":[\"x\"]" + "," + "\"deletedStages\":[\"x\"]" + "," + "\"errors\":[{\"code\": \"x\"}]"
            + "," + "\"failedStages\":[{\"code\": \"x\"}]" + "," + "\"status\":\"SYNCED\"" + ","
            + "\"syncedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedStages\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactorySyncResultSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adoptedStages());
        values.add(selector.commitSha());
        values.add(selector.createdStages());
        values.add(selector.deletedStages());
        values.add(selector.errors(GitLabDapFactoryValidationMessageSelector::code));
        values.add(selector.failedStages(GitLabDapFactoryValidationMessageSelector::code));
        values.add(selector.status());
        values.add(selector.syncedAt());
        values.add(selector.updatedStages());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactorySyncResultSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactorySyncResultSelectorImpl::new,
                GitLabDapFactorySyncResultSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        "x",
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        GitLabDapFactorySyncStatus.SYNCED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"));
    }
}
