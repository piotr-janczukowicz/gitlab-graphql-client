package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineTriggerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canAccessProject\":true" + "," + "\"description\":\"x\"" + ","
            + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"hasTokenExposed\":true" + "," + "\"id\":\"x\"" + ","
            + "\"lastUsed\":\"2024-05-01T10:15:30Z\"" + "," + "\"owner\":{\"active\": true}" + "," + "\"token\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitLabPipelineTriggerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canAccessProject());
        values.add(selector.description());
        values.add(selector.expiresAt());
        values.add(selector.hasTokenExposed());
        values.add(selector.id());
        values.add(selector.lastUsed());
        values.add(selector.owner(GitLabUserCoreSelector::active));
        values.add(selector.token());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineTriggerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineTriggerSelectorImpl::new,
                GitLabPipelineTriggerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x");
    }
}
