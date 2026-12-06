package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerBulkPausePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"updatedCount\":1" + "," + "\"updatedRunners\":[{\"accessLevel\": \"NOT_PROTECTED\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabRunnerBulkPausePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.updatedCount());
        values.add(selector.updatedRunners(GitLabCiRunnerSelector::accessLevel));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRunnerBulkPausePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRunnerBulkPausePayloadSelectorImpl::new,
                GitLabRunnerBulkPausePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), 1, List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED));
    }
}
